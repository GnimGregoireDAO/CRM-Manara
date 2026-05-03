import { ComponentFixture, TestBed } from '@angular/core/testing';

import { ConnexionComponents } from './connexion.components';

describe('ConnexionComponents', () => {
  let component: ConnexionComponents;
  let fixture: ComponentFixture<ConnexionComponents>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ConnexionComponents],
    }).compileComponents();

    fixture = TestBed.createComponent(ConnexionComponents);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
