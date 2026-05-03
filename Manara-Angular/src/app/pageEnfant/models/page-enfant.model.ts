import { Utilisateur } from "../../authentification/models/utilisateur.model";

export class ProfilEnfant {
    constructor(
        public id?:number,
        public nom?:string,
        public prenom?:string,
        public dateNaissance?:Date | string,
        public allergies?:string,
        public notesMedicales?:string,
        //public parents: Utilisateur[] = []
        //public List<Parent>?:parent
    ){}
}