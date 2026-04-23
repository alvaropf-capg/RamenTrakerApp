import { ComponentFixture, TestBed } from '@angular/core/testing';

import { DayDetailsDialog } from './day-details-dialog';

describe('DayDetailsDialog', () => {
  let component: DayDetailsDialog;
  let fixture: ComponentFixture<DayDetailsDialog>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [DayDetailsDialog],
    }).compileComponents();

    fixture = TestBed.createComponent(DayDetailsDialog);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
