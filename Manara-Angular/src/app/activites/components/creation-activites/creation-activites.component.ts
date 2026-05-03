import { Component } from '@angular/core';
import { Data } from '@angular/router';
import { AuthService } from '../../../authentification/services/auth.service';
import { UtilisateurService } from '../../../authentification/services/utilisateur.service';
import { Utilisateur } from '../../../authentification/models/utilisateur.model';
import { ActiviteService } from '../../services/activite.service';

@Component({
  selector: 'app-creation-activites',
  standalone: false,
  templateUrl: './creation-activites.component.html',
  styleUrl: './creation-activites.component.css',
})
export class CreationActivitesComponent {
  utilisateur: Utilisateur | undefined;

  constructor(private authService : AuthService, private utilisateurService: UtilisateurService, private activitesService: ActiviteService) {

  }

  creation(titre: string, description: string, lieu: string, dateDebut: string, dateFin: string, frais: string, placesMax: string) {
    let courriel = "";
    this.authService.checkUserStatus().subscribe();
    this.authService.currentUser$.subscribe(user => {
      if (user?.courriel) {
        courriel = user.courriel;
      }
    });
    

    this.utilisateurService.getSpringBootUtilisateur().subscribe((data) => {
      if(data) {
        this.utilisateur = data.find((utilisateur) => utilisateur.courriel == courriel)
      }
    });
    
    if(this.utilisateur && this.utilisateur.id) {
      const message = {
      titre: titre,
      description: description,
      lieu: lieu,
      dateDebut: new Date(dateDebut).toISOString(),
      dateFin: new Date(dateFin).toISOString(),
      frais: parseFloat(frais),
      placesMax: parseInt(placesMax),
      animateurUtilisateurId: this.utilisateur.id
    }
    console.log(message);
    console.log(this.activitesService.createActivite(message).subscribe({
                next: (res) => {
                  console.log('Success!', res); 
                },
                error: (err) => console.error('Error!', err)
              }));
    }
    
  }
}
