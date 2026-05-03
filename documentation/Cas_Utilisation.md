# Cas d'utilisation : Description narrative

---

## 1. Créer compte

| Élément | Détail |
|---|---|
| **Nom** | Créer compte |
| **Acteurs** | Utilisateurs (Parent / Animateur / Administrateur) |
| **Objectif** | Permettre à un Utilisateur de créer son compte et l'inscrire dans la base de données |
| **Règle d'initiation (RI)** | Utilisateur rentre ses informations dans le formulaire d'inscription |
| **Règle de terminaison (RT)** | Utilisateur est dirigé vers son tableau de bord |

### Scénario nominal

1. Le site affiche la page d'accueil et le bouton de création de compte.
2. L'utilisateur clique sur le bouton de création de compte.
3. L'utilisateur saisit ses informations dans le formulaire de création de compte.
4. L'utilisateur clique sur le bouton **« Créer compte »**.
5. Le site vérifie la pertinence des informations rentrées.
6. Les informations sont correctes.
7. Le compte de l'utilisateur est créé, mappé vers son type et il est redirigé vers son tableau de bord.

### Scénarios d'exception

**1. Informations incomplètes ou incorrectes :**

- L'utilisateur saisit des informations incomplètes ou incorrectes.
- Le site affiche un message d'erreur et demande à l'utilisateur de corriger les informations.
- L'utilisateur corrige les informations et clique à nouveau sur **« Créer compte »**.
- Le site vérifie à nouveau les informations.

**2. Compte déjà existant :**

- L'utilisateur saisit une adresse électronique (ou autre) déjà utilisée pour un autre compte.
- Le site affiche un message indiquant que le compte existe déjà.
- L'utilisateur peut soit récupérer son mot de passe, soit utiliser une autre adresse électronique.

### Scénarios alternatifs

**1. Inscription via un réseau social :**

- L'utilisateur choisit de s'inscrire via un réseau social (par exemple, Facebook ou Google).
- Le site redirige l'utilisateur vers la page de connexion du réseau social choisi.
- L'utilisateur autorise l'accès à ses informations de profil.
- Le site récupère les informations nécessaires depuis le profil du réseau social.
- Le compte de l'utilisateur est créé automatiquement et il est redirigé vers son tableau de bord.

**2. Inscription avec validation par courriel :**

- L'utilisateur saisit ses informations dans le formulaire de création de compte.
- Le site envoie un courriel de validation à l'adresse fournie par l'utilisateur.
- Le site valide le compte et redirige l'utilisateur vers son tableau de bord.

---

## 2. Connexion

| Élément | Détail |
|---|---|
| **Nom** | Connexion |
| **Acteurs** | Utilisateurs |
| **Objectif** | Permettre à un utilisateur de se connecter à son compte existant |
| **Règle d'initiation (RI)** | Utilisateur saisit ses identifiants dans le formulaire de connexion |
| **Règle de terminaison (RT)** | Utilisateur est dirigé vers son tableau de bord |

### Scénario nominal

1. Le site affiche la page d'accueil et le bouton de connexion.
2. L'utilisateur clique sur le bouton de connexion.
3. L'utilisateur saisit son nom d'utilisateur et son mot de passe dans le formulaire de connexion.
4. L'utilisateur clique sur le bouton **« Connexion »**.
5. Le site vérifie la pertinence des informations saisies.
6. Les informations sont correctes.
7. L'utilisateur est connecté à son compte et est redirigé vers son tableau de bord.

### Scénarios d'exception

**1. Informations incorrectes :**

- L'utilisateur saisit des identifiants incorrects.
- Le site affiche un message d'erreur et demande à l'utilisateur de vérifier ses identifiants.
- L'utilisateur saisit à nouveau ses identifiants et clique sur **« Connexion »**.
- Le site vérifie à nouveau les informations.

**2. Compte inexistant :**

- L'utilisateur saisit un nom d'utilisateur ou une adresse électronique qui n'existe pas dans la base de données.
- Le site affiche un message indiquant que le compte n'existe pas.
- L'utilisateur peut soit créer un nouveau compte, soit vérifier les informations saisies.

**3. Mot de passe oublié :**

- L'utilisateur clique sur le lien **« Mot de passe oublié »**.
- Le site demande à l'utilisateur de saisir son adresse électronique pour la récupération du mot de passe.
- L'utilisateur saisit son adresse électronique et clique sur **« Envoyer »**.
- Le site envoie un courriel de récupération de mot de passe à l'adresse fournie.

### Scénarios alternatifs

**1. Connexion via un réseau social :**

- L'utilisateur choisit de se connecter via un réseau social (par exemple, Facebook ou Google).
- Le site redirige l'utilisateur vers la page de connexion du réseau social choisi.
- L'utilisateur autorise l'accès à ses informations de profil.
- Le site vérifie les informations et connecte l'utilisateur à son compte.
- L'utilisateur est redirigé vers son tableau de bord.

**2. Connexion avec validation à deux facteurs :**

- L'utilisateur saisit ses identifiants dans le formulaire de connexion.
- Le site demande à l'utilisateur de saisir un code de validation envoyé sur son téléphone ou son courriel.
- L'utilisateur saisit le code de validation et clique sur **« Valider »**.
- Le site vérifie le code et connecte l'utilisateur à son compte.
- L'utilisateur est redirigé vers son tableau de bord.

---

## 3. Gérer ses activités / Gérer inscriptions

| Élément | Détail |
|---|---|
| **Nom** | Gérer ses activités / Gérer inscriptions |
| **Acteurs** | Administrateur |
| **Objectif** | Permettre de modifier, de créer et de supprimer les activités |
| **Règle d'initiation (RI)** | Administrateur clique sur le lien de navigation qui amène à la page de gestion des activités |
| **Règle de terminaison (RT)** | L'administrateur est redirigé vers la page d'affichage des activités |

### Scénario nominal

1. L'administrateur se connecte à son compte.
2. Le site affiche le Dashboard et il clique sur le lien de navigation **Gestion Activités**.
3. Le site affiche les différentes activités existantes.
4. L'administrateur clique sur l'icône représentant l'action à réaliser (modifier, supprimer) sur les activités existantes ou clique sur le bouton de création d'activités.
5. Le site lui demande de confirmer son choix s'il supprime, sinon il est dirigé vers la page de création d'activité ou celui de la modification d'activité.
6. Les données de l'activité sont enregistrées dans la base de données.

### Scénarios d'exception

**1. Erreur de saisie :**

- L'administrateur est dirigé vers la page de manipulation des activités et saisit des informations incorrectes ou incomplètes.
- Le site affiche un message d'erreur et demande à l'administrateur de corriger les informations.
- L'administrateur corrige les informations et enregistre à nouveau.

**2. Problème de connexion :**

- La connexion internet de l'administrateur est interrompue pendant la gestion des activités.
- Le site affiche un message d'erreur indiquant que les modifications n'ont pas pu être enregistrées.
- L'administrateur rétablit la connexion et relance le processus de gestion des activités.

---

## 4. Converser

| Élément | Détail |
|---|---|
| **Nom** | Converser |
| **Acteurs** | Administrateurs, Parents, Animateurs |
| **Objectif** | Permettre la communication de l'administrateur avec les membres d'une activité |
| **Règle d'initiation (RI)** | L'administrateur clique sur le bouton de discussion dans son Dashboard |
| **Règle de terminaison (RT)** | L'administrateur a fini de communiquer et clique sur le bouton de retour |

### Scénario nominal

1. L'administrateur se connecte à son compte.
2. Le site affiche le Dashboard et il clique sur le bouton du module de discussion.
3. Le site affiche les différentes conversations des différentes activités possibles.
4. L'administrateur accède à la conversation choisie ou crée une nouvelle en choisissant le parent ou l'animateur.
5. L'administrateur communique avec son ou ses interlocuteurs.

---

## 5. Gérer enfants

| Élément | Détail |
|---|---|
| **Nom** | Gérer enfants |
| **Acteurs** | Parents / Tuteurs |
| **Objectif** | Permettre de modifier, de créer et de supprimer les profils enfants |
| **Règle d'initiation (RI)** | Le parent clique sur le lien de navigation qui amène à la page de gestion des enfants |
| **Règle de terminaison (RT)** | Le parent est redirigé vers son dashboard |

### Scénario nominal

1. Le parent se connecte à son compte.
2. Le site affiche le Dashboard et il clique sur le lien de navigation **Gestion Enfants**.
3. Le site affiche ses différents enfants.
4. Le parent clique sur l'icône représentant l'action à réaliser (modifier, supprimer) sur les profils de ses enfants ou clique sur le bouton de création d'un nouveau profil enfant.
5. Le site lui demande de confirmer son choix s'il supprime, sinon il est dirigé vers la page de création de profil enfant ou celui de la modification de profil enfant.
6. Les données de l'enfant sont enregistrées dans la base de données.

---

## 6. Inscription Enfant

| Élément | Détail |
|---|---|
| **Nom** | Inscription Enfant |
| **Acteurs** | Parents / Tuteurs |
| **Objectif** | Permettre d'inscrire son enfant à une activité |
| **Règle d'initiation (RI)** | Le parent clique sur le bouton qui amène à la boîte modale de confirmation d'inscription |
| **Règle de terminaison (RT)** | Le parent est redirigé vers son dashboard |

### Scénario nominal

1. Le parent se connecte à son compte.
2. Le site affiche le Dashboard et il clique sur l'activité voulue (*Observer Activités*).
3. Le site affiche les détails de l'activité et le nombre de places restantes.
4. Le parent clique sur l'icône représentant l'inscription de son enfant à cette activité.
5. Le site lui demande de confirmer son choix et le dirige vers le paiement de l'activité s'il est requis, sinon l'enfant est ajouté à l'activité.
6. Le nombre de participations à l'activité est incrémenté et le parent reçoit un email de confirmation de l'inscription.

---

## 7. Observer activités

| Élément | Détail |
|---|---|
| **Nom** | Observer activités |
| **Acteurs** | Administrateurs / Parents / Animateurs |
| **Objectif** | Permettre de visualiser la liste d'activités |
| **Règle d'initiation (RI)** | L'utilisateur se connecte et arrive sur son dashboard |
| **Règle de terminaison (RT)** | L'utilisateur revient au dashboard normal |

### Scénario nominal

1. L'utilisateur se connecte à son compte.
2. Le site affiche son Dashboard et les activités auxquelles il a accès (seul l'admin peut voir toutes les activités).
3. Le site affiche un échantillon des activités disponibles et le nombre de places restantes.
4. L'utilisateur déroule toutes les activités accessibles.
5. Le Dashboard affiche désormais toutes les activités.

---

## 8. Consulter liste inscrits

| Élément | Détail |
|---|---|
| **Nom** | Consulter liste inscrits |
| **Acteurs** | Animateurs |
| **Objectif** | Permettre de visualiser la liste des enfants inscrits |
| **Règle d'initiation (RI)** | L'animateur se connecte et arrive sur son dashboard |
| **Règle de terminaison (RT)** | L'animateur revient au dashboard normal |

### Scénario nominal

1. L'animateur se connecte à son compte.
2. Le site affiche son Dashboard avec les activités accessibles (*Observer activités*).
3. L'animateur clique sur l'activité désirée.
4. Le site affiche les informations relatives à ses activités avec les profils enfants associés.

---

## 9. Informer Activités

| Élément | Détail |
|---|---|
| **Nom** | Informer Activités |
| **Acteurs** | Animateurs |
| **Objectif** | Permettre de signaler les incidents et la présence aux activités |
| **Règle d'initiation (RI)** | L'animateur se connecte et arrive sur son dashboard |
| **Règle de terminaison (RT)** | L'animateur revient au dashboard normal |

### Scénario nominal

1. L'animateur se connecte à son compte.
2. Le site affiche son Dashboard avec les activités accessibles (*Observer activités*).
3. L'animateur clique sur l'activité désirée.
4. L'animateur clique sur le bouton de signalement pour rapporter un incident ou clique sur l'icône de présence pour signaler l'état de participation des enfants aux activités.
5. Le système enregistre les informations et met à jour la base de données.