import dayjs from 'dayjs';

import { EstadoAgenda } from 'app/shared/model/enumerations/estado-agenda.model';
import { IMascota } from 'app/shared/model/mascota.model';
import { IVeterinario } from 'app/shared/model/veterinario.model';

export interface ICitaMedica {
  id?: number;
  fechaCita?: dayjs.Dayjs;
  motivoCita?: string;
  horaInicio?: string;
  horaFin?: string;
  estado?: keyof typeof EstadoAgenda;
  mascota?: IMascota;
  veterinario?: IVeterinario;
}

export const defaultValue: Readonly<ICitaMedica> = {};
