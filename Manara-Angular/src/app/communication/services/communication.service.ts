import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { BehaviorSubject, catchError, Observable, tap, throwError } from 'rxjs';
import { MessageConversation } from '../models/message-conversation.models';
import { ConversationParticipant } from '../models/conversation-participant.models';

@Injectable({
  providedIn: 'root',
})
export class CommunicationService {

  private readonly comApi = '/api/communication';
  private readonly messagesSubject = new BehaviorSubject<MessageConversation[]>([]);

  constructor(private http: HttpClient) {}
  // doit avoir le meme nom que ceux dans springboot
  envoyerMessage(payload : {
    senderId : number,
    receiverId : number,
    contenu : string
  }) {
    return this.http.post(`${this.comApi}/envoyer`, payload, { withCredentials: true })
    .pipe(
      tap(() => this.refreshMessages()),
      catchError((err) => throwError(() => this.extractErrorMessage(err)))
    );
  }

  getAllMessage(): Observable<MessageConversation[]> {
    return this.http.get<MessageConversation[]>(`${this.comApi}/messages`);
  }

  getMessagesStream(): Observable<MessageConversation[]> {
    return this.messagesSubject.asObservable();
  }

  loadMessages(): Observable<MessageConversation[]> {
    return this.getAllMessage().pipe(
      tap((messages) => this.messagesSubject.next(messages))
    );
  }

  refreshMessages(): void {
    this.loadMessages().subscribe({ error: () => {} });
  }



  private extractErrorMessage(error: unknown): string {
    if (typeof error === 'object' && error !== null) {
      const err = error as { error?: { message?: string; errors?: string[] } };

      if (err.error?.errors && err.error.errors.length > 0) {
        return err.error.errors.join(' ');
      }

      if (err.error?.message) {
        return err.error.message;
      }
    }

    return 'Une erreur inattendue est survenue.';
  }
}
