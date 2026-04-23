import { ComponentFixture, TestBed } from '@angular/core/testing';

import { EditConsumoDialog } from './edit-consumo-dialog';

describe('EditConsumoDialog', () => {
  let component: EditConsumoDialog;
  let fixture: ComponentFixture<EditConsumoDialog>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [EditConsumoDialog],
    }).compileComponents();

    fixture = TestBed.createComponent(EditConsumoDialog);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
