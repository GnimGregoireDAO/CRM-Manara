import { Interaction } from "./interaction.models";

export class Conversation {

    constructor(
        public id?: number,
        public interaction?: Interaction,
        public type_conv?: string,
    ){}
}
