import { IConsulta } from 'app/shared/model/consulta.model';

export interface ITratamiento {
  id?: number;
  medicina?: string;
  indicaciones?: string;
  duracion?: string;
  observaciones?: string | null;
  consulta?: IConsulta;
}

export const defaultValue: Readonly<ITratamiento> = {};
