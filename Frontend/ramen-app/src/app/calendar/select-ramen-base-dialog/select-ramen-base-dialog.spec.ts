import { ComponentFixture, TestBed } from '@angular/core/testing';

import { SelectRamenBaseDialog } from './select-ramen-base-dialog';

describe('SelectRamenBaseDialog', () => {
  let component: SelectRamenBaseDialog;
  let fixture: ComponentFixture<SelectRamenBaseDialog>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [SelectRamenBaseDialog],
    }).compileComponents();

    fixture = TestBed.createComponent(SelectRamenBaseDialog);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
