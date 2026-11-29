import dayjs from 'dayjs';

import { ICitaMedica } from 'app/shared/model/cita-medica.model';
import { IHistorialClinico } from 'app/shared/model/historial-clinico.model';

export interface IConsulta {
  id?: number;
  sintomas?: string;
  diagnostico?: string;
  notas?: string;
  fechaConsulta?: dayjs.Dayjs;
  citaMedica?: ICitaMedica;
  historialClinico?: IHistorialClinico;
}

export const defaultValue: Readonly<IConsulta> = {};
