import { provideHttpClient } from '@angular/common/http';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { TestBed } from '@angular/core/testing';

import { IMovementsView } from '../movements-view.model';
import { sampleWithFullData, sampleWithNewData, sampleWithPartialData, sampleWithRequiredData } from '../movements-view.test-samples';

import { MovementsViewService, RestMovementsView } from './movements-view.service';

const requireRestSample: RestMovementsView = {
  ...sampleWithRequiredData,
  datetime: sampleWithRequiredData.datetime?.toJSON(),
};

describe('MovementsView Service', () => {
  let service: MovementsViewService;
  let httpMock: HttpTestingController;
  let expectedResult: IMovementsView | IMovementsView[] | boolean | null;

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [provideHttpClient(), provideHttpClientTesting()],
    });
    expectedResult = null;
    service = TestBed.inject(MovementsViewService);
    httpMock = TestBed.inject(HttpTestingController);
  });

  describe('Service methods', () => {
    it('should find an element', () => {
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.find(123).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'GET' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should create a MovementsView', () => {
      const movementsView = { ...sampleWithNewData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.create(movementsView).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'POST' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should update a MovementsView', () => {
      const movementsView = { ...sampleWithRequiredData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.update(movementsView).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PUT' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should partial update a MovementsView', () => {
      const patchObject = { ...sampleWithPartialData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.partialUpdate(patchObject).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PATCH' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should return a list of MovementsView', () => {
      const returnedFromService = { ...requireRestSample };

      const expected = { ...sampleWithRequiredData };

      service.query().subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'GET' });
      req.flush([returnedFromService]);
      httpMock.verify();
      expect(expectedResult).toMatchObject([expected]);
    });

    it('should delete a MovementsView', () => {
      const expected = true;

      service.delete(123).subscribe(resp => (expectedResult = resp.ok));

      const req = httpMock.expectOne({ method: 'DELETE' });
      req.flush({ status: 200 });
      expect(expectedResult).toBe(expected);
    });

    describe('addMovementsViewToCollectionIfMissing', () => {
      it('should add a MovementsView to an empty array', () => {
        const movementsView: IMovementsView = sampleWithRequiredData;
        expectedResult = service.addMovementsViewToCollectionIfMissing([], movementsView);
        expect(expectedResult).toEqual([movementsView]);
      });

      it('should not add a MovementsView to an array that contains it', () => {
        const movementsView: IMovementsView = sampleWithRequiredData;
        const movementsViewCollection: IMovementsView[] = [
          {
            ...movementsView,
          },
          sampleWithPartialData,
        ];
        expectedResult = service.addMovementsViewToCollectionIfMissing(movementsViewCollection, movementsView);
        expect(expectedResult).toHaveLength(2);
      });

      it("should add a MovementsView to an array that doesn't contain it", () => {
        const movementsView: IMovementsView = sampleWithRequiredData;
        const movementsViewCollection: IMovementsView[] = [sampleWithPartialData];
        expectedResult = service.addMovementsViewToCollectionIfMissing(movementsViewCollection, movementsView);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(movementsView);
      });

      it('should add only unique MovementsView to an array', () => {
        const movementsViewArray: IMovementsView[] = [sampleWithRequiredData, sampleWithPartialData, sampleWithFullData];
        const movementsViewCollection: IMovementsView[] = [sampleWithRequiredData];
        expectedResult = service.addMovementsViewToCollectionIfMissing(movementsViewCollection, ...movementsViewArray);
        expect(expectedResult).toHaveLength(3);
      });

      it('should accept varargs', () => {
        const movementsView: IMovementsView = sampleWithRequiredData;
        const movementsView2: IMovementsView = sampleWithPartialData;
        expectedResult = service.addMovementsViewToCollectionIfMissing([], movementsView, movementsView2);
        expect(expectedResult).toEqual([movementsView, movementsView2]);
      });

      it('should accept null and undefined values', () => {
        const movementsView: IMovementsView = sampleWithRequiredData;
        expectedResult = service.addMovementsViewToCollectionIfMissing([], null, movementsView, undefined);
        expect(expectedResult).toEqual([movementsView]);
      });

      it('should return initial array if no MovementsView is added', () => {
        const movementsViewCollection: IMovementsView[] = [sampleWithRequiredData];
        expectedResult = service.addMovementsViewToCollectionIfMissing(movementsViewCollection, undefined, null);
        expect(expectedResult).toEqual(movementsViewCollection);
      });
    });

    describe('compareMovementsView', () => {
      it('should return true if both entities are null', () => {
        const entity1 = null;
        const entity2 = null;

        const compareResult = service.compareMovementsView(entity1, entity2);

        expect(compareResult).toEqual(true);
      });

      it('should return false if one entity is null', () => {
        const entity1 = { id: 25270 };
        const entity2 = null;

        const compareResult1 = service.compareMovementsView(entity1, entity2);
        const compareResult2 = service.compareMovementsView(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey differs', () => {
        const entity1 = { id: 25270 };
        const entity2 = { id: 29748 };

        const compareResult1 = service.compareMovementsView(entity1, entity2);
        const compareResult2 = service.compareMovementsView(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey matches', () => {
        const entity1 = { id: 25270 };
        const entity2 = { id: 25270 };

        const compareResult1 = service.compareMovementsView(entity1, entity2);
        const compareResult2 = service.compareMovementsView(entity2, entity1);

        expect(compareResult1).toEqual(true);
        expect(compareResult2).toEqual(true);
      });
    });
  });

  afterEach(() => {
    httpMock.verify();
  });
});
