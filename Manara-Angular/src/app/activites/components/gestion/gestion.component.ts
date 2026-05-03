import { ChangeDetectorRef, Component } from '@angular/core';
import { Activite } from '../../models/activite.model';
import { ActiviteService } from '../../services/activite.service';
import { filter, map, Observable, switchMap, tap } from 'rxjs';
import { AuthService } from '../../../authentification/services/auth.service';
import { UtilisateurService } from '../../../authentification/services/utilisateur.service';
import { Utilisateur } from '../../../authentification/models/utilisateur.model';
import { of } from 'rxjs';

@Component({
  selector: 'app-gestion',
  standalone: false,
  templateUrl: './gestion.component.html',
  styleUrl: './gestion.component.css',
})
export class GestionComponent {
  message: string | undefined;
  activites: Observable<Activite[]> | undefined;
  utilisateur: Utilisateur | undefined;

  constructor(private activiteService: ActiviteService, private authService: AuthService, private utilisateurService: UtilisateurService, private cdr: ChangeDetectorRef) {

  }

  ngOnInit() {
    this.activites = this.authService.currentUser$.pipe(
      filter((user): user is any => !!user && !!user.courriel),
      switchMap(user => {
        const email = user.courriel;
        return this.utilisateurService.getUtilisateursStream().pipe(
          map(allUsers => allUsers.find(u => u.courriel === email))
        );
      }),
      tap(utilisateur => {
        if (utilisateur) {
          this.utilisateur = utilisateur;
          this.cdr.detectChanges();
        }
      }),
      switchMap(utilisateur => {
        if (!utilisateur || !utilisateur.id) {
          return of([]);
        }
        const targetId = utilisateur.id;
        return this.activiteService.getPublicActivitesStream().pipe(
          map(list => list.filter(activite => 
            activite.animateurUtilisateurId === targetId
          ))
        );
      })
    );

    this.utilisateurService.loadUtilisateurs().subscribe({
      error: (err) => console.error('Erreur chargement utilisateurs', err)
    });

    this.activiteService.loadPublicActivites().subscribe({
      error: (err) => console.error('Erreur chargement activites', err)
    });
  }
}
