import { HttpClient, HttpResponse } from '@angular/common/http';
import { Injectable, inject } from '@angular/core';

import dayjs from 'dayjs/esm';
import { Observable, map } from 'rxjs';

import { ApplicationConfigService } from 'app/core/config/application-config.service';
import { createRequestOption } from 'app/core/request/request-util';
import { isPresent } from 'app/core/util/operators';
import { IMovementsView, NewMovementsView } from '../movements-view.model';

export type PartialUpdateMovementsView = Partial<IMovementsView> & Pick<IMovementsView, 'id'>;

type RestOf<T extends IMovementsView | NewMovementsView> = Omit<T, 'datetime'> & {
  datetime?: string | null;
};

export type RestMovementsView = RestOf<IMovementsView>;

export type NewRestMovementsView = RestOf<NewMovementsView>;

export type PartialUpdateRestMovementsView = RestOf<PartialUpdateMovementsView>;

export type EntityResponseType = HttpResponse<IMovementsView>;
export type EntityArrayResponseType = HttpResponse<IMovementsView[]>;

@Injectable({ providedIn: 'root' })
export class MovementsViewService {
  protected readonly http = inject(HttpClient);
  protected readonly applicationConfigService = inject(ApplicationConfigService);

  protected resourceUrl = this.applicationConfigService.getEndpointFor('api/movements-views');

  create(movementsView: NewMovementsView): Observable<EntityResponseType> {
    const copy = this.convertDateFromClient(movementsView);
    return this.http
      .post<RestMovementsView>(this.resourceUrl, copy, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  update(movementsView: IMovementsView): Observable<EntityResponseType> {
    const copy = this.convertDateFromClient(movementsView);
    return this.http
      .put<RestMovementsView>(`${this.resourceUrl}/${encodeURIComponent(this.getMovementsViewIdentifier(movementsView))}`, copy, {
        observe: 'response',
      })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  partialUpdate(movementsView: PartialUpdateMovementsView): Observable<EntityResponseType> {
    const copy = this.convertDateFromClient(movementsView);
    return this.http
      .patch<RestMovementsView>(`${this.resourceUrl}/${encodeURIComponent(this.getMovementsViewIdentifier(movementsView))}`, copy, {
        observe: 'response',
      })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  find(id: number): Observable<EntityResponseType> {
    return this.http
      .get<RestMovementsView>(`${this.resourceUrl}/${encodeURIComponent(id)}`, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  query(req?: any): Observable<EntityArrayResponseType> {
    const options = createRequestOption(req);
    return this.http
      .get<RestMovementsView[]>(this.resourceUrl, { params: options, observe: 'response' })
      .pipe(map(res => this.convertResponseArrayFromServer(res)));
  }

  delete(id: number): Observable<HttpResponse<{}>> {
    return this.http.delete(`${this.resourceUrl}/${encodeURIComponent(id)}`, { observe: 'response' });
  }

  getMovementsViewIdentifier(movementsView: Pick<IMovementsView, 'id'>): number {
    return movementsView.id;
  }

  compareMovementsView(o1: Pick<IMovementsView, 'id'> | null, o2: Pick<IMovementsView, 'id'> | null): boolean {
    return o1 && o2 ? this.getMovementsViewIdentifier(o1) === this.getMovementsViewIdentifier(o2) : o1 === o2;
  }

  addMovementsViewToCollectionIfMissing<Type extends Pick<IMovementsView, 'id'>>(
    movementsViewCollection: Type[],
    ...movementsViewsToCheck: (Type | null | undefined)[]
  ): Type[] {
    const movementsViews: Type[] = movementsViewsToCheck.filter(isPresent);
    if (movementsViews.length > 0) {
      const movementsViewCollectionIdentifiers = movementsViewCollection.map(movementsViewItem =>
        this.getMovementsViewIdentifier(movementsViewItem),
      );
      const movementsViewsToAdd = movementsViews.filter(movementsViewItem => {
        const movementsViewIdentifier = this.getMovementsViewIdentifier(movementsViewItem);
        if (movementsViewCollectionIdentifiers.includes(movementsViewIdentifier)) {
          return false;
        }
        movementsViewCollectionIdentifiers.push(movementsViewIdentifier);
        return true;
      });
      return [...movementsViewsToAdd, ...movementsViewCollection];
    }
    return movementsViewCollection;
  }

  protected convertDateFromClient<T extends IMovementsView | NewMovementsView | PartialUpdateMovementsView>(movementsView: T): RestOf<T> {
    return {
      ...movementsView,
      datetime: movementsView.datetime?.toJSON() ?? null,
    };
  }

  protected convertDateFromServer(restMovementsView: RestMovementsView): IMovementsView {
    return {
      ...restMovementsView,
      datetime: restMovementsView.datetime ? dayjs(restMovementsView.datetime) : undefined,
    };
  }

  protected convertResponseFromServer(res: HttpResponse<RestMovementsView>): HttpResponse<IMovementsView> {
    return res.clone({
      body: res.body ? this.convertDateFromServer(res.body) : null,
    });
  }

  protected convertResponseArrayFromServer(res: HttpResponse<RestMovementsView[]>): HttpResponse<IMovementsView[]> {
    return res.clone({
      body: res.body ? res.body.map(item => this.convertDateFromServer(item)) : null,
    });
  }
}
