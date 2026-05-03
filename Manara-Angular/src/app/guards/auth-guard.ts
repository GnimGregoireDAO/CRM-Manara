import { inject } from '@angular/core';
import { CanActivateFn, Router } from '@angular/router';
import { AuthService } from '../authentification/services/auth.service';

export const authGuard: CanActivateFn = (route, state) => {
  const router = inject(Router);
  const authService = inject(AuthService); 
  
  const utilisateur = authService.currentUser.value;
  const isLoggedIn = authService.loggedIn.value;
  // cette page servira d'équivalent au SecurityConfig de Java
  // les pages qui auront besoin de sécurité aura canActivate: [authGuard] sur le app-routing-module

  // check d'abord si l'utilisateur est connecter
  /*
  if (!isLoggedIn) {
    alert("you are not connected")
    return router.parseUrl('/connexion');
  } 
  */
  
  
  // check si l'utilisateur à le role requis pour aller à la page
  const rolePermis = route.data['roles'] as Array<string>;
  // si une route demande un role spécifique, check si l'utilisateur a l'un d'entre eux
  if (rolePermis && !rolePermis.includes(utilisateur?.role || '')) {
    alert("Accès refusé : vous n'avez pas le rôle " + rolePermis);
    return router.parseUrl('/'); 
  }

  return true
};
