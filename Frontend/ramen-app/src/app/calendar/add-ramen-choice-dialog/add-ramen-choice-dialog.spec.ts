import { ComponentFixture, TestBed } from '@angular/core/testing';

import { AddRamenChoiceDialog } from './add-ramen-choice-dialog';

describe('AddRamenChoiceDialog', () => {
  let component: AddRamenChoiceDialog;
  let fixture: ComponentFixture<AddRamenChoiceDialog>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [AddRamenChoiceDialog],
    }).compileComponents();

    fixture = TestBed.createComponent(AddRamenChoiceDialog);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
