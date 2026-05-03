import { NgModule, provideBrowserGlobalErrorListeners } from '@angular/core';
import { BrowserModule } from '@angular/platform-browser';
import { provideHttpClient, withInterceptors } from '@angular/common/http';

import { AppRoutingModule } from './app-routing-module';
import { App } from './app';

import { ConnexionComponents } from './authentification/components/connexion/connexion.components';
import { FormsModule } from '@angular/forms';
import { AccueilComponents } from './authentification/components/accueil/accueil.components';
import { InscriptionComponents } from './authentification/components/inscription/inscription.components';
import { authInterceptor } from './guards/auth-interceptor';
import { PageEnfantComponent } from './pageEnfant/components/page-enfant/page-enfant.component';
import { FormulaireEnfantComponent } from './pageEnfant/components/formulaire-enfant/formulaire-enfant.component';
import { ConversationsComponents } from './communication/components/conversations/conversations.components';
import { ProfilComponent } from './utilisateur/components/profil/profil.component';
import { PageActivitesComponents } from './activites/components/page-activites/page-activites.components';
import { ModifNomsComponent } from './utilisateur/components/modif-noms/modif-noms.component';
import { ModifPasswordComponent } from './utilisateur/components/modif-password/modif-password.component';
import { GestionComponent } from './activites/components/gestion/gestion.component';
import { CreationActivitesComponent } from './activites/components/creation-activites/creation-activites.component';

@NgModule({
  declarations: [
    App,
    ConnexionComponents,
    AccueilComponents,
    InscriptionComponents,
    PageEnfantComponent,
    FormulaireEnfantComponent,
    ConversationsComponents,
    ProfilComponent,
    PageActivitesComponents,
    ModifNomsComponent,
    ModifPasswordComponent,
    GestionComponent,
    CreationActivitesComponent,
  ],
  imports: [BrowserModule, AppRoutingModule, FormsModule],
  providers: [
    provideBrowserGlobalErrorListeners(),
    provideHttpClient(withInterceptors([authInterceptor])),
  ],
  bootstrap: [App],
})
export class AppModule {}
