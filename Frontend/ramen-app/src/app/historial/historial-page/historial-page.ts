import { Component, OnInit, ChangeDetectorRef } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RamenConsumoService } from '../../services/ramen-consumo';

const MESES_ES: Record<string, string> = {
  "01": "Enero",
  "02": "Febrero",
  "03": "Marzo",
  "04": "Abril",
  "05": "Mayo",
  "06": "Junio",
  "07": "Julio",
  "08": "Agosto",
  "09": "Septiembre",
  "10": "Octubre",
  "11": "Noviembre",
  "12": "Diciembre"
};

@Component({
  selector: 'app-historial-page',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './historial-page.html',
  styleUrl: './historial-page.scss'
})
export class HistorialPage implements OnInit {

  historial: {
    mes: string;   // ← AHORA ES UN STRING YA FORMATEADO
    dias: {
      fecha: string;
      consumos: any[];
    }[];
  }[] = [];

  constructor(
    private consumoService: RamenConsumoService,
    private cdr: ChangeDetectorRef
  ) {}

  ngOnInit(): void {
    this.cargarHistorial();
  }

  cargarHistorial(): void {
    this.consumoService.getAll().subscribe((lista: any[]) => {

      const groupedByMonth: Record<string, any[]> = {};

      lista.forEach(c => {
        const month = c.fecha.substring(0, 7); // "YYYY-MM"
        if (!groupedByMonth[month]) groupedByMonth[month] = [];
        groupedByMonth[month].push(c);
      });

      this.historial = Object.keys(groupedByMonth)
        .sort((a, b) => b.localeCompare(a))
        .map(month => {

          const [year, mon] = month.split("-"); // "2026", "04"
          const mesFormateado = `${MESES_ES[mon]} ${year}`;

          const byDay: Record<string, any[]> = {};

          groupedByMonth[month].forEach(c => {
            if (!byDay[c.fecha]) byDay[c.fecha] = [];
            byDay[c.fecha].push(c);
          });

          return {
            mes: mesFormateado,   // ✅ AHORA ENTRA "Abril 2026"
            dias: Object.keys(byDay)
              .sort((a, b) => b.localeCompare(a))
              .map(fecha => ({
                fecha,
                consumos: byDay[fecha]
              }))
          };
        });

      this.cdr.detectChanges();
    });
  }
}
