import { Estado } from 'app/shared/model/enumerations/estado.model';
import { IPerfil } from 'app/shared/model/perfil.model';

export interface IEmpleado {
  id?: number;
  codigoEmpleado?: string;
  cargo?: string;
  estado?: keyof typeof Estado;
  perfil?: IPerfil;
}

export const defaultValue: Readonly<IEmpleado> = {};
