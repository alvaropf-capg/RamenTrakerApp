import { ComponentFixture, TestBed } from '@angular/core/testing';

import { CreateRamenBaseDialog } from './create-ramen-base-dialog';

describe('CreateRamenBaseDialog', () => {
  let component: CreateRamenBaseDialog;
  let fixture: ComponentFixture<CreateRamenBaseDialog>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [CreateRamenBaseDialog],
    }).compileComponents();

    fixture = TestBed.createComponent(CreateRamenBaseDialog);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
