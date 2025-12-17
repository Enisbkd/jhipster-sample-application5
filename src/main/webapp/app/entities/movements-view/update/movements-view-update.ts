import { HttpResponse } from '@angular/common/http';
import { Component, OnInit, inject } from '@angular/core';
import { ReactiveFormsModule } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';

import { Observable } from 'rxjs';
import { finalize } from 'rxjs/operators';

import SharedModule from 'app/shared/shared.module';
import { IMovementsView } from '../movements-view.model';
import { MovementsViewService } from '../service/movements-view.service';

import { MovementsViewFormGroup, MovementsViewFormService } from './movements-view-form.service';

@Component({
  selector: 'jhi-movements-view-update',
  templateUrl: './movements-view-update.html',
  imports: [SharedModule, ReactiveFormsModule],
})
export class MovementsViewUpdate implements OnInit {
  isSaving = false;
  movementsView: IMovementsView | null = null;

  protected movementsViewService = inject(MovementsViewService);
  protected movementsViewFormService = inject(MovementsViewFormService);
  protected activatedRoute = inject(ActivatedRoute);

  // eslint-disable-next-line @typescript-eslint/member-ordering
  editForm: MovementsViewFormGroup = this.movementsViewFormService.createMovementsViewFormGroup();

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ movementsView }) => {
      this.movementsView = movementsView;
      if (movementsView) {
        this.updateForm(movementsView);
      }
    });
  }

  previousState(): void {
    globalThis.history.back();
  }

  save(): void {
    this.isSaving = true;
    const movementsView = this.movementsViewFormService.getMovementsView(this.editForm);
    if (movementsView.id === null) {
      this.subscribeToSaveResponse(this.movementsViewService.create(movementsView));
    } else {
      this.subscribeToSaveResponse(this.movementsViewService.update(movementsView));
    }
  }

  protected subscribeToSaveResponse(result: Observable<HttpResponse<IMovementsView>>): void {
    result.pipe(finalize(() => this.onSaveFinalize())).subscribe({
      next: () => this.onSaveSuccess(),
      error: () => this.onSaveError(),
    });
  }

  protected onSaveSuccess(): void {
    this.previousState();
  }

  protected onSaveError(): void {
    // Api for inheritance.
  }

  protected onSaveFinalize(): void {
    this.isSaving = false;
  }

  protected updateForm(movementsView: IMovementsView): void {
    this.movementsView = movementsView;
    this.movementsViewFormService.resetForm(this.editForm, movementsView);
  }
}
