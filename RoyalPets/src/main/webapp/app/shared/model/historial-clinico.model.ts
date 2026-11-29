import dayjs from 'dayjs';

import { IMascota } from 'app/shared/model/mascota.model';

export interface IHistorialClinico {
  id?: number;
  fechaCreacion?: dayjs.Dayjs;
  observaciones?: string | null;
  mascota?: IMascota;
}

export const defaultValue: Readonly<IHistorialClinico> = {};
