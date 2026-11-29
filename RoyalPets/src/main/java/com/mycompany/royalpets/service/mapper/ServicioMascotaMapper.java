package com.mycompany.royalpets.service.mapper;

import com.mycompany.royalpets.domain.CitaServicio;
import com.mycompany.royalpets.domain.Servicio;
import com.mycompany.royalpets.domain.ServicioMascota;
import com.mycompany.royalpets.service.dto.CitaServicioDTO;
import com.mycompany.royalpets.service.dto.ServicioDTO;
import com.mycompany.royalpets.service.dto.ServicioMascotaDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link ServicioMascota} and its DTO {@link ServicioMascotaDTO}.
 */
@Mapper(componentModel = "spring")
public interface ServicioMascotaMapper extends EntityMapper<ServicioMascotaDTO, ServicioMascota> {
    @Mapping(target = "servicio", source = "servicio", qualifiedByName = "servicioNombre")
    @Mapping(target = "citaServicio", source = "citaServicio", qualifiedByName = "citaServicioFechaCita")
    ServicioMascotaDTO toDto(ServicioMascota s);

    @Named("servicioNombre")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "nombre", source = "nombre")
    ServicioDTO toDtoServicioNombre(Servicio servicio);

    @Named("citaServicioFechaCita")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "fechaCita", source = "fechaCita")
    CitaServicioDTO toDtoCitaServicioFechaCita(CitaServicio citaServicio);
}
