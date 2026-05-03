import { ChangeDetectorRef, Component } from '@angular/core';
import { Utilisateur } from '../../../authentification/models/utilisateur.model';
import { AuthService } from '../../../authentification/services/auth.service';
import { UtilisateurService } from '../../../authentification/services/utilisateur.service';

@Component({
  selector: 'app-profil',
  standalone: false,
  templateUrl: './profil.component.html',
  styleUrl: './profil.component.css',
})
export class ProfilComponent {
  utilisateur : Utilisateur | undefined 
  message: string | undefined
  private utilisateurs: Utilisateur[] = [];
  private currentCourriel: string | null = null;


  constructor(private authService : AuthService, private utilisateurService: UtilisateurService, private cdr: ChangeDetectorRef) {};


  ngOnInit() {
    this.authService.checkUserStatus().subscribe();

    this.authService.currentUser$.subscribe(user => {
      this.currentCourriel = user?.courriel ?? null;
      this.updateUtilisateur();
    });

    this.utilisateurService.getUtilisateursStream().subscribe((data) => {
      this.utilisateurs = data;
      this.updateUtilisateur();
    });

    this.utilisateurService.loadUtilisateurs().subscribe({
      error: (err) => console.error('Erreur chargement utilisateurs', err)
    });
  }

  private updateUtilisateur(): void {
    if (!this.currentCourriel) {
      return;
    }

    this.utilisateur = this.utilisateurs.find((utilisateur) => utilisateur.courriel === this.currentCourriel);
    this.cdr.detectChanges();
  }
}

