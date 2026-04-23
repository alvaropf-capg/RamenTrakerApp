import { Component, Inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { MAT_DIALOG_DATA, MatDialogRef, MatDialogModule, MatDialog } from '@angular/material/dialog';
import { Router } from '@angular/router';

import { AddRamenChoiceDialog } from '../add-ramen-choice-dialog/add-ramen-choice-dialog';
import { CreateRamenBaseDialog } from '../create-ramen-base-dialog/create-ramen-base-dialog';
import { SelectRamenBaseDialog } from '../select-ramen-base-dialog/select-ramen-base-dialog';

import { RamenConsumoService } from '../../services/ramen-consumo';
import { ConfirmDialogComponent } from '../../components/confirm-dialog/confirm-dialog';
import { EditConsumoDialogComponent } from '../edit-consumo-dialog/edit-consumo-dialog';

@Component({
  selector: 'app-day-details-dialog',
  standalone: true,
  imports: [
    CommonModule,
    MatDialogModule,
    ConfirmDialogComponent,
    EditConsumoDialogComponent
  ],
  templateUrl: './day-details-dialog.html',
  styleUrl: './day-details-dialog.scss'
})
export class DayDetailsDialog {

  constructor(
    @Inject(MAT_DIALOG_DATA) public data: { fecha: string; consumos: any[] },
    private dialogRef: MatDialogRef<DayDetailsDialog>,
    private dialog: MatDialog,
    private consumoService: RamenConsumoService,
    private router: Router
  ) {}

  trackByConsumo(index: number, item: any) {
    return item.id;
  }

  addConsumo(): void {

    // ✅ Cerramos este modal primero
    this.dialogRef.close();

    // ✅ Dejamos cerrar correctamente el modal antes de abrir otro
    setTimeout(() => {

      this.dialog.open(AddRamenChoiceDialog, {
        width: '360px',
        panelClass: 'ramen-modal',
        data: { fecha: this.data.fecha }
      })
      .afterClosed()
      .subscribe(result => {

        if (!result) return;

        // ✅ Crear ramen base
        if (result.action === 'create') {
          this.dialog.open(CreateRamenBaseDialog, {
            width: '400px',
            panelClass: 'ramen-modal',
            data: { fecha: result.fecha }
          })
          .afterClosed()
          .subscribe(res => {

            // ✅ Si se creó correctamente, abrir selector de ramen
            if (res?.created) {
              this.dialog.open(SelectRamenBaseDialog, {
                width: '600px',
                maxHeight: '80vh',
                panelClass: 'ramen-modal',
                data: { fecha: result.fecha }
              });
            }
          });
        }

        // ✅ Seleccionar ramen existente
        if (result.action === 'select') {
          this.dialog.open(SelectRamenBaseDialog, {
            width: '600px',
            maxHeight: '80vh',
            panelClass: 'ramen-modal',
            data: { fecha: result.fecha }
          });
        }

      });

    });
  }

  toggleMenu(consumo: any) {
    this.data.consumos.forEach(c => c.showMenu = false);
    consumo.showMenu = true;
  }

  editarConsumo(consumo: any) {
    consumo.showMenu = false;

    const ref = this.dialog.open(EditConsumoDialogComponent, {
      width: '400px',
      panelClass: 'ramen-modal',
      data: { consumo }
    });

    ref.afterClosed().subscribe(updated => {
      if (!updated) return;

      this.dialog.closeAll();
      this.router.navigate(['/calendar']).then(() => location.reload());
    });
  }

  borrarConsumo(consumo: any) {
    consumo.showMenu = false;

    const ref = this.dialog.open(ConfirmDialogComponent, {
      width: '300px',
      panelClass: 'ramen-modal',
      data: {
        title: 'Eliminar consumo',
        message: '¿Seguro que quieres borrar este ramen?'
      }
    });

    ref.afterClosed().subscribe(confirmado => {
      if (!confirmado) return;

      this.consumoService.delete(consumo.id).subscribe(() => {
        this.dialog.closeAll();
        this.router.navigate(['/calendar']).then(() => location.reload());
      });
    });
  }
}
