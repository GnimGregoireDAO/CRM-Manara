import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { BehaviorSubject, catchError, map, Observable, tap, throwError } from 'rxjs';
import { Utilisateur } from '../models/utilisateur.model';
import { Router } from '@angular/router';

@Injectable({
  providedIn: 'root',
})
export class AuthService {

  private readonly authApiBase = '/api/auth';

  // Exposed for guard compatibility
  /*private*/ loggedIn = new BehaviorSubject<boolean>(false);
  isLoggedIn$ = this.loggedIn.asObservable();
  /*private*/ currentUser = new BehaviorSubject<Utilisateur | null>(null);
  currentUser$ = this.currentUser.asObservable();

  constructor(private http: HttpClient, private router: Router) {}

  login(credentials: Pick<Utilisateur, 'courriel' | 'mot_de_passe'>): Observable<Utilisateur> {
    return this.http
      .post<{ message: string; user: Utilisateur }>(
        `${this.authApiBase}/login`,
        {
          courriel: credentials.courriel,
          password: credentials.mot_de_passe,
        },
        { withCredentials: true }
      )
      .pipe(
        map((response) => response.user),
        tap((user) => {
          this.loggedIn.next(true);
          this.currentUser.next(user);
        }),
        catchError((err) => throwError(() => this.extractErrorMessage(err)))
      );
  }

  register(payload: {
    nom: string;
    prenom: string;
    courriel: string;
    password: string;
    confirmPassword: string;
    role?: string;
  }): Observable<{ message: string }> {
    return this.http
      .post<{ message: string }>(`${this.authApiBase}/register`, payload, { withCredentials: true })
      .pipe(catchError((err) => throwError(() => this.extractErrorMessage(err))));
  }

  logout() {
    return this.http.post<{ message: string }>(`${this.authApiBase}/logout`, {}, { withCredentials: true }).pipe(
      tap(() => {
        this.loggedIn.next(false);
        this.currentUser.next(null);
        this.router.navigate(['/connexion']);
      }),
      catchError((err) => throwError(() => this.extractErrorMessage(err)))
    );
  }

  checkUserStatus() {
    return this.http.get<Utilisateur>(`${this.authApiBase}/me`, { withCredentials: true }).pipe(
      tap((user) => {
        this.loggedIn.next(true);
        this.currentUser.next(user);
      }),
      catchError(() => {
        this.loggedIn.next(false);
        this.currentUser.next(null);
        return throwError(() => 'Aucune session active');
      })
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
}
