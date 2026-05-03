import { ChangeDetectorRef, Component } from '@angular/core';
import { Utilisateur } from '../../../authentification/models/utilisateur.model';
import { AuthService } from '../../../authentification/services/auth.service';
import { UtilisateurService } from '../../../authentification/services/utilisateur.service';
import { ModifService } from '../../service/modif.service';
import { Router } from '@angular/router';

@Component({
  selector: 'app-modif-noms',
  standalone: false,
  templateUrl: './modif-noms.component.html',
  styleUrl: './modif-noms.component.css',
})
export class ModifNomsComponent {
  utilisateur: Utilisateur | undefined;
  private utilisateurs: Utilisateur[] = [];
  private currentCourriel: string | null = null;

  constructor(private modifService: ModifService, private authService : AuthService, private utilisateurService: UtilisateurService, private cdr: ChangeDetectorRef, private router: Router){
  }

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

  changeNoms() {
    if(this.utilisateur && this.utilisateur.nom && this.utilisateur.prenom && this.utilisateur.id) {
      const message = {
        id: this.utilisateur.id, 
        nom: this.utilisateur.nom, 
        prenom: this.utilisateur.prenom
      };
      this.modifService.modifierNoms(message).subscribe({
        next: (res) => {
          console.log('Success!', res); 
          this.authService.checkUserStatus().subscribe();
          this.router.navigate(['/profil']);
        },
        error: (err) => console.error('Error!', err)
      });
    } else {
      if(this.utilisateur && !this.utilisateur.nom) {

      }
      if(this.utilisateur && !this.utilisateur.prenom) { 

      }
    }
  }

  private updateUtilisateur(): void {
    if (!this.currentCourriel) {
      return;
    }

    this.utilisateur = this.utilisateurs.find((utilisateur) => utilisateur.courriel === this.currentCourriel);
    this.cdr.detectChanges();
  }
}
