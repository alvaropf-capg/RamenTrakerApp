import {
  Component,
  OnInit,
  AfterViewInit,
  ViewChild
} from '@angular/core';
import { CommonModule } from '@angular/common';
import { FullCalendarModule, FullCalendarComponent } from '@fullcalendar/angular';
import { CalendarOptions } from '@fullcalendar/core';
import dayGridPlugin from '@fullcalendar/daygrid';
import interactionPlugin from '@fullcalendar/interaction';

import { MatDialog } from '@angular/material/dialog';
import { RamenConsumoService } from '../../services/ramen-consumo';
import { DayDetailsDialog } from '../day-details-dialog/day-details-dialog';
import { AddRamenChoiceDialog } from '../add-ramen-choice-dialog/add-ramen-choice-dialog';
import { CreateRamenBaseDialog } from '../create-ramen-base-dialog/create-ramen-base-dialog';
import { SelectRamenBaseDialog } from '../select-ramen-base-dialog/select-ramen-base-dialog';

@Component({
  selector: 'app-calendar-page',
  standalone: true,
  imports: [CommonModule, FullCalendarModule],
  templateUrl: './calendar-page.html',
  styleUrl: './calendar-page.scss'
})
export class CalendarPage implements OnInit, AfterViewInit {

  @ViewChild('calendar') calendarComponent!: FullCalendarComponent;

  calendarOptions: CalendarOptions = {
    initialView: 'dayGridMonth',
    plugins: [dayGridPlugin, interactionPlugin],
    locale: "es",
    firstDay: 1,
    selectable: true,
    height: 'auto',
    events: [],

    dateClick: (info) => this.onDateClick(info),
    eventClick: (info) => {
      this.onDateClick({ dateStr: info.event.startStr });
    }
  };

  constructor(
    private consumoService: RamenConsumoService,
    private dialog: MatDialog
  ) {}

  ngOnInit(): void {}

  ngAfterViewInit(): void {
    this.loadEvents();
  }

  // ✅ CONTADOR DE RAMEN POR DÍA
  loadEvents(): void {
    this.consumoService.getAll().subscribe(data => {

      const grouped: Record<string, number> = {};

      data.forEach((c: any) => {
        grouped[c.fecha] = (grouped[c.fecha] || 0) + 1;
      });

      const events = Object.keys(grouped).map(fecha => {
        const count = grouped[fecha];
        return {
          title: count === 1 ? '🍜' : `${count} 🍜`,
          start: fecha,
          allDay: true
        };
      });

      const api = this.calendarComponent.getApi();
      api.removeAllEvents();
      api.addEventSource(events);
    });
  }

  // ✅ MODAL DEL DÍA CON ALTURA CONTROLADA
  onDateClick(info: any): void {
    const fecha = info.dateStr;

    this.consumoService.getByFecha(fecha).subscribe(consumos => {
      this.dialog.open(DayDetailsDialog, {
        width: '420px',
        maxHeight: '80vh', // ✅ clave
        data: { fecha, consumos }
      });
    });
  }

  openAddRamenMenu(): void {
    const today = new Date().toISOString().split('T')[0];

    this.dialog.open(AddRamenChoiceDialog, {
      width: '320px',
      data: { fecha: today }
    }).afterClosed().subscribe(result => {
      if (!result) return;

      if (result.action === 'create') {
        this.dialog.open(CreateRamenBaseDialog, {
          width: '400px',
          data: { fecha: result.fecha },
          disableClose: true
        }).afterClosed().subscribe(res => {
          if (res?.created) {
            this.openSelectRamen(result.fecha);
          }
        });
      }

      if (result.action === 'select') {
        this.openSelectRamen(result.fecha);
      }
    });
  }

  private openSelectRamen(fecha: string): void {
    setTimeout(() => {
      this.dialog.open(SelectRamenBaseDialog, {
        width: '600px',
        maxHeight: '80vh',
        data: { fecha }
      });
    });
  }
}
