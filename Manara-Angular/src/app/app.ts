import { Component, signal } from '@angular/core';
import { AuthService } from './authentification/services/auth.service';
import { Utilisateur } from './authentification/models/utilisateur.model';
import { Observable } from 'rxjs';
import { Router } from '@angular/router';

@Component({
  selector: 'app-root',
  templateUrl: './app.html',
  standalone: false,
  styleUrl: './app.css'
})
export class App {
  user$: Observable<Utilisateur | null>;
  utilisateur : Utilisateur | undefined 
  isLoggedIn : Boolean = false
  protected readonly title = signal('Manara-Angular');

  constructor(private authService : AuthService, public route: Router) {
    this.authService.isLoggedIn$.subscribe((status) => {
      this.isLoggedIn = status;
      console.log("UI updated: user is logged in?", status);
    });

    this.user$ = this.authService.currentUser$;
    /*
    this.authService.currentUser$.subscribe((status) => {
      
      
    });*/
    
    
  }

  
  ngOnInit() {
    this.authService.checkUserStatus().subscribe({
      error: () => {
        // No active session at startup is an expected state.
      }
    });
    this.authService.currentUser$.subscribe(user => {
      if (user) {
        this.utilisateur = user
      } else {
        this.utilisateur = undefined;
      }
    });
  }

  deconnexionUtilisateur() {
    this.authService.logout().subscribe({
    next: () => {
      //console.log('Successfully logged out');
      // The redirection is already handled in your service's tap()!
    },
    error: (err) => {
      console.error('Logout failed', err);
    }
  });
  }
}
