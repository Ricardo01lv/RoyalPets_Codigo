package com.mycompany.royalpets.service.mapper;

import com.mycompany.royalpets.domain.CitaServicio;
import com.mycompany.royalpets.domain.Empleado;
import com.mycompany.royalpets.domain.Mascota;
import com.mycompany.royalpets.service.dto.CitaServicioDTO;
import com.mycompany.royalpets.service.dto.EmpleadoDTO;
import com.mycompany.royalpets.service.dto.MascotaDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link CitaServicio} and its DTO {@link CitaServicioDTO}.
 */
@Mapper(componentModel = "spring")
public interface CitaServicioMapper extends EntityMapper<CitaServicioDTO, CitaServicio> {
    @Mapping(target = "mascota", source = "mascota", qualifiedByName = "mascotaNombre")
    @Mapping(target = "empleado", source = "empleado", qualifiedByName = "empleadoCodigoEmpleado")
    CitaServicioDTO toDto(CitaServicio s);

    @Named("mascotaNombre")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "nombre", source = "nombre")
    MascotaDTO toDtoMascotaNombre(Mascota mascota);

    @Named("empleadoCodigoEmpleado")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "codigoEmpleado", source = "codigoEmpleado")
    EmpleadoDTO toDtoEmpleadoCodigoEmpleado(Empleado empleado);
}
