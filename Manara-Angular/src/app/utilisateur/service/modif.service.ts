import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { catchError, Observable, tap, throwError } from 'rxjs';
import { UtilisateurService } from '../../authentification/services/utilisateur.service';

@Injectable({
  providedIn: 'root',
})
export class ModifService {
  private readonly comApi = '/api/utilisateurs';

  constructor(private readonly http: HttpClient, private readonly utilisateurService: UtilisateurService) {

  }

  modifierNoms(payload: {id: number, nom: string, prenom: string}) {
    return this.http.post(`${this.comApi}/modif/noms`, payload, { withCredentials: true })
        .pipe(
          tap(() => this.utilisateurService.refreshUtilisateurs()),
          catchError((err) => throwError(() => this.extractErrorMessage(err)))
        );
  }

  private extractErrorMessage(error: unknown): string {
    if (typeof error === 'object' && error !== null) {
      const err = error as { error?: { message?: string; errors?: string[] } };

      if (err.error?.errors && err.error.errors.length > 0) {
        return err.error.errors.join(' ');
      }

      if (err.error?.message) {
        return err.error.message;
      }
    }

    return 'Une erreur inattendue est survenue.';
  }

  validerMotDePasse(motDePasse: string, id: number): Observable<boolean> {
    let payload = {id: id, mot_de_passe: motDePasse}
    return this.http.post<boolean>(`${this.comApi}/valider/mot_de_passe`, payload, { withCredentials: true });
  }

  modifierMotDePasse(payload: {id: number, mot_de_passe: string}) {
    return this.http.post(`${this.comApi}/modif/mot_de_passe`, payload, { withCredentials: true })
        .pipe(
          tap(() => this.utilisateurService.refreshUtilisateurs()),
          catchError((err) => throwError(() => this.extractErrorMessage(err)))
        );
  }
}
