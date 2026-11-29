import dayjs from 'dayjs';

import { ICliente } from 'app/shared/model/cliente.model';
import { Genero } from 'app/shared/model/enumerations/genero.model';

export interface IMascota {
  id?: number;
  nombre?: string;
  especie?: string;
  raza?: string | null;
  peso?: number;
  urlFoto?: string | null;
  fechaNacimiento?: dayjs.Dayjs | null;
  genero?: keyof typeof Genero;
  cliente?: ICliente;
}

export const defaultValue: Readonly<IMascota> = {};
