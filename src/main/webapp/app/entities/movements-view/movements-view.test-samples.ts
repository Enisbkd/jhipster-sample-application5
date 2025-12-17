import dayjs from 'dayjs/esm';

import { IMovementsView, NewMovementsView } from './movements-view.model';

export const sampleWithRequiredData: IMovementsView = {
  id: 5639,
  operation: 26477,
  firstName: 'Margie',
  lastName: 'Berge',
  modelDescription: 'tomatillo grimy ultimately',
  sizeDescription: 'rarely vary',
  indicator: 4398,
};

export const sampleWithPartialData: IMovementsView = {
  id: 19948,
  datetime: dayjs('2025-12-17T14:21'),
  conveyorDescription: 'vary',
  operation: 15743,
  employeeCode: 'yummy old-fashioned',
  firstName: 'Cletus',
  lastName: 'Buckridge-Batz',
  modelDescription: 'sailor kiddingly kissingly',
  sizeDescription: 'unlike',
  indicator: 30170,
};

export const sampleWithFullData: IMovementsView = {
  id: 19670,
  datetime: dayjs('2025-12-17T10:37'),
  conveyorCode: 'since assi',
  conveyorDescription: 'excepting',
  operation: 7570,
  employeeCode: 'quit quadruple airma',
  firstName: 'Jocelyn',
  lastName: 'Walsh',
  chipcode1: 'gadzooks early',
  chipcode2: 'reasoning',
  modelCode: 'cease carelessly inv',
  modelDescription: 'stable inasmuch',
  sizeCode: 'innocently chunter',
  sizeDescription: 'yummy loyally safely',
  indicator: 11171,
};

export const sampleWithNewData: NewMovementsView = {
  operation: 21219,
  firstName: 'Ashtyn',
  lastName: 'Hilll',
  modelDescription: 'gracious',
  sizeDescription: 'fencing below',
  indicator: 31527,
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
