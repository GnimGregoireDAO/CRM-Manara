# Diagramme de Cas d'Utilisation

```plantuml
@startuml Diagramme de Cas d Utilisation

top to bottom direction
skinparam actorStyle awesome
skinparam packageStyle rectangle
skinparam defaultFontSize 12

skinparam usecase {
  BackgroundColor #FEFECE
  BorderColor #A80036
  ArrowColor #333333
  FontSize 11
}

skinparam rectangle {
  BackgroundColor #F5F5FF
  BorderColor #4444AA
  FontSize 14
  FontStyle bold
}

skinparam actor {
  FontSize 12
}

actor "Parent /\nTuteur" as Parent
actor "Animateur" as Animateur
actor "Administrateur" as Admin

rectangle "Systeme de Gestion d Activites" {

  package "Authentification" {
    usecase "Creer compte" as UC1
    usecase "Connexion" as UC2
  }

  package "Gestion" {
    usecase "Gerer activites /\nGerer inscriptions" as UC3
    usecase "Gerer enfants" as UC5
    usecase "Inscription\nenfant" as UC6
  }

  package "Consultation et Communication" {
    usecase "Observer\nactivites" as UC7
    usecase "Consulter liste\ninscrits" as UC8
    usecase "Informer\nactivites" as UC9
    usecase "Converser" as UC4
  }

  package "Processus communs" #EEFFEE {
    usecase "Verifier\ninformations" as UC_Verif
    usecase "Rediriger vers\ntableau de bord" as UC_Redirect
  }

  package "Extensions - Creation compte" #FFF5EE {
    usecase "Inscription via\nreseau social" as UC_Social
    usecase "Validation par\ncourriel" as UC_Courriel
  }

  package "Extensions - Connexion" #FFF5EE {
    usecase "Connexion via\nreseau social" as UC_ConnSocial
    usecase "Validation\n2FA" as UC_2FA
    usecase "Recuperer\nmot de passe" as UC_MDP
  }

  usecase "Payer\nactivite" as UC_Payer
}

actor "Reseau Social\n(Facebook/Google)" as ReseauSocial
actor "Systeme de\nCourriel" as Courriel
actor "Systeme de\nPaiement" as Paiement

Parent -- UC1
Parent -- UC2
Parent -- UC7
Parent -- UC4
Parent -- UC5
Parent -- UC6

Animateur -- UC1
Animateur -- UC2
Animateur -- UC7
Animateur -- UC4
Animateur -- UC8
Animateur -- UC9

Admin -- UC1
Admin -- UC2
Admin -- UC7
Admin -- UC3
Admin -- UC4

UC1 ..> UC_Verif : //include//
UC2 ..> UC_Verif : //include//
UC1 ..> UC_Redirect : //include//
UC2 ..> UC_Redirect : //include//

UC1 <.. UC_Social : //extend//
UC1 <.. UC_Courriel : //extend//
UC2 <.. UC_ConnSocial : //extend//
UC2 <.. UC_2FA : //extend//
UC2 <.. UC_MDP : //extend//
UC6 <.. UC_Payer : //extend//

UC_Social -- ReseauSocial
UC_ConnSocial -- ReseauSocial
UC_Courriel -- Courriel
UC_MDP -- Courriel
UC_2FA -- Courriel
UC_Payer -- Paiement

@enduml
```