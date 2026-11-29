package com.mycompany.royalpets.service.mapper;

import com.mycompany.royalpets.domain.Consulta;
import com.mycompany.royalpets.domain.Tratamiento;
import com.mycompany.royalpets.service.dto.ConsultaDTO;
import com.mycompany.royalpets.service.dto.TratamientoDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link Tratamiento} and its DTO {@link TratamientoDTO}.
 */
@Mapper(componentModel = "spring")
public interface TratamientoMapper extends EntityMapper<TratamientoDTO, Tratamiento> {
    @Mapping(target = "consulta", source = "consulta", qualifiedByName = "consultaFechaConsulta")
    TratamientoDTO toDto(Tratamiento s);

    @Named("consultaFechaConsulta")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "fechaConsulta", source = "fechaConsulta")
    ConsultaDTO toDtoConsultaFechaConsulta(Consulta consulta);
}
