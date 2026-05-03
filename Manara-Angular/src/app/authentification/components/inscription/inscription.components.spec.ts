import { ComponentFixture, TestBed } from '@angular/core/testing';

import { InscriptionComponents } from './inscription.components';

describe('InscriptionComponents', () => {
  let component: InscriptionComponents;
  let fixture: ComponentFixture<InscriptionComponents>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [InscriptionComponents],
    }).compileComponents();

    fixture = TestBed.createComponent(InscriptionComponents);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
