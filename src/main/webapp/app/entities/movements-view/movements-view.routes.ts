import { Routes } from '@angular/router';

import { ASC } from 'app/config/navigation.constants';
import { UserRouteAccessService } from 'app/core/auth/user-route-access.service';

import MovementsViewResolve from './route/movements-view-routing-resolve.service';

const movementsViewRoute: Routes = [
  {
    path: '',
    loadComponent: () => import('./list/movements-view').then(m => m.MovementsView),
    data: {
      defaultSort: `id,${ASC}`,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/view',
    loadComponent: () => import('./detail/movements-view-detail').then(m => m.MovementsViewDetail),
    resolve: {
      movementsView: MovementsViewResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: 'new',
    loadComponent: () => import('./update/movements-view-update').then(m => m.MovementsViewUpdate),
    resolve: {
      movementsView: MovementsViewResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/edit',
    loadComponent: () => import('./update/movements-view-update').then(m => m.MovementsViewUpdate),
    resolve: {
      movementsView: MovementsViewResolve,
    },
    canActivate: [UserRouteAccessService],
  },
];

export default movementsViewRoute;
