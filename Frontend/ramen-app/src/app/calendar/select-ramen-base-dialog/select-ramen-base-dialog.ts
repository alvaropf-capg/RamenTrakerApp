import {
  Component,
  Inject,
  OnInit,
  ChangeDetectionStrategy,
  ChangeDetectorRef
} from '@angular/core';
import { CommonModule } from '@angular/common';
import {
  MAT_DIALOG_DATA,
  MatDialogRef,
  MatDialogModule,
  MatDialog
} from '@angular/material/dialog';

import { RamenBaseService } from '../../services/ramen-base';
import { RamenConsumoService } from '../../services/ramen-consumo';
import { AddConsumoDialog } from '../add-consumo-dialog/add-consumo-dialog';
import { ConfirmDialogComponent } from '../../components/confirm-dialog/confirm-dialog';

@Component({
  selector: 'app-select-ramen-base-dialog',
  standalone: true,
  imports: [CommonModule, MatDialogModule],
  templateUrl: './select-ramen-base-dialog.html',
  styleUrl: './select-ramen-base-dialog.scss',
  changeDetection: ChangeDetectionStrategy.OnPush
})
export class SelectRamenBaseDialog implements OnInit {

  ramenList: any[] = [];

  constructor(
    @Inject(MAT_DIALOG_DATA) public data: { fecha: string },
    private dialogRef: MatDialogRef<SelectRamenBaseDialog>,
    private ramenBaseService: RamenBaseService,
    private consumoService: RamenConsumoService,
    private dialog: MatDialog,
    private cdr: ChangeDetectorRef
  ) {}

  ngOnInit(): void {
    this.cargarRamenes();
  }

  cargarRamenes() {
    this.ramenBaseService.getAll().subscribe(list => {

      // ✅ ordenar alfabéticamente
      list.sort((a, b) =>
        (a.nombre || '').localeCompare(b.nombre || '', 'es', { sensitivity: 'base' })
      );

      this.ramenList = list;
      this.cdr.markForCheck();
    });
  }

  selectRamen(ramen: any): void {
    this.dialogRef.close();

    this.dialog.open(AddConsumoDialog, {
      width: '400px',
      panelClass: 'ramen-modal',
      data: {
        fecha: this.data.fecha,
        ramenSeleccionado: ramen
      }
    });
  }

  borrarRamen(ramen: any) {

    // ✅ 1. Contar cuántos consumos tiene este ramen base
    this.consumoService.getAll().subscribe(consumos => {

      const total = consumos.filter(c => c.ramenBaseId === ramen.id).length;

      // ✅ 2. Mostrar confirmación
      const ref = this.dialog.open(ConfirmDialogComponent, {
        width: '300px',
        panelClass: 'ramen-modal',
        data: {
          title: 'Eliminar ramen base',
          message: `¿Está seguro que quiere borrar este ramen?\nSe borrarán ${total} ramenes consumidos.`
        }
      });

      ref.afterClosed().subscribe(confirmado => {

        if (!confirmado) return;

        // ✅ 3. Borrar en cascada (base + consumos)
        this.ramenBaseService.deleteWithConsumos(ramen.id).subscribe(() => {

          // ✅ 4. Refrescar la lista actualizada
          this.cargarRamenes();

        });

      });

    });

  }

  cancelar(): void {
    this.dialogRef.close(null);
  }
}
