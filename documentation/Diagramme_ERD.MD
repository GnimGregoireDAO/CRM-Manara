# Diagramme ERD — Système de Gestion d'Activités

## 1. Module Authentification

```mermaid
erDiagram

    Utilisateur {
        int id PK
        string nom
        string prenom
        string courriel UK
        string mot_de_passe
        boolean actif
        boolean verifie_par_courriel
        datetime cree_le
        datetime modifie_le
    }

    Administrateur {
        int id PK "FK -- Utilisateur"
        string matricule
    }

    Animateur {
        int id PK "FK -- Utilisateur"
        string specialite
    }

    Parent {
        int id PK "FK -- Utilisateur"
        string lien_parente "parent, tuteur, autre"
    }

    Adresse {
        int id PK
        int utilisateur_id FK
        string type "domicile, travail, facturation"
        string no_civique
        string appartement "optionnel"
        string rue
        string ville
        string province
        string code_postal
        string pays
    }

    Telephone {
        int id PK
        int utilisateur_id FK
        string type "mobile, domicile, travail, urgence"
        string indicatif_pays
        string numero
        string poste "optionnel"
        boolean recoit_sms
    }

    Utilisateur ||--o| Administrateur : "est un"
    Utilisateur ||--o| Animateur : "est un"
    Utilisateur ||--o| Parent : "est un"
    Utilisateur ||--o{ Adresse : "possede"
    Utilisateur ||--o{ Telephone : "possede"
```

---

## 2. Module Gestion

```mermaid
erDiagram

    Parent {
        int id PK "FK -- Utilisateur"
        string lien_parente
    }

    Animateur {
        int id PK "FK -- Utilisateur"
        string specialite
    }

    Administrateur {
        int id PK "FK -- Utilisateur"
        string matricule
    }

    Enfant {
        int id PK
        int parent_id FK
        string nom
        string prenom
        date date_naissance
        string allergies "optionnel"
        string notes_medicales "optionnel"
        datetime cree_le
    }

    Activite {
        int id PK
        int animateur_id FK
        int administrateur_id FK
        string titre
        string description
        string lieu
        date date_debut
        date date_fin
        float frais
        int places_max
        int places_occupees
        string statut "brouillon, publiee, annulee, terminee"
        datetime cree_le
        datetime modifie_le
    }

    Inscription {
        int id PK
        int enfant_id FK
        int activite_id FK
        int parent_id FK
        date date_inscription
        string statut "en_attente, confirmee, annulee, refusee"
        datetime cree_le
    }

    Paiement {
        int id PK
        int inscription_id FK
        float montant
        string methode "carte, virement, comptant"
        string statut "en_attente, complete, rembourse, echec"
        string reference_transaction
        datetime date_paiement
    }

    Presence {
        int id PK
        int enfant_id FK
        int activite_id FK
        int animateur_id FK
        string statut "present, absent, retard"
        string note "optionnel"
        datetime cree_le
    }

    Incident {
        int id PK
        int activite_id FK
        int animateur_id FK
        int enfant_id FK "optionnel"
        string titre
        string description
        string gravite "mineur, modere, grave"
        string statut "ouvert, en_cours, resolu"
        datetime date_incident
        datetime cree_le
    }

    Parent ||--o{ Enfant : "a comme enfant"
    Animateur ||--o{ Activite : "anime"
    Administrateur ||--o{ Activite : "cree"
    Enfant ||--o{ Inscription : "est inscrit"
    Activite ||--o{ Inscription : "contient"
    Parent ||--o{ Inscription : "inscrit"
    Inscription ||--o| Paiement : "genere"
    Enfant ||--o{ Presence : "participe"
    Activite ||--o{ Presence : "enregistre"
    Animateur ||--o{ Presence : "confirme"
    Activite ||--o{ Incident : "concerne"
    Animateur ||--o{ Incident : "rapporte"
```

---

## 3. Module Communication

```mermaid
erDiagram

    Utilisateur {
        int id PK
        string nom
        string prenom
        string courriel UK
    }

    Activite {
        int id PK
        string titre
    }

    Interaction {
        int id PK
        int auteur_id FK
        string sujet
        string statut "envoye, echec, ouvert, a_suivre, resolu"
        string type_interaction "Mail, Notification, Conversation"
        datetime cree_le
        datetime modifie_le
    }

    Mail {
        int id PK "FK -- Interaction"
        int utilisateur_id FK
        string contenu
        datetime date_lecture
    }

    Notification {
        int id PK "FK -- Interaction"
        int utilisateur_id FK
        string contenu
        string type_notif "info, avertissement, inscription, paiement"
        string lien_url "optionnel"
        boolean lu
        datetime date_lecture
    }

    Conversation {
        int id PK "FK -- Interaction"
        string type_conv "prive, activite"
        int activite_id FK "optionnel"
        boolean est_active
    }

    ConversationParticipant {
        int id PK
        int conversation_id FK
        int utilisateur_id FK
        string role "membre, admin"
        int dernier_message_lu_id
        datetime date_adhesion
    }

    MessageConversation {
        int id PK
        int conversation_id FK
        int conversation_participant_id FK
        string contenu
        string type_contenu "texte, image, fichier, systeme"
        boolean modifie
        boolean supprime
        datetime cree_le
    }

    Utilisateur ||--o{ Interaction : "auteur"
    Interaction ||--o| Mail : "est un"
    Interaction ||--o| Notification : "est un"
    Interaction ||--o| Conversation : "est un"
    Utilisateur ||--o{ Mail : "recoit"
    Utilisateur ||--o{ Notification : "recoit"
    Conversation ||--o{ ConversationParticipant : "a"
    Utilisateur ||--o{ ConversationParticipant : "participe"
    Conversation ||--o{ MessageConversation : "contient"
    ConversationParticipant ||--o{ MessageConversation : "ecrit"
    Activite ||--o{ Conversation : "a discussion"
```

---

## 4. Audit (Transversal)

```mermaid
erDiagram

    Utilisateur {
        int id PK
        string nom
        string prenom
        string courriel UK
    }

    AuditLog {
        int id PK
        int utilisateur_id FK
        string action
        string entite
        string entite_id
        string information
        string adresse_ip
        datetime date_realisation
    }

    Utilisateur ||--o{ AuditLog : "genere"
```

---

## 5. Vue globale des modules

```mermaid
graph LR
    A[Module Authentification] -->|Utilisateur| B[Module Gestion]
    A -->|Utilisateur| C[Module Communication]
    A -->|Utilisateur| D[Audit]
    B -->|Activite| C
```