import { TestBed } from '@angular/core/testing';

import { RamenConsumo } from './ramen-consumo';

describe('RamenConsumo', () => {
  let service: RamenConsumo;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(RamenConsumo);
  });

  it('should be created', () => {
    expect(service).toBeTruthy();
  });
});
