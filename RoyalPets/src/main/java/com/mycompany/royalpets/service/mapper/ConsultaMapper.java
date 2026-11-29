package com.mycompany.royalpets.service.mapper;

import com.mycompany.royalpets.domain.CitaMedica;
import com.mycompany.royalpets.domain.Consulta;
import com.mycompany.royalpets.domain.HistorialClinico;
import com.mycompany.royalpets.service.dto.CitaMedicaDTO;
import com.mycompany.royalpets.service.dto.ConsultaDTO;
import com.mycompany.royalpets.service.dto.HistorialClinicoDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link Consulta} and its DTO {@link ConsultaDTO}.
 */
@Mapper(componentModel = "spring")
public interface ConsultaMapper extends EntityMapper<ConsultaDTO, Consulta> {
    @Mapping(target = "citaMedica", source = "citaMedica", qualifiedByName = "citaMedicaFechaCita")
    @Mapping(target = "historialClinico", source = "historialClinico", qualifiedByName = "historialClinicoFechaCreacion")
    ConsultaDTO toDto(Consulta s);

    @Named("citaMedicaFechaCita")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "fechaCita", source = "fechaCita")
    CitaMedicaDTO toDtoCitaMedicaFechaCita(CitaMedica citaMedica);

    @Named("historialClinicoFechaCreacion")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "fechaCreacion", source = "fechaCreacion")
    HistorialClinicoDTO toDtoHistorialClinicoFechaCreacion(HistorialClinico historialClinico);
}
