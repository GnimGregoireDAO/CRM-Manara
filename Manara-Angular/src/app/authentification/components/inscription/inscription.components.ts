import { Component, OnInit } from '@angular/core';
import { Utilisateur } from '../../models/utilisateur.model';
import { AuthService } from '../../services/auth.service';
import { Router } from '@angular/router';

@Component({
  selector: 'app-inscription',
  standalone: false,
  templateUrl: './inscription.components.html',
  styleUrl: './inscription.components.css',
})
export class InscriptionComponents implements OnInit {

  private readonly strongPasswordRegex = /^(?=.*\d)(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&+=!])(?=\S+$).{8,}$/;

  utilisateurData: Utilisateur = {
    nom: '',
    prenom: '',
    courriel: '',
    mot_de_passe: '',
    compte_actif: false,
    compte_verifie: false,
    date_de_creation: new Date(),
    date_de_modification: new Date(),
    role: "PARENT"
  };

  confirmPassword = '';
  isSubmitting = false;
  errorMessage = '';
  successMessage = '';
  isCreationCompteMode = false;
  readonly rolesDisponibles = ['PARENT', 'ANIMATEUR', 'ADMIN'];

  constructor(
    private readonly authService : AuthService,
    private readonly router: Router
  ) {}

  ngOnInit() {
    this.isCreationCompteMode = this.router.url.startsWith('/creationCompte');

    if (!this.isCreationCompteMode) {
      this.utilisateurData.role = 'PARENT';
    }
  }

  newInscription() {
    this.errorMessage = '';
    this.successMessage = '';

    if (!this.utilisateurData.nom || !this.utilisateurData.prenom || !this.utilisateurData.courriel || !this.utilisateurData.mot_de_passe) {
      this.errorMessage = 'Tous les champs sont obligatoires.';
      return;
    }

    if (this.utilisateurData.mot_de_passe !== this.confirmPassword) {
      this.errorMessage = 'Les mots de passe ne correspondent pas.';
      return;
    }

    if (!this.strongPasswordRegex.test(this.utilisateurData.mot_de_passe)) {
      this.errorMessage = 'Le mot de passe doit contenir au moins 8 caracteres, une majuscule, une minuscule, un chiffre et un caractere special.';
      return;
    }

    this.isSubmitting = true;

    this.authService.register({
      nom: this.utilisateurData.nom,
      prenom: this.utilisateurData.prenom,
      courriel: this.utilisateurData.courriel,
      password: this.utilisateurData.mot_de_passe,
      confirmPassword: this.confirmPassword,
      role: this.utilisateurData.role
    }).subscribe({
      next: () => {
        if (this.isCreationCompteMode) {
          this.successMessage = 'Compte créé avec succès.';
          this.utilisateurData = {
            nom: '',
            prenom: '',
            courriel: '',
            mot_de_passe: '',
            compte_actif: false,
            compte_verifie: false,
            date_de_creation: new Date(),
            date_de_modification: new Date(),
            role: 'PARENT'
          };
          this.confirmPassword = '';
          return;
        }

        this.router.navigate(['/connexion'], { queryParams: { inscription: 'ok' } });
      },
      error: (err: string) => {
        this.errorMessage = err;
        this.isSubmitting = false;
      },
      complete: () => {
        this.isSubmitting = false;
      }
    });
  }
}
