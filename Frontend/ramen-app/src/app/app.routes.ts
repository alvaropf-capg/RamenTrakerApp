import { Routes } from '@angular/router';

export const routes: Routes = [

  {
    path: 'calendar',
    loadComponent: () =>
      import('./calendar/calendar-page/calendar-page')
        .then(m => m.CalendarPage)
  },

  {
    path: 'historial',
    loadComponent: () =>
      import('./historial/historial-page/historial-page')
        .then(m => m.HistorialPage)
  },

 {
    path: 'stats',
    loadComponent: () =>
      import('./stats/stats-page/stats-page')
       .then(m => m.StatsPage)
   },

  {
    path: '',
    redirectTo: 'calendar',
    pathMatch: 'full'
  }
];
