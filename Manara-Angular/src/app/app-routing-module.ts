import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { ConnexionComponents } from './authentification/components/connexion/connexion.components';
import { AccueilComponents } from './authentification/components/accueil/accueil.components';
import { InscriptionComponents } from './authentification/components/inscription/inscription.components';
import { authGuard } from './guards/auth-guard';
import { PageEnfantComponent } from './pageEnfant/components/page-enfant/page-enfant.component';
import { FormulaireEnfantComponent } from './pageEnfant/components/formulaire-enfant/formulaire-enfant.component';
import { ConversationsComponents } from './communication/components/conversations/conversations.components';
import { ProfilComponent } from './utilisateur/components/profil/profil.component';
import { PageActivitesComponents } from './activites/components/page-activites/page-activites.components';
import { ModifNomsComponent } from './utilisateur/components/modif-noms/modif-noms.component';
import { ModifPasswordComponent } from './utilisateur/components/modif-password/modif-password.component';
import { GestionComponent } from './activites/components/gestion/gestion.component';
import { CreationActivitesComponent } from './activites/components/creation-activites/creation-activites.component';

const routes: Routes = [
  {path:'', component:AccueilComponents},
  {path:'connexion', component:ConnexionComponents},
  {path:'inscription', component:InscriptionComponents},
  {path:'creationCompte', component:InscriptionComponents, canActivate: [authGuard], data: {roles: ['ADMIN', 'ANIMATEUR']}},
  {path:'conversation', component:ConversationsComponents, canActivate: [authGuard]}, 
  {path:'activite', component:PageActivitesComponents},
  {path:'creationCompte', component:InscriptionComponents, canActivate: [authGuard]},
  {path:'conversation', component:ConversationsComponents,},
  {path:'profil', component:ProfilComponent},
  {path:'activite', component:PageActivitesComponents},
  {path:'profil/modif/noms', component:ModifNomsComponent}, 
  {path:'enfants', component:PageEnfantComponent},
  {path:'enfants/new', component:FormulaireEnfantComponent},
  {path:'creationCompte', component:InscriptionComponents, canActivate: [authGuard]},
  {path:'conversation', component:ConversationsComponents},
  {path:'profil/modif/mot_de_passe', component:ModifPasswordComponent},
  {path:'gestion', component:GestionComponent},
  {path:'gestion/activite/creation', component:CreationActivitesComponent},
];

@NgModule({
  imports: [RouterModule.forRoot(routes)],
  exports: [RouterModule]
})
export class AppRoutingModule { }
