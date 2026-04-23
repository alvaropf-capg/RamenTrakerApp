import { TestBed } from '@angular/core/testing';

import { RamenBase } from './ramen-base';

describe('RamenBase', () => {
  let service: RamenBase;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(RamenBase);
  });

  it('should be created', () => {
    expect(service).toBeTruthy();
  });
});
