
import { Injectable } from "@angular/core";
import { HttpClient } from "@angular/common/http";
import { BehaviorSubject, Observable, tap } from "rxjs";
import { UTILISATEURS } from "../mock-data/mock-utilisateur";
import { Utilisateur } from "../models/utilisateur.model";


@Injectable({
  providedIn: 'root',
})
export class UtilisateurService {

    private readonly utilApiBase = '/api/utilisateurs';
    private readonly utilisateursSubject = new BehaviorSubject<Utilisateur[]>([]);

    constructor(private http: HttpClient) {}
    
    getUtilisateur():Utilisateur[] {
        return UTILISATEURS
    }

    getQueryUtilisateur(){
        return this.http.get<Utilisateur[]>('http://localhost:3000/utilisateur');
    }

    saveUtilisateur(newUtilisateur: Utilisateur) {
        return this.http.post('http://localhost:3000/utilisateur', newUtilisateur)
            .pipe(tap(() => this.refreshUtilisateurs()));
    }

    getSpringBootUtilisateur(){
        return this.http.get<Utilisateur[]>(this.utilApiBase);
    }

    getUtilisateursStream(): Observable<Utilisateur[]> {
        return this.utilisateursSubject.asObservable();
    }

    loadUtilisateurs(): Observable<Utilisateur[]> {
        return this.getSpringBootUtilisateur().pipe(
            tap((utilisateurs) => this.utilisateursSubject.next(utilisateurs))
        );
    }

    refreshUtilisateurs(): void {
        this.loadUtilisateurs().subscribe({ error: () => {} });
    }
}