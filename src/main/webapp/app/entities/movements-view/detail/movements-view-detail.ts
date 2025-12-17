import { Component, input } from '@angular/core';
import { RouterLink } from '@angular/router';

import { FormatMediumDatetimePipe } from 'app/shared/date';
import SharedModule from 'app/shared/shared.module';
import { IMovementsView } from '../movements-view.model';

@Component({
  selector: 'jhi-movements-view-detail',
  templateUrl: './movements-view-detail.html',
  imports: [SharedModule, RouterLink, FormatMediumDatetimePipe],
})
export class MovementsViewDetail {
  movementsView = input<IMovementsView | null>(null);

  previousState(): void {
    globalThis.history.back();
  }
}
