import { Component, OnInit, inject, signal } from '@angular/core';
import { DecimalPipe } from '@angular/common';
import { MouvementService } from '../../services/mouvement.service';
import { Dashboard } from '../../models/models';

@Component({
  selector: 'app-dashboard',
  imports: [DecimalPipe],
  templateUrl: './dashboard.component.html',
})
export class DashboardComponent implements OnInit {
  private service = inject(MouvementService);

  data = signal<Dashboard | null>(null);
  erreur = signal('');

  ngOnInit(): void {
    this.service.dashboard().subscribe({
      next: d => this.data.set(d),
      error: () => this.erreur.set("Impossible de joindre l'API (serveur démarré ?)"),
    });
  }
}
