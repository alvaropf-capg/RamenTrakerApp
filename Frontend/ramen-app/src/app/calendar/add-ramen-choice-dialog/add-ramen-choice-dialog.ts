import { Component, Inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { MAT_DIALOG_DATA, MatDialogRef, MatDialogModule } from '@angular/material/dialog';

@Component({
  selector: 'app-add-ramen-choice-dialog',
  standalone: true,
  imports: [
    CommonModule,
    MatDialogModule
  ],
  templateUrl: './add-ramen-choice-dialog.html',
  styleUrl: './add-ramen-choice-dialog.scss'
})
export class AddRamenChoiceDialog {

  constructor(
    @Inject(MAT_DIALOG_DATA) public data: { fecha: string },
    private dialogRef: MatDialogRef<AddRamenChoiceDialog>
  ) {}

  seleccionarCrearNuevo(): void {
    this.dialogRef.close({
      action: 'create',
      fecha: this.data.fecha
    });
  }

  seleccionarExistente(): void {
    this.dialogRef.close({
      action: 'select',
      fecha: this.data.fecha
    });
  }
}
