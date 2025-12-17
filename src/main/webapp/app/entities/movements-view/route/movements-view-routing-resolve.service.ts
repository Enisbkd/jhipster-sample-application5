import { HttpResponse } from '@angular/common/http';
import { inject } from '@angular/core';
import { ActivatedRouteSnapshot, Router } from '@angular/router';

import { EMPTY, Observable, of } from 'rxjs';
import { mergeMap } from 'rxjs/operators';

import { IMovementsView } from '../movements-view.model';
import { MovementsViewService } from '../service/movements-view.service';

const movementsViewResolve = (route: ActivatedRouteSnapshot): Observable<null | IMovementsView> => {
  const id = route.params.id;
  if (id) {
    return inject(MovementsViewService)
      .find(id)
      .pipe(
        mergeMap((movementsView: HttpResponse<IMovementsView>) => {
          if (movementsView.body) {
            return of(movementsView.body);
          }
          inject(Router).navigate(['404']);
          return EMPTY;
        }),
      );
  }
  return of(null);
};

export default movementsViewResolve;
