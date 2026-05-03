export interface Activite {
  id?: number;
  titre: string;
  description: string;
  lieu: string;
  dateDebut: string;
  dateFin: string;
  frais: number;
  placesMax: number;
  placesOccupees?: number;
  animateurUtilisateurId?: number | null;
  animateurNom?: string | null;
  animateurPrenom?: string | null;
  administrateurUtilisateurId?: number | null;
}

export interface ActiviteForm {
  titre: string;
  description: string;
  lieu: string;
  dateDebut: string;
  dateFin: string;
  frais: number;
  placesMax: number;
  animateurUtilisateurId: number | null;
}

export interface AnimateurOption {
  utilisateurId: number;
  nom: string;
  prenom: string;
}