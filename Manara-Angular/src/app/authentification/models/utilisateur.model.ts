import { format, addHours } from 'date-fns';

export class Utilisateur {

    constructor(
    public id?:number,
    public courriel?:string,
    public prenom?:string,
    public nom?:string,
    public mot_de_passe?:string,
    public photo?:string,
    public compte_actif:boolean=false,
    public compte_verifie:boolean=false,
    public date_de_creation:Date = new Date(),
    public date_de_modification:Date = new Date(),
    public role?:string
    ) {
        
    }
}
