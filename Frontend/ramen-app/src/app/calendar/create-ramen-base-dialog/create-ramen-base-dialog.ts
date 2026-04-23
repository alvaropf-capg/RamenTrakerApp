import { Component, Inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { MAT_DIALOG_DATA, MatDialogRef, MatDialogModule } from '@angular/material/dialog';
import { FormsModule } from '@angular/forms';
import { RamenBaseService } from '../../services/ramen-base';

@Component({
  selector: 'app-create-ramen-base-dialog',
  standalone: true,
  imports: [
    CommonModule,
    FormsModule,
    MatDialogModule
  ],
  templateUrl: './create-ramen-base-dialog.html',
  styleUrl: './create-ramen-base-dialog.scss'
})
export class CreateRamenBaseDialog {

  nombre: string = '';
  marca: string = '';
  casero: boolean = false;
  picante: boolean = false;

  fotoFile: File | null = null;
  fotoPreview: string | null = null;

  constructor(
    private dialogRef: MatDialogRef<CreateRamenBaseDialog>,
    private ramenBaseService: RamenBaseService,
    @Inject(MAT_DIALOG_DATA) public data: { fecha: string }
  ) {}

  onFileSelected(event: Event) {
    const input = event.target as HTMLInputElement;
    if (!input.files || input.files.length === 0) return;

    this.fotoFile = input.files[0];

    const reader = new FileReader();
    reader.onload = () => {
      this.fotoPreview = reader.result as string;
    };
    reader.readAsDataURL(this.fotoFile);
  }

  guardar() {
    if (!this.nombre.trim() || !this.marca.trim()) {
      alert('Nombre y marca son obligatorios');
      return;
    }

    const ramenBaseData = {
      nombre: this.nombre,
      marca: this.marca,
      casero: this.casero,
      picante: this.picante
    };

    this.ramenBaseService.create(ramenBaseData).subscribe({
      next: (creado: any) => {

        if (this.fotoFile) {
          const fd = new FormData();
          fd.append('file', this.fotoFile);

          this.ramenBaseService.uploadPhoto(creado.id, fd).subscribe({
            next: () => {
              this.dialogRef.close({ created: true, ramen: creado });
            },
            error: () => {
              this.dialogRef.close({ created: true, ramen: creado });
            }
          });

        } else {
          this.dialogRef.close({ created: true, ramen: creado });
        }
      },
      error: (err) => {
        console.error('❌ Error creando ramen base', err);
        alert('Error creando el ramen base.');
      }
    });
  }

  cancelar() {
    this.dialogRef.close({ created: false });
  }
}
