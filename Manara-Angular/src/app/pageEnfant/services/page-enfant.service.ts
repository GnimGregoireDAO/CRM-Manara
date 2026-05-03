import { HttpClient } from "@angular/common/http";
import { Injectable } from "@angular/core";
import { BehaviorSubject, Observable, tap } from "rxjs";
import { ProfilEnfant } from "../models/page-enfant.model";

@Injectable({
  providedIn: 'root'
})
export class PageEnfantService {
  private readonly apiUrl = '/api/enfants';
  private readonly enfantsSubject = new BehaviorSubject<ProfilEnfant[]>([]);
  private currentParentUserId: number | null = null;

  constructor(private readonly http: HttpClient){}

  getEnfants(): Observable<ProfilEnfant[]> {
    return this.http.get<ProfilEnfant[]>(this.apiUrl);
  }

  getEnfantsStream(): Observable<ProfilEnfant[]> {
    return this.enfantsSubject.asObservable();
  }

  saveEnfant(enfant: ProfilEnfant, userId: number): Observable<ProfilEnfant> {
    this.currentParentUserId = userId;
    return this.http
      .post<ProfilEnfant>(`${this.apiUrl}/save?parentId=${userId}`, enfant)
      .pipe(tap(() => this.refreshEnfantsIfReady()));
  }

  getEnfantsParParent(userId: number): Observable<ProfilEnfant[]> {
    return this.http.get<ProfilEnfant[]>(`${this.apiUrl}/all?parentId=${userId}`);
  }

  loadEnfantsParParent(userId: number): Observable<ProfilEnfant[]> {
    this.currentParentUserId = userId;
    return this.http
      .get<ProfilEnfant[]>(`${this.apiUrl}/all?parentId=${userId}`)
      .pipe(tap((enfants) => this.enfantsSubject.next(enfants)));
  }

  supprimerEnfant(id: number): Observable<void> {
    return this.http
      .delete<void>(`${this.apiUrl}/${id}`)
      .pipe(tap(() => this.refreshEnfantsIfReady()));
  }

  private refreshEnfantsIfReady(): void {
    if (this.currentParentUserId === null) {
      return;
    }

    this.http
      .get<ProfilEnfant[]>(`${this.apiUrl}/all?parentId=${this.currentParentUserId}`)
      .subscribe({
        next: (enfants) => this.enfantsSubject.next(enfants),
        error: () => {}
      });
  }
}
