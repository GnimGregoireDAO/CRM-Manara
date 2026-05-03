import { ChangeDetectorRef, Component } from '@angular/core';
import { ModifService } from '../../service/modif.service';
import { AuthService } from '../../../authentification/services/auth.service';
import { UtilisateurService } from '../../../authentification/services/utilisateur.service';
import { Router } from '@angular/router';
import { Utilisateur } from '../../../authentification/models/utilisateur.model';

@Component({
  selector: 'app-modif-password',
  standalone: false,
  templateUrl: './modif-password.component.html',
  styleUrl: './modif-password.component.css',
})
export class ModifPasswordComponent {
  utilisateur: Utilisateur | undefined;
  private readonly strongPasswordRegex = /^(?=.*\d)(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&+=!])(?=\S+$).{8,}$/;
  erreurAncient: string | undefined;
  erreurNouveau: string | undefined;
  erreurConfirm: string | undefined;
  private utilisateurs: Utilisateur[] = [];
  private currentCourriel: string | null = null;


constructor(private modifService: ModifService, private authService : AuthService, private utilisateurService: UtilisateurService, private router: Router, private cdr: ChangeDetectorRef){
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
  

  changePassword(ancient:string, nouveau:string, confirm:string) {
    this.erreurAncient = "";
    this.erreurNouveau = "";
    this.erreurConfirm = "";

    if(nouveau === confirm && this.utilisateur && this.utilisateur.id){
      if(this.strongPasswordRegex.test(nouveau)) {
        this.modifService.validerMotDePasse(ancient, this.utilisateur.id).subscribe({
        next: (isValid) => {
          if (isValid) {
            if(this.utilisateur && this.utilisateur.id) {
              let message = {id: this.utilisateur.id, mot_de_passe: nouveau}
              this.modifService.modifierMotDePasse(message).subscribe({
                next: (res) => {
                  console.log('Success!', res); 
                  this.authService.checkUserStatus().subscribe();
                  this.router.navigate(['/profil']);
                },
                error: (err) => console.error('Error!', err)
              }); 
            }
            
          } else {
            this.erreurAncient = "Ancient mot de passe incorrect.";
            this.cdr.detectChanges();
          }
        },
        error: (err) => console.error('Erreur de communication avec le serveur', err)
       });
      } else {
        this.erreurNouveau = "Le mot de passe doit contenir au moins 8 caracteres, une majuscule, une minuscule, un chiffre et un caractere special.";
      }
    } else {
      this.erreurConfirm = "Les mots de passe ne correspondent pas.";
    }
    this.cdr.detectChanges();
  }

  private updateUtilisateur(): void {
    if (!this.currentCourriel) {
      return;
    }

    this.utilisateur = this.utilisateurs.find((utilisateur) => utilisateur.courriel === this.currentCourriel);
    this.cdr.detectChanges();
  }
}
