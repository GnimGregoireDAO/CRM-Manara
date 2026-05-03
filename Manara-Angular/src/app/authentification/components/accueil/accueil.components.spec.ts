import { ComponentFixture, TestBed } from '@angular/core/testing';

import { AccueilComponents } from './accueil.components';

describe('AccueilComponents', () => {
  let component: AccueilComponents;
  let fixture: ComponentFixture<AccueilComponents>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [AccueilComponents],
    }).compileComponents();

    fixture = TestBed.createComponent(AccueilComponents);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
