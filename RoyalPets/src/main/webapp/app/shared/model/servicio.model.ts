import { Estado } from 'app/shared/model/enumerations/estado.model';

export interface IServicio {
  id?: number;
  nombre?: string;
  descripcion?: string;
  precio?: number;
  estado?: keyof typeof Estado;
}

export const defaultValue: Readonly<IServicio> = {};
