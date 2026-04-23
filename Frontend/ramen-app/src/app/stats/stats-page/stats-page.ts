import { Component, OnInit, ChangeDetectorRef } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RamenConsumoService } from '../../services/ramen-consumo';
import { FormsModule } from '@angular/forms';
import Chart from 'chart.js/auto';

@Component({
  selector: 'app-stats-page',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './stats-page.html',
  styleUrl: './stats-page.scss'
})
export class StatsPage implements OnInit {

  /* =====================
     ESTADO GENERAL
  ===================== */
  total = 0;
  notaMedia = 0;

  picantes = 0;
  noPicantes = 0;

  topRamen: { nombre: string; cantidad: number }[] = [];
  marcas: { nombre: string; cantidad: number }[] = [];

  consumosPorMes: { mes: string; total: number }[] = [];
  diaMasRamen = '';

  /* =====================
     FILTRO POR AÑO
  ===================== */
  aniosDisponibles: number[] = [];
  anioSeleccionado!: number;

  private listaCompleta: any[] = [];

  /* =====================
     GRÁFICAS
  ===================== */
  private chartMeses?: Chart;
  private chartPicante?: Chart;

  constructor(
    private consumoService: RamenConsumoService,
    private cdr: ChangeDetectorRef
  ) {}

  ngOnInit(): void {
    this.cargarDatosIniciales();
  }

  /* =========================================================
     CARGA INICIAL DE DATOS (una sola vez)
  ========================================================= */
  cargarDatosIniciales(): void {
    this.consumoService.getAll().subscribe(lista => {

      if (!lista || lista.length === 0) return;

      // Guardamos la lista completa
      this.listaCompleta = lista;

      // Calculamos años disponibles dinámicamente
      this.aniosDisponibles = Array.from(
        new Set(lista.map(c => new Date(c.fecha).getFullYear()))
      ).sort((a, b) => b - a);

      // Año por defecto → el más reciente
      this.anioSeleccionado = this.aniosDisponibles[0];

      // Calculamos stats del primer año
      this.calcularStatsPorAnio();
    });
  }

  /* =========================================================
     RECALCULAR TODO SEGÚN EL AÑO SELECCIONADO
  ========================================================= */
  calcularStatsPorAnio(): void {

    const lista = this.listaCompleta.filter(
      c => new Date(c.fecha).getFullYear() === this.anioSeleccionado
    );

    if (lista.length === 0) {
      this.limpiarStats();
      return;
    }

    /* =====================
       TOTALES
    ===================== */
    this.total = lista.length;
    this.notaMedia =
      lista.reduce((sum, c) => sum + (c.notaCalificacion || 0), 0) / this.total;

    this.picantes = lista.filter(c => c.picante === true).length;
    this.noPicantes = lista.filter(c => c.picante === false).length;

    /* =====================
       TOP RAMEN
    ===================== */
    const countRamen: Record<string, number> = {};
    lista.forEach(c => {
      countRamen[c.nombreRamenBase] =
        (countRamen[c.nombreRamenBase] || 0) + 1;
    });

    this.topRamen = Object.entries(countRamen)
      .map(([nombre, cantidad]) => ({ nombre, cantidad }))
      .sort((a, b) => b.cantidad - a.cantidad)
      .slice(0, 5);

    /* =====================
       MARCAS
    ===================== */
    const countMarcas: Record<string, number> = {};
    lista.forEach(c => {
      countMarcas[c.marca] = (countMarcas[c.marca] || 0) + 1;
    });

    this.marcas = Object.entries(countMarcas)
      .map(([nombre, cantidad]) => ({ nombre, cantidad }))
      .sort((a, b) => b.cantidad - a.cantidad);

    /* =====================
       CONSUMO POR MES
    ===================== */
    const byMonth: Record<string, number> = {};
    lista.forEach(c => {
      const month = c.fecha.substring(0, 7);
      byMonth[month] = (byMonth[month] || 0) + 1;
    });

    this.consumosPorMes = Object.entries(byMonth)
      .map(([mes, total]) => ({ mes, total }))
      .sort((a, b) => b.mes.localeCompare(a.mes));

    /* =====================
       DÍA DE LA SEMANA
    ===================== */
    const countDias: Record<number, number> = {};
    lista.forEach(c => {
      const dia = new Date(c.fecha).getDay();
      countDias[dia] = (countDias[dia] || 0) + 1;
    });

    const nombresDias = [
      'Domingo','Lunes','Martes','Miércoles',
      'Jueves','Viernes','Sábado'
    ];

    const diaMas = Object.entries(countDias)
      .sort((a, b) => b[1] - a[1])[0][0];

    this.diaMasRamen = nombresDias[Number(diaMas)];

    /* =====================
       GRÁFICAS (recreadas)
    ===================== */
    setTimeout(() => {
      this.crearGraficaMeses();
      this.crearGraficaPicante();
    });

    this.cdr.detectChanges();
  }

  /* =========================================================
     GRÁFICAS
  ========================================================= */
  crearGraficaMeses(): void {
    const canvas = document.getElementById('chartMeses') as HTMLCanvasElement;
    if (!canvas) return;

    this.chartMeses?.destroy();

    this.chartMeses = new Chart(canvas, {
      type: 'bar',
      data: {
        labels: this.consumosPorMes.map(m => m.mes),
        datasets: [{
          data: this.consumosPorMes.map(m => m.total),
          backgroundColor: '#e76f51'
        }]
      },
      options: {
        responsive: true,
        plugins: {
          legend: { display: false }
        }
      }
    });
  }

  crearGraficaPicante(): void {
    const canvas = document.getElementById('chartPicante') as HTMLCanvasElement;
    if (!canvas) return;

    this.chartPicante?.destroy();

    this.chartPicante = new Chart(canvas, {
      type: 'pie',
      data: {
        labels: ['Picantes', 'No picantes'],
        datasets: [{
          data: [this.picantes, this.noPicantes],
          backgroundColor: ['#e63946', '#2a9d8f']
        }]
      },
      options: {
        responsive: true
      }
    });
  }

  /* =========================================================
     LIMPIAR STATS SI UN AÑO NO TIENE DATOS
  ========================================================= */
  limpiarStats(): void {
    this.total = 0;
    this.notaMedia = 0;
    this.picantes = 0;
    this.noPicantes = 0;
    this.topRamen = [];
    this.marcas = [];
    this.consumosPorMes = [];
    this.diaMasRamen = '';
  }
}
