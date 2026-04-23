import { ComponentFixture, TestBed } from '@angular/core/testing';

import { AddConsumoDialog } from './add-consumo-dialog';

describe('AddConsumoDialog', () => {
  let component: AddConsumoDialog;
  let fixture: ComponentFixture<AddConsumoDialog>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [AddConsumoDialog],
    }).compileComponents();

    fixture = TestBed.createComponent(AddConsumoDialog);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
