import dayjs from 'dayjs';

import { Estado } from 'app/shared/model/enumerations/estado.model';
import { IPerfil } from 'app/shared/model/perfil.model';

export interface ICliente {
  id?: number;
  fechaRegistro?: dayjs.Dayjs;
  estado?: keyof typeof Estado;
  perfil?: IPerfil;
}

export const defaultValue: Readonly<ICliente> = {};
