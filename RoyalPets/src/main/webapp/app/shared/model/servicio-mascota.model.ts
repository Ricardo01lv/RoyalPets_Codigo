import dayjs from 'dayjs';

import { ICitaServicio } from 'app/shared/model/cita-servicio.model';
import { EstadoAgenda } from 'app/shared/model/enumerations/estado-agenda.model';
import { IServicio } from 'app/shared/model/servicio.model';

export interface IServicioMascota {
  id?: number;
  fechaServicio?: dayjs.Dayjs;
  estado?: keyof typeof EstadoAgenda;
  servicio?: IServicio;
  citaServicio?: ICitaServicio;
}

export const defaultValue: Readonly<IServicioMascota> = {};
