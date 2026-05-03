import { Component } from '@angular/core';
import { ProfilEnfant } from '../../models/page-enfant.model';
import { PageEnfantService } from '../../services/page-enfant.service';
import { Router } from '@angular/router';

@Component({
  selector: 'app-formulaire-enfant',
  standalone: false,
  templateUrl: './formulaire-enfant.component.html',
  styleUrl: './formulaire-enfant.component.css',
})
export class FormulaireEnfantComponent {
  enfant: ProfilEnfant = new ProfilEnfant();
  errorMessage: string = '';

  constructor(
    private readonly service: PageEnfantService, 
    private readonly router: Router
  ) {}

  private getCurrentParentUserId(): number | null {
    const storedId = localStorage.getItem('currentParentId') ?? localStorage.getItem('currentUserId');

    if (!storedId) {
      return null;
    }

    const parsedId = Number(storedId);
    return Number.isFinite(parsedId) ? parsedId : null;
  }

  onSubmit() {
    this.errorMessage = '';

    const parentUserId = this.getCurrentParentUserId();

    if (!parentUserId) {
      this.errorMessage = "Aucun parent connecté. Veuillez vous reconnecter.";
      return;
    }

    if (!this.enfant.dateNaissance) {
      this.errorMessage = "La date de naissance est obligatoire.";
      return;
    }

    const payload: ProfilEnfant = {
      ...this.enfant,
      dateNaissance: new Date(this.enfant.dateNaissance).toISOString().slice(0, 10)
    };

    this.service.saveEnfant(payload, parentUserId).subscribe({
      next: () => {
        this.router.navigate(['/enfants']);
      },
      error: (err) => {
        console.error('Error saving enfant', err);
        this.errorMessage = "Impossible d'enregistrer l'enfant.";
      }
    });
  }

  onCancel() {
    this.router.navigate(['/enfants']);
  }
}
