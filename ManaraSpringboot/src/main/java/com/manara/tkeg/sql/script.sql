-- ============================================
-- Script de nettoyage et insertion de données
-- ============================================

SET FOREIGN_KEY_CHECKS = 0;

-- Supprimer toutes les données
TRUNCATE TABLE presence;
TRUNCATE TABLE paiement;
TRUNCATE TABLE inscription;
TRUNCATE TABLE incident;
TRUNCATE TABLE enfant_parent;
TRUNCATE TABLE enfant;
TRUNCATE TABLE activite;
TRUNCATE TABLE parent;
TRUNCATE TABLE animateur;
TRUNCATE TABLE administrateur;
TRUNCATE TABLE telephone;
TRUNCATE TABLE adresse;
TRUNCATE TABLE utilisateur;

SET FOREIGN_KEY_CHECKS = 1;

-- ============================================
-- Insertion de données de test
-- ============================================

-- Utilisateurs
INSERT INTO utilisateur (id, nom, prenom, courriel, password, actif, verifie_par_courriel)
VALUES
    (1, 'Tremblay', 'Marie', 'marie.tremblay@example.com', '$2a$10$password1', 1, 1),
    (2, 'Gagnon', 'Jean', 'jean.gagnon@example.com', '$2a$10$password2', 1, 1),
    (3, 'Dubois', 'Sophie', 'sophie.dubois@example.com', '$2a$10$password3', 1, 1),
    (4, 'Martin', 'Luc', 'luc.martin@example.com', '$2a$10$password4', 1, 1),
    (5, 'Lefebvre', 'Emma', 'emma.lefebvre@example.com', '$2a$10$password5', 1, 0);

-- Administrateur
INSERT INTO administrateur (id, utilisateur_id, matricule)
VALUES (1, 1, 'ADM-2024-001');

-- Animateurs
INSERT INTO animateur (id, utilisateur_id, specialite)
VALUES
    (1, 2, 'Sports et activités physiques'),
    (2, 3, 'Arts créatifs et musique');

-- Parents
INSERT INTO parent (id, utilisateur_id)
VALUES
    (1, 4),
    (2, 5);

-- Adresses
INSERT INTO adresse (id, utilisateur_id, no_civique, rue, ville, province, code_postal, pays)
VALUES
    (1, 4, '123', 'Rue Principale', 'Montreal', 'Quebec', 'H1A 1A1', 'Canada'),
    (2, 5, '456', 'Avenue du Parc', 'Montreal', 'Quebec', 'H2B 2B2', 'Canada');

-- Téléphones
INSERT INTO telephone (id, utilisateur_id, numero, indicatif_pays, recoit_sms)
VALUES
    (1, 4, '514-555-1234', '+1', 1),
    (2, 5, '514-555-5678', '+1', 1);

-- Enfants
INSERT INTO enfant (id, nom, prenom, date_naissance, allergies, notes_medicales)
VALUES
    (1, 'Martin', 'Lucas', '2018-05-15', 'Arachides', 'Asthme léger'),
    (2, 'Martin', 'Olivia', '2016-09-22', NULL, NULL);

-- Relation enfant-parent
INSERT INTO enfant_parent (enfant_id, parent_id)
VALUES
    (1, 1),
    (1, 2),
    (2, 1),
    (2, 2);

-- Activités
INSERT INTO activite (id, titre, description, lieu, date_debut, date_fin, places_max, places_occupees, frais, administrateur_id, animateur_id)
VALUES
    (1, 'Camp d''été 2024', 'Camp estival pour enfants de 6 à 12 ans', 'Parc Municipal',
     '2024-07-01 09:00:00', '2024-07-05 16:00:00', 20, 2, 150.00, 1, 1),

    (2, 'Atelier de peinture', 'Initiation à la peinture acrylique', 'Centre communautaire',
     '2024-06-15 14:00:00', '2024-06-15 16:00:00', 10, 0, 25.00, 1, 2);

-- Inscriptions
INSERT INTO inscription (id, activite_id, enfant_id, parent