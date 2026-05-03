import { Component } from '@angular/core';
import { Utilisateur } from "../../models/utilisateur.model";
import { AuthService } from '../../services/auth.service';
import { ActivatedRoute } from '@angular/router';
import { Router } from '@angular/router';

@Component({
  selector: 'app-connexion',
  standalone: false,
  templateUrl: './connexion.components.html',
  styleUrl: './connexion.components.css',
})
export class ConnexionComponents {

  utilisateurData: Pick<Utilisateur, 'courriel' | 'mot_de_passe'> = {
    courriel: '',
    mot_de_passe: ''
  };

  isSubmitting = false;
  errorMessage = '';
  successMessage = '';

  constructor(private readonly authService : AuthService, private readonly route: ActivatedRoute, private readonly router: Router) {}

  ngOnInit() {
    this.route.queryParamMap.subscribe((params) => {
      if (params.get('inscription') === 'ok') {
        this.successMessage = 'Inscription réussie. Vous pouvez maintenant vous connecter.';
      }
    });
  }

  connexionUtilisateur() {
    this.errorMessage = '';
    this.successMessage = '';

    if (!this.utilisateurData.courriel || !this.utilisateurData.mot_de_passe) {
      this.errorMessage = 'Courriel et mot de passe sont obligatoires.';
      return;
    }

    this.isSubmitting = true;

    this.authService.login(this.utilisateurData).subscribe({
      next: (user) => {
        if (user?.id) {
          localStorage.setItem('currentUserId', user.id.toString());
        }

        if (user?.role === 'PARENT' && user?.id) {
          localStorage.setItem('currentParentId', user.id.toString());
        } else {
          localStorage.removeItem('currentParentId');
        }

        this.router.navigateByUrl('/');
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
