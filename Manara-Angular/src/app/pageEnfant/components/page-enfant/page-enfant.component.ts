import { ChangeDetectorRef, Component } from '@angular/core';
import { ProfilEnfant } from '../../models/page-enfant.model';
import { PageEnfantService } from '../../services/page-enfant.service';

@Component({
  selector: 'app-page-enfant',
  standalone: false,
  templateUrl: './page-enfant.component.html',
  styleUrl: './page-enfant.component.css',
})
export class PageEnfantComponent {
  enfants: ProfilEnfant[] = [];

  constructor(
    private readonly service: PageEnfantService,
    private readonly cdr: ChangeDetectorRef) {}

  ngOnInit(): void {
    const parentId = localStorage.getItem('currentParentId'); 
    console.log("Searching for Parent ID:", parentId)
    if (parentId) {
      this.service.getEnfantsStream().subscribe((data) => {
        console.log('Data received for current parent:', data);
        this.enfants = data;
        this.cdr.detectChanges();
      });

      this.service.loadEnfantsParParent(+parentId).subscribe({
        error: (err) => {
          console.error('Erreur lors du chargement des enfants', err);
        }
      });
    } else {
      console.error("Aucun parent connecté");
      // Optionnel: rediriger vers la page de login si pas d'ID
    }
  }

  deleteEnfant(event: Event, id?: number): void {

  event.preventDefault();
  event.stopPropagation();

    if (id === undefined || id === null) {
      console.error('Identifiant enfant manquant.');
      return;
    }

    if (confirm('Voulez-vous vraiment supprimer ce profil ?')) {
      this.service.supprimerEnfant(id).subscribe({
        next: () => {
          
          this.enfants = this.enfants.filter(enfant => enfant.id !== id);
        },
        error: (err) => {
          console.error('Erreur lors de la suppression', err);
          alert('Erreur technique lors de la suppression.');
        }
      });
    }
  }

  getEnfantImageUrl(enfant: { nom?: string } | null | undefined): string {
    const rawName = (enfant?.nom ?? 'enfant').toString().trim();
    const safeName = encodeURIComponent(rawName.toLowerCase().replace(/\s+/g, '-'));
    return `/images/${safeName}.jpg`;
  }

  onImageError(event: Event): void {
    const img = event.target as HTMLImageElement | null;
    if (img) {
      img.src = '/images/child-placeholder.svg';
    }
  }
}
