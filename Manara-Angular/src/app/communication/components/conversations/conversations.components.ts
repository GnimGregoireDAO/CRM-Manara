import { ChangeDetectorRef, Component } from '@angular/core';
import { UtilisateurService } from '../../../authentification/services/utilisateur.service';
import { Utilisateur } from '../../../authentification/models/utilisateur.model';
import { Observable } from 'rxjs';
import { AuthService } from '../../../authentification/services/auth.service';
import { CommunicationService } from '../../services/communication.service';
import { MessageConversation } from '../../models/message-conversation.models';
import { ConversationParticipant } from '../../models/conversation-participant.models';

@Component({
  selector: 'app-conversations',
  standalone: false,
  templateUrl: './conversations.components.html',
  styleUrl: './conversations.components.css',
})
export class ConversationsComponents {
  user$: Observable<Utilisateur | null>; // utilisateur actuel connecté
  utilisateurs: Utilisateur[] = []; // liste de chats
  currentUserChat : number | undefined // quand on clique sur un button de chat il va conserver celui qu'il est actuellement
  contenuMessage : string | undefined
  messages: MessageConversation[] = []


  // donnée du participant de la conversation
  participantData: any = {};

  constructor(private utilisateurService: UtilisateurService, private cdr: ChangeDetectorRef,
    private authService : AuthService, private communicationService : CommunicationService
  ) {
    this.user$ = this.authService.currentUser$;
  }

  ngOnInit() {
    this.utilisateurService.getUtilisateursStream().subscribe((data) => {
      this.utilisateurs = data;
      this.cdr.detectChanges();
    });

    this.communicationService.getMessagesStream().subscribe((data) => {
      this.messages = data;
      this.cdr.detectChanges();
    });

    this.utilisateurService.loadUtilisateurs().subscribe({
      error: (err) => console.error('Erreur chargement utilisateurs', err)
    });

    this.communicationService.loadMessages().subscribe({
      error: (err) => console.error('Erreur chargement messages', err)
    });
  }

  afficherChatParent(idParent: number, util: Utilisateur) {
    //console.log(this.user$)
    this.currentUserChat = idParent
    this.participantData.utilisateur = util
  }

  envoyerMessage(senderId : number, receiverId : number, contenu: string) {
    // enovie l'id de celui qui envoie le message, son contenu et celui que le recoit
    const messageData = {
    senderId: senderId,     
    receiverId: this.participantData.utilisateur.id, 
    contenu: contenu       
    };
    
    //console.log(" ouaip" + this.participantData.utilisateur?.prenom)
    this.communicationService.envoyerMessage(messageData).subscribe({
    next: (res) => console.log('Success!', res),
    error: (err) => console.error('Error!', err)
    });
    //console.log("id envoyer par l'admin :" + senderId + " et id envoyer à l'utilisateur : " + receiverId + " message en lui même: " + contenu)
  }
}
