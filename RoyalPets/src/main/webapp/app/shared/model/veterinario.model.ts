import { Estado } from 'app/shared/model/enumerations/estado.model';
import { IPerfil } from 'app/shared/model/perfil.model';

export interface IVeterinario {
  id?: number;
  licenciaProfesional?: string;
  especialidad?: string;
  estado?: keyof typeof Estado;
  horaInicioJornada?: string;
  horaFinJornada?: string;
  diasAtencion?: string;
  duracionCita?: number;
  perfil?: IPerfil;
}

export const defaultValue: Readonly<IVeterinario> = {};
