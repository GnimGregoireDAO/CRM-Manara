import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { BehaviorSubject, Observable, tap } from 'rxjs';
import { retry, timeout } from 'rxjs/operators';
import { Activite, ActiviteForm, AnimateurOption } from '../models/activite.model';

@Injectable({
  providedIn: 'root'
})
export class ActiviteService {
  private readonly apiBase = '/api/activites';
  private readonly requestTimeoutMs = 10000;
  private readonly publicActivitesSubject = new BehaviorSubject<Activite[]>([]);
  private readonly adminActivitesSubject = new BehaviorSubject<Activite[]>([]);
  private readonly animateursSubject = new BehaviorSubject<AnimateurOption[]>([]);

  constructor(private readonly http: HttpClient) {}

  getPublicActivites(): Observable<Activite[]> {
    return this.http
      .get<Activite[]>(this.apiBase, { withCredentials: true })
      .pipe(timeout(this.requestTimeoutMs), retry(1));
  }

  getPublicActivitesStream(): Observable<Activite[]> {
    return this.publicActivitesSubject.asObservable();
  }

  getAdminActivites(): Observable<Activite[]> {
    return this.http
      .get<Activite[]>(`${this.apiBase}/admin`, { withCredentials: true })
      .pipe(timeout(this.requestTimeoutMs), retry(1));
  }

  getAdminActivitesStream(): Observable<Activite[]> {
    return this.adminActivitesSubject.asObservable();
  }

  getAnimateursOptions(): Observable<AnimateurOption[]> {
    return this.http
      .get<AnimateurOption[]>(`${this.apiBase}/animateurs`, { withCredentials: true })
      .pipe(timeout(this.requestTimeoutMs), retry(1));
  }

  getAnimateursStream(): Observable<AnimateurOption[]> {
    return this.animateursSubject.asObservable();
  }

  loadPublicActivites(): Observable<Activite[]> {
    return this.getPublicActivites()
      .pipe(tap((activites) => this.publicActivitesSubject.next(activites)));
  }

  loadAdminActivites(): Observable<Activite[]> {
    return this.getAdminActivites()
      .pipe(tap((activites) => this.adminActivitesSubject.next(activites)));
  }

  loadAnimateursOptions(): Observable<AnimateurOption[]> {
    return this.getAnimateursOptions()
      .pipe(tap((animateurs) => this.animateursSubject.next(animateurs)));
  }

  createActivite(payload: ActiviteForm): Observable<Activite> {
    return this.http
      .post<Activite>(this.apiBase, payload, { withCredentials: true })
      .pipe(timeout(this.requestTimeoutMs), tap(() => this.refreshActivites()));
  }

  updateActivite(id: number, payload: ActiviteForm): Observable<Activite> {
    return this.http
      .put<Activite>(`${this.apiBase}/${id}`, payload, { withCredentials: true })
      .pipe(timeout(this.requestTimeoutMs), tap(() => this.refreshActivites()));
  }

  deleteActivite(id: number): Observable<void> {
    return this.http
      .delete<void>(`${this.apiBase}/${id}`, { withCredentials: true })
      .pipe(timeout(this.requestTimeoutMs), tap(() => this.refreshActivites()));
  }

  private refreshActivites(): void {
    this.loadPublicActivites().subscribe({ error: () => {} });
    this.loadAdminActivites().subscribe({ error: () => {} });
  }
}