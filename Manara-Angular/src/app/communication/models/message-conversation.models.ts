import { ConversationParticipant } from "./conversation-participant.models";
import { Conversation } from "./conversation.models";

export class MessageConversation {

    constructor(
        public contenu?: string,
        public conversationParticipant?: ConversationParticipant,
        public cree_le?: Date,
        public conversation?: Conversation
    ) {}
}
