import { Component, OnInit } from '@angular/core';
import { finalize } from 'rxjs';
import { Activite, ActiviteForm, AnimateurOption } from '../../models/activite.model';
import { ActiviteService } from '../../services/activite.service';
import { AuthService } from '../../../authentification/services/auth.service';

@Component({
  selector: 'app-page-activites',
  standalone: false,
  templateUrl: './page-activites.components.html',
  styleUrl: './page-activites.components.css'
})
export class PageActivitesComponents implements OnInit {
  activites: Activite[] = [];
  activitesAdmin: Activite[] = [];
  animateurs: AnimateurOption[] = [];

  isPublicLoading = false;
  hasLoadedPublic = false;

  isAdminLoading = false;
  hasLoadedAdmin = false;

  isAnimateursLoading = false;
  hasLoadedAnimateurs = false;

  isMutating = false;

  isAdmin = false;
  message = '';
  erreur = '';
  modeEditionId: number | null = null;
  private readonly loadingFallbackMs = 8000;
  private readonly loadingPerItemMs = 120;
  private readonly loadingMaxMs = 20000;

  formData: ActiviteForm = {
    titre: '',
    description: '',
    lieu: '',
    dateDebut: '',
    dateFin: '',
    frais: 0,
    placesMax: 1,
    animateurUtilisateurId: null
  };

  constructor(
    private readonly activiteService: ActiviteService,
    private readonly authService: AuthService
  ) {}

  ngOnInit(): void {
    this.activiteService.getPublicActivitesStream().subscribe((data) => {
      this.activites = data;
      this.markPublicLoaded();
    });

    this.activiteService.getAdminActivitesStream().subscribe((data) => {
      this.activitesAdmin = data;
      this.markAdminLoaded();
    });

    this.activiteService.getAnimateursStream().subscribe((data) => {
      this.animateurs = data;
      this.markAnimateursLoaded();
    });

    this.chargerActivitesPubliques();

    this.authService.currentUser$.subscribe((user) => {
      const adminActif = user?.role === 'ADMIN';
      this.isAdmin = adminActif;

      if (!adminActif) {
        this.activitesAdmin = [];
        this.animateurs = [];
        this.modeEditionId = null;
        return;
      }

      this.chargerActivitesAdmin();
      this.chargerAnimateurs();
    });
  }

  chargerActivitesPubliques(): void {
    this.erreur = '';
    this.isPublicLoading = true;
    const guard = setTimeout(() => {
      if (this.isPublicLoading) {
        this.isPublicLoading = false;
        this.hasLoadedPublic = true;
        if (!this.erreur) {
          this.erreur = 'Chargement plus long que prevu. Reessayez.';
        }
      }
    }, this.getAdaptiveTimeout(this.activites.length));

    this.activiteService.loadPublicActivites()
      .pipe(finalize(() => {
        clearTimeout(guard);
        this.isPublicLoading = false;
        this.hasLoadedPublic = true;
      }))
      .subscribe({
        next: () => {},
        error: () => {
          this.erreur = 'Impossible de charger les activités publiques.';
        }
      });
  }

  chargerActivitesAdmin(): void {
    this.erreur = '';
    this.isAdminLoading = true;
    const guard = setTimeout(() => {
      if (this.isAdminLoading) {
        this.isAdminLoading = false;
        this.hasLoadedAdmin = true;
        if (!this.erreur) {
          this.erreur = 'Chargement administrateur plus long que prevu.';
        }
      }
    }, this.getAdaptiveTimeout(this.activitesAdmin.length));

    this.activiteService.loadAdminActivites()
      .pipe(finalize(() => {
        clearTimeout(guard);
        this.isAdminLoading = false;
        this.hasLoadedAdmin = true;
      }))
      .subscribe({
        next: () => {},
        error: () => {
          this.erreur = 'Impossible de charger vos activités administrateur.';
        }
      });
  }

  chargerAnimateurs(): void {
    this.erreur = '';
    this.isAnimateursLoading = true;
    const guard = setTimeout(() => {
      if (this.isAnimateursLoading) {
        this.isAnimateursLoading = false;
        this.hasLoadedAnimateurs = true;
        if (!this.erreur) {
          this.erreur = 'Chargement des animateurs plus long que prevu.';
        }
      }
    }, this.getAdaptiveTimeout(this.animateurs.length));

    this.activiteService.loadAnimateursOptions()
      .pipe(finalize(() => {
        clearTimeout(guard);
        this.isAnimateursLoading = false;
        this.hasLoadedAnimateurs = true;
      }))
      .subscribe({
        next: () => {},
        error: () => {
          this.erreur = 'Impossible de charger la liste des animateurs.';
        }
      });
  }

  soumettreFormulaire(): void {
    this.message = '';
    this.erreur = '';

    if (!this.formData.titre || !this.formData.description || !this.formData.lieu || !this.formData.dateDebut || !this.formData.dateFin) {
      this.erreur = 'Tous les champs sont obligatoires.';
      return;
    }

    if (new Date(this.formData.dateDebut) > new Date(this.formData.dateFin)) {
      this.erreur = 'La date de début doit être avant la date de fin.';
      return;
    }

    if (!this.formData.animateurUtilisateurId) {
      this.erreur = 'Veuillez sélectionner un animateur via son nom et prénom.';
      return;
    }

    this.isMutating = true;

    if (this.modeEditionId) {
      this.activiteService.updateActivite(this.modeEditionId, this.formData)
        .pipe(finalize(() => {
          this.isMutating = false;
        }))
        .subscribe({
        next: () => {
          this.message = 'Activité mise à jour.';
          this.reinitialiserFormulaire();
          this.chargerActivitesPubliques();
          this.chargerActivitesAdmin();
        },
        error: () => {
          this.erreur = 'Échec de la mise à jour de l activité.';
        }
      });
      return;
    }

    this.activiteService.createActivite(this.formData)
      .pipe(finalize(() => {
        this.isMutating = false;
      }))
      .subscribe({
      next: () => {
        this.message = 'Activité créée.';
        this.reinitialiserFormulaire();
        this.chargerActivitesPubliques();
        this.chargerActivitesAdmin();
      },
      error: () => {
        this.erreur = 'Échec de la création de l activité.';
      }
    });
  }

  editerActivite(activite: Activite): void {
    if (!activite.id) {
      return;
    }

    this.modeEditionId = activite.id;
    this.formData = {
      titre: activite.titre,
      description: activite.description,
      lieu: activite.lieu,
      dateDebut: this.toDateTimeLocal(activite.dateDebut),
      dateFin: this.toDateTimeLocal(activite.dateFin),
      frais: activite.frais,
      placesMax: activite.placesMax,
      animateurUtilisateurId: activite.animateurUtilisateurId ?? null
    };
  }

  supprimerActivite(id?: number): void {
    if (!id) {
      return;
    }

    if (!confirm('Confirmer la suppression de cette activité ?')) {
      return;
    }

    this.isMutating = true;
    this.activiteService.deleteActivite(id)
      .pipe(finalize(() => {
        this.isMutating = false;
      }))
      .subscribe({
      next: () => {
        this.message = 'Activité supprimée.';
        this.chargerActivitesPubliques();
        this.chargerActivitesAdmin();
      },
      error: () => {
        this.erreur = 'Échec de la suppression de l activité.';
      }
    });
  }

  libelleAnimateur(activite: Activite): string {
    if (activite.animateurPrenom || activite.animateurNom) {
      return `${activite.animateurPrenom ?? ''} ${activite.animateurNom ?? ''}`.trim();
    }

    if (activite.animateurUtilisateurId) {
      return `ID ${activite.animateurUtilisateurId}`;
    }

    return 'Non assigné';
  }

  reessayerChargements(): void {
    this.message = '';
    this.erreur = '';
    this.chargerActivitesPubliques();

    if (this.isAdmin) {
      this.chargerActivitesAdmin();
      this.chargerAnimateurs();
    }
  }

  reinitialiserFormulaire(): void {
    this.modeEditionId = null;
    this.formData = {
      titre: '',
      description: '',
      lieu: '',
      dateDebut: '',
      dateFin: '',
      frais: 0,
      placesMax: 1,
      animateurUtilisateurId: null
    };
  }

  private toDateTimeLocal(value: string): string {
    const date = new Date(value);
    const pad = (n: number) => n.toString().padStart(2, '0');

    return `${date.getFullYear()}-${pad(date.getMonth() + 1)}-${pad(date.getDate())}T${pad(date.getHours())}:${pad(date.getMinutes())}`;
  }

  private getAdaptiveTimeout(itemCount: number): number {
    if (!itemCount) {
      return this.loadingFallbackMs;
    }

    const adaptive = this.loadingFallbackMs + (itemCount * this.loadingPerItemMs);
    return Math.min(adaptive, this.loadingMaxMs);
  }

  private markPublicLoaded(): void {
    if (this.isPublicLoading) {
      this.isPublicLoading = false;
    }
    if (!this.hasLoadedPublic) {
      this.hasLoadedPublic = true;
    }
    if (this.erreur.startsWith('Chargement')) {
      this.erreur = '';
    }
  }

  private markAdminLoaded(): void {
    if (this.isAdminLoading) {
      this.isAdminLoading = false;
    }
    if (!this.hasLoadedAdmin) {
      this.hasLoadedAdmin = true;
    }
    if (this.erreur.startsWith('Chargement')) {
      this.erreur = '';
    }
  }

  private markAnimateursLoaded(): void {
    if (this.isAnimateursLoading) {
      this.isAnimateursLoading = false;
    }
    if (!this.hasLoadedAnimateurs) {
      this.hasLoadedAnimateurs = true;
    }
    if (this.erreur.startsWith('Chargement')) {
      this.erreur = '';
    }
  }
}