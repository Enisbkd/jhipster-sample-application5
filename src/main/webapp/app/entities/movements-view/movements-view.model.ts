import dayjs from 'dayjs/esm';

export interface IMovementsView {
  id: number;
  datetime?: dayjs.Dayjs | null;
  conveyorCode?: string | null;
  conveyorDescription?: string | null;
  operation?: number | null;
  employeeCode?: string | null;
  firstName?: string | null;
  lastName?: string | null;
  chipcode1?: string | null;
  chipcode2?: string | null;
  modelCode?: string | null;
  modelDescription?: string | null;
  sizeCode?: string | null;
  sizeDescription?: string | null;
  indicator?: number | null;
}

export type NewMovementsView = Omit<IMovementsView, 'id'> & { id: null };
