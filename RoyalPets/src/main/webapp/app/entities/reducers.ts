import citaMedica from 'app/entities/cita-medica/cita-medica.reducer';
import citaServicio from 'app/entities/cita-servicio/cita-servicio.reducer';
import cliente from 'app/entities/cliente/cliente.reducer';
import consulta from 'app/entities/consulta/consulta.reducer';
import empleado from 'app/entities/empleado/empleado.reducer';
import historialClinico from 'app/entities/historial-clinico/historial-clinico.reducer';
import mascota from 'app/entities/mascota/mascota.reducer';
import perfil from 'app/entities/perfil/perfil.reducer';
import servicio from 'app/entities/servicio/servicio.reducer';
import servicioMascota from 'app/entities/servicio-mascota/servicio-mascota.reducer';
import tipoDocumento from 'app/entities/tipo-documento/tipo-documento.reducer';
import tratamiento from 'app/entities/tratamiento/tratamiento.reducer';
import veterinario from 'app/entities/veterinario/veterinario.reducer';
/* jhipster-needle-add-reducer-import - JHipster will add reducer here */

const entitiesReducers = {
  tipoDocumento,
  perfil,
  empleado,
  veterinario,
  cliente,
  servicio,
  mascota,
  citaMedica,
  historialClinico,
  consulta,
  tratamiento,
  citaServicio,
  servicioMascota,
  // jhipster-needle-add-reducer-combine - JHipster will add reducer here
};

export default entitiesReducers;
