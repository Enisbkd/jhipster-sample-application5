import { HttpResponse, provideHttpClient } from '@angular/common/http';
import { provideHttpClientTesting } from '@angular/common/http/testing';
import { ComponentFixture, TestBed } from '@angular/core/testing';
import { ActivatedRoute } from '@angular/router';

import { TranslateModule } from '@ngx-translate/core';
import { Subject, from, of } from 'rxjs';

import { IMovementsView } from '../movements-view.model';
import { MovementsViewService } from '../service/movements-view.service';

import { MovementsViewFormService } from './movements-view-form.service';
import { MovementsViewUpdate } from './movements-view-update';

describe('MovementsView Management Update Component', () => {
  let comp: MovementsViewUpdate;
  let fixture: ComponentFixture<MovementsViewUpdate>;
  let activatedRoute: ActivatedRoute;
  let movementsViewFormService: MovementsViewFormService;
  let movementsViewService: MovementsViewService;

  beforeEach(() => {
    TestBed.configureTestingModule({
      imports: [TranslateModule.forRoot()],
      providers: [
        provideHttpClient(),
        provideHttpClientTesting(),
        {
          provide: ActivatedRoute,
          useValue: {
            params: from([{}]),
          },
        },
      ],
    });

    fixture = TestBed.createComponent(MovementsViewUpdate);
    activatedRoute = TestBed.inject(ActivatedRoute);
    movementsViewFormService = TestBed.inject(MovementsViewFormService);
    movementsViewService = TestBed.inject(MovementsViewService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('should update editForm', () => {
      const movementsView: IMovementsView = { id: 29748 };

      activatedRoute.data = of({ movementsView });
      comp.ngOnInit();

      expect(comp.movementsView).toEqual(movementsView);
    });
  });

  describe('save', () => {
    it('should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IMovementsView>>();
      const movementsView = { id: 25270 };
      jest.spyOn(movementsViewFormService, 'getMovementsView').mockReturnValue(movementsView);
      jest.spyOn(movementsViewService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ movementsView });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: movementsView }));
      saveSubject.complete();

      // THEN
      expect(movementsViewFormService.getMovementsView).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(movementsViewService.update).toHaveBeenCalledWith(expect.objectContaining(movementsView));
      expect(comp.isSaving).toEqual(false);
    });

    it('should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IMovementsView>>();
      const movementsView = { id: 25270 };
      jest.spyOn(movementsViewFormService, 'getMovementsView').mockReturnValue({ id: null });
      jest.spyOn(movementsViewService, 'create').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ movementsView: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: movementsView }));
      saveSubject.complete();

      // THEN
      expect(movementsViewFormService.getMovementsView).toHaveBeenCalled();
      expect(movementsViewService.create).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IMovementsView>>();
      const movementsView = { id: 25270 };
      jest.spyOn(movementsViewService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ movementsView });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(movementsViewService.update).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).not.toHaveBeenCalled();
    });
  });
});
