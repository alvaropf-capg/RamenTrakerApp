import { Component } from '@angular/core';
import { MainLayout } from './layout/main-layout/main-layout';

@Component({
  selector: 'app-root',
  standalone: true,
  template: `<app-main-layout></app-main-layout>`,
  imports: [MainLayout]
})
export class App {}
