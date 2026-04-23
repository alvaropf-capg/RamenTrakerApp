import { Component, Inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { MAT_DIALOG_DATA, MatDialogRef, MatDialogModule } from '@angular/material/dialog';
import { FormsModule } from '@angular/forms';
import { RamenConsumoService } from '../../services/ramen-consumo';

@Component({
  selector: 'app-edit-consumo-dialog',
  standalone: true,
  imports: [CommonModule, FormsModule, MatDialogModule],
  templateUrl: './edit-consumo-dialog.html',
  styleUrl: './edit-consumo-dialog.scss'
})
export class EditConsumoDialogComponent {

  nota: number | null;
  anotaciones: string;
  fotoFile: File | null = null;
  fotoPreview: string | null = null;

  constructor(
    private dialogRef: MatDialogRef<EditConsumoDialogComponent>,
    @Inject(MAT_DIALOG_DATA)
    public data: { consumo: any },
    private consumoService: RamenConsumoService
  ) {
    this.nota = data.consumo.notaCalificacion;
    this.anotaciones = data.consumo.anotaciones;

    this.fotoPreview = data.consumo.fotoConsumo
      ? 'http://localhost:8080/' + data.consumo.fotoConsumo
      : null;
  }

  onSelectFile(event: any) {
    this.fotoFile = event.target.files[0];
    if (!this.fotoFile) return;

    const reader = new FileReader();
    reader.onload = () => this.fotoPreview = reader.result as string;
    reader.readAsDataURL(this.fotoFile);
  }

  guardar() {
    const body = {
      notaCalificacion: this.nota,
      anotaciones: this.anotaciones
    };

    this.consumoService.update(this.data.consumo.id, body).subscribe(() => {

      if (!this.fotoFile) {
        this.dialogRef.close(true);
        return;
      }

      const fd = new FormData();
      fd.append("file", this.fotoFile);

      this.consumoService.uploadPhoto(this.data.consumo.id, fd).subscribe(() => {
        this.dialogRef.close(true);
      });
    });
  }

  cancelar() {
    this.dialogRef.close(null);
  }
}
