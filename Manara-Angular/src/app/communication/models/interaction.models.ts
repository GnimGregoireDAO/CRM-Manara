import { Utilisateur } from "../../authentification/models/utilisateur.model";

export class Interaction {
    
    constructor(
        public id?: number,
        public auteur_id?: Utilisateur
    ) {}
}
