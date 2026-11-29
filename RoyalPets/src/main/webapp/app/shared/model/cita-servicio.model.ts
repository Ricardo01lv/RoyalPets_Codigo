import dayjs from 'dayjs';

import { IEmpleado } from 'app/shared/model/empleado.model';
import { EstadoAgenda } from 'app/shared/model/enumerations/estado-agenda.model';
import { IMascota } from 'app/shared/model/mascota.model';

export interface ICitaServicio {
  id?: number;
  fechaCita?: dayjs.Dayjs;
  horaCita?: string;
  estado?: keyof typeof EstadoAgenda;
  mascota?: IMascota;
  empleado?: IEmpleado;
}

export const defaultValue: Readonly<ICitaServicio> = {};
