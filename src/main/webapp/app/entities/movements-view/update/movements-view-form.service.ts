import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import dayjs from 'dayjs/esm';

import { DATE_TIME_FORMAT } from 'app/config/input.constants';
import { IMovementsView, NewMovementsView } from '../movements-view.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IMovementsView for edit and NewMovementsViewFormGroupInput for create.
 */
type MovementsViewFormGroupInput = IMovementsView | PartialWithRequiredKeyOf<NewMovementsView>;

/**
 * Type that converts some properties for forms.
 */
type FormValueOf<T extends IMovementsView | NewMovementsView> = Omit<T, 'datetime'> & {
  datetime?: string | null;
};

type MovementsViewFormRawValue = FormValueOf<IMovementsView>;

type NewMovementsViewFormRawValue = FormValueOf<NewMovementsView>;

type MovementsViewFormDefaults = Pick<NewMovementsView, 'id' | 'datetime'>;

type MovementsViewFormGroupContent = {
  id: FormControl<MovementsViewFormRawValue['id'] | NewMovementsView['id']>;
  datetime: FormControl<MovementsViewFormRawValue['datetime']>;
  conveyorCode: FormControl<MovementsViewFormRawValue['conveyorCode']>;
  conveyorDescription: FormControl<MovementsViewFormRawValue['conveyorDescription']>;
  operation: FormControl<MovementsViewFormRawValue['operation']>;
  employeeCode: FormControl<MovementsViewFormRawValue['employeeCode']>;
  firstName: FormControl<MovementsViewFormRawValue['firstName']>;
  lastName: FormControl<MovementsViewFormRawValue['lastName']>;
  chipcode1: FormControl<MovementsViewFormRawValue['chipcode1']>;
  chipcode2: FormControl<MovementsViewFormRawValue['chipcode2']>;
  modelCode: FormControl<MovementsViewFormRawValue['modelCode']>;
  modelDescription: FormControl<MovementsViewFormRawValue['modelDescription']>;
  sizeCode: FormControl<MovementsViewFormRawValue['sizeCode']>;
  sizeDescription: FormControl<MovementsViewFormRawValue['sizeDescription']>;
  indicator: FormControl<MovementsViewFormRawValue['indicator']>;
};

export type MovementsViewFormGroup = FormGroup<MovementsViewFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class MovementsViewFormService {
  createMovementsViewFormGroup(movementsView?: MovementsViewFormGroupInput): MovementsViewFormGroup {
    const movementsViewRawValue = this.convertMovementsViewToMovementsViewRawValue({
      ...this.getFormDefaults(),
      ...(movementsView ?? { id: null }),
    });
    return new FormGroup<MovementsViewFormGroupContent>({
      id: new FormControl(
        { value: movementsViewRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      datetime: new FormControl(movementsViewRawValue.datetime),
      conveyorCode: new FormControl(movementsViewRawValue.conveyorCode, {
        validators: [Validators.maxLength(10)],
      }),
      conveyorDescription: new FormControl(movementsViewRawValue.conveyorDescription, {
        validators: [Validators.maxLength(50)],
      }),
      operation: new FormControl(movementsViewRawValue.operation, {
        validators: [Validators.required],
      }),
      employeeCode: new FormControl(movementsViewRawValue.employeeCode, {
        validators: [Validators.maxLength(20)],
      }),
      firstName: new FormControl(movementsViewRawValue.firstName, {
        validators: [Validators.required, Validators.maxLength(50)],
      }),
      lastName: new FormControl(movementsViewRawValue.lastName, {
        validators: [Validators.required, Validators.maxLength(50)],
      }),
      chipcode1: new FormControl(movementsViewRawValue.chipcode1, {
        validators: [Validators.maxLength(50)],
      }),
      chipcode2: new FormControl(movementsViewRawValue.chipcode2, {
        validators: [Validators.maxLength(50)],
      }),
      modelCode: new FormControl(movementsViewRawValue.modelCode, {
        validators: [Validators.maxLength(20)],
      }),
      modelDescription: new FormControl(movementsViewRawValue.modelDescription, {
        validators: [Validators.required, Validators.maxLength(100)],
      }),
      sizeCode: new FormControl(movementsViewRawValue.sizeCode, {
        validators: [Validators.maxLength(20)],
      }),
      sizeDescription: new FormControl(movementsViewRawValue.sizeDescription, {
        validators: [Validators.required, Validators.maxLength(50)],
      }),
      indicator: new FormControl(movementsViewRawValue.indicator, {
        validators: [Validators.required],
      }),
    });
  }

  getMovementsView(form: MovementsViewFormGroup): IMovementsView | NewMovementsView {
    return this.convertMovementsViewRawValueToMovementsView(form.getRawValue() as MovementsViewFormRawValue | NewMovementsViewFormRawValue);
  }

  resetForm(form: MovementsViewFormGroup, movementsView: MovementsViewFormGroupInput): void {
    const movementsViewRawValue = this.convertMovementsViewToMovementsViewRawValue({ ...this.getFormDefaults(), ...movementsView });
    form.reset({
      ...movementsViewRawValue,
      id: { value: movementsViewRawValue.id, disabled: true },
    });
  }

  private getFormDefaults(): MovementsViewFormDefaults {
    const currentTime = dayjs();

    return {
      id: null,
      datetime: currentTime,
    };
  }

  private convertMovementsViewRawValueToMovementsView(
    rawMovementsView: MovementsViewFormRawValue | NewMovementsViewFormRawValue,
  ): IMovementsView | NewMovementsView {
    return {
      ...rawMovementsView,
      datetime: dayjs(rawMovementsView.datetime, DATE_TIME_FORMAT),
    };
  }

  private convertMovementsViewToMovementsViewRawValue(
    movementsView: IMovementsView | (Partial<NewMovementsView> & MovementsViewFormDefaults),
  ): MovementsViewFormRawValue | PartialWithRequiredKeyOf<NewMovementsViewFormRawValue> {
    return {
      ...movementsView,
      datetime: movementsView.datetime ? movementsView.datetime.format(DATE_TIME_FORMAT) : undefined,
    };
  }
}
