import { Utilisateur } from "../../authentification/models/utilisateur.model";

export class ConversationParticipant {

    constructor(
        public id?: number,
        public conversation_id?:number,
        public utilisateur?:Utilisateur,
        public role?:string,
        public dernier_message_lu_id?:number,
        public date_adhesion?:Date
    ) {}
}
