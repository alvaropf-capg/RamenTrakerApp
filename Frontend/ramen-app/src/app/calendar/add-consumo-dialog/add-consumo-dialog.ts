import { Component, Inject } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { RamenConsumoService } from '../../services/ramen-consumo';
import { Router } from '@angular/router';
import { MAT_DIALOG_DATA, MatDialog, MatDialogModule, MatDialogRef } from '@angular/material/dialog';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-add-consumo-dialog',
  standalone: true,
  imports: [
    CommonModule,
    FormsModule,
    MatDialogModule
  ],
  templateUrl: './add-consumo-dialog.html',
  styleUrl: './add-consumo-dialog.scss'
})
export class AddConsumoDialog {

  fecha!: string;
  ramenSeleccionado!: any;

  nota: number | null = null;
  anotaciones: string = '';

  fotoFile: File | null = null;
  fotoPreview: string | null = null;

  constructor(
    @Inject(MAT_DIALOG_DATA)
    public data: { fecha: string; ramenSeleccionado: any },

    private dialogRef: MatDialogRef<AddConsumoDialog>,
    private consumoService: RamenConsumoService,
    private router: Router,
    private dialog: MatDialog
  ) {
    this.fecha = data.fecha;
    this.ramenSeleccionado = data.ramenSeleccionado;
  }

  onSelectFile(event: Event): void {
    const input = event.target as HTMLInputElement;

    if (!input.files || input.files.length === 0) return;

    this.fotoFile = input.files[0];

    const reader = new FileReader();
    reader.onload = () => {
      this.fotoPreview = reader.result as string;
    };
    reader.readAsDataURL(this.fotoFile);
  }

  guardar(): void {

    const consumo = {
      ramenBaseId: this.ramenSeleccionado.id,
      fecha: this.fecha,
      notaCalificacion: this.nota,
      anotaciones: this.anotaciones
    };

    // ✅ Crear consumo
    this.consumoService.create(consumo).subscribe((creado: any) => {

      // ✅ Subir foto si existe
      if (this.fotoFile) {
        const fd = new FormData();
        fd.append('file', this.fotoFile);

        this.consumoService.uploadPhoto(creado.id, fd).subscribe(() => {
          this.finalizarGuardado();
        });

      } else {
        this.finalizarGuardado();
      }
    });
  }

  private finalizarGuardado(): void {

    // ✅ Cerrar este modal
    this.dialogRef.close();

    // ✅ Cerrar los demás diálogos abiertos (incluye DayDetailsDialog)
    this.dialog.closeAll();

    // ✅ Volver al calendario y refrescar
    this.router.navigate(['/calendar']).then(() => {
      location.reload();
    });
  }

  cancelar(): void {
    this.dialogRef.close();
  }
}
