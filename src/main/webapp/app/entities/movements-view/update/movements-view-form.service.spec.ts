import { TestBed } from '@angular/core/testing';

import { sampleWithNewData, sampleWithRequiredData } from '../movements-view.test-samples';

import { MovementsViewFormService } from './movements-view-form.service';

describe('MovementsView Form Service', () => {
  let service: MovementsViewFormService;

  beforeEach(() => {
    service = TestBed.inject(MovementsViewFormService);
  });

  describe('Service methods', () => {
    describe('createMovementsViewFormGroup', () => {
      it('should create a new form with FormControl', () => {
        const formGroup = service.createMovementsViewFormGroup();

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            datetime: expect.any(Object),
            conveyorCode: expect.any(Object),
            conveyorDescription: expect.any(Object),
            operation: expect.any(Object),
            employeeCode: expect.any(Object),
            firstName: expect.any(Object),
            lastName: expect.any(Object),
            chipcode1: expect.any(Object),
            chipcode2: expect.any(Object),
            modelCode: expect.any(Object),
            modelDescription: expect.any(Object),
            sizeCode: expect.any(Object),
            sizeDescription: expect.any(Object),
            indicator: expect.any(Object),
          }),
        );
      });

      it('passing IMovementsView should create a new form with FormGroup', () => {
        const formGroup = service.createMovementsViewFormGroup(sampleWithRequiredData);

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            datetime: expect.any(Object),
            conveyorCode: expect.any(Object),
            conveyorDescription: expect.any(Object),
            operation: expect.any(Object),
            employeeCode: expect.any(Object),
            firstName: expect.any(Object),
            lastName: expect.any(Object),
            chipcode1: expect.any(Object),
            chipcode2: expect.any(Object),
            modelCode: expect.any(Object),
            modelDescription: expect.any(Object),
            sizeCode: expect.any(Object),
            sizeDescription: expect.any(Object),
            indicator: expect.any(Object),
          }),
        );
      });
    });

    describe('getMovementsView', () => {
      it('should return NewMovementsView for default MovementsView initial value', () => {
        const formGroup = service.createMovementsViewFormGroup(sampleWithNewData);

        const movementsView = service.getMovementsView(formGroup);

        expect(movementsView).toMatchObject(sampleWithNewData);
      });

      it('should return NewMovementsView for empty MovementsView initial value', () => {
        const formGroup = service.createMovementsViewFormGroup();

        const movementsView = service.getMovementsView(formGroup);

        expect(movementsView).toMatchObject({});
      });

      it('should return IMovementsView', () => {
        const formGroup = service.createMovementsViewFormGroup(sampleWithRequiredData);

        const movementsView = service.getMovementsView(formGroup);

        expect(movementsView).toMatchObject(sampleWithRequiredData);
      });
    });

    describe('resetForm', () => {
      it('passing IMovementsView should not enable id FormControl', () => {
        const formGroup = service.createMovementsViewFormGroup();
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, sampleWithRequiredData);

        expect(formGroup.controls.id.disabled).toBe(true);
      });

      it('passing NewMovementsView should disable id FormControl', () => {
        const formGroup = service.createMovementsViewFormGroup(sampleWithRequiredData);
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, { id: null });

        expect(formGroup.controls.id.disabled).toBe(true);
      });
    });
  });
});
