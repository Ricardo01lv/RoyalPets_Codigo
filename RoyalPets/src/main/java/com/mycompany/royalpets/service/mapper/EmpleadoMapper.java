package com.mycompany.royalpets.service.mapper;

import com.mycompany.royalpets.domain.Empleado;
import com.mycompany.royalpets.domain.Perfil;
import com.mycompany.royalpets.service.dto.EmpleadoDTO;
import com.mycompany.royalpets.service.dto.PerfilDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link Empleado} and its DTO {@link EmpleadoDTO}.
 */
@Mapper(componentModel = "spring")
public interface EmpleadoMapper extends EntityMapper<EmpleadoDTO, Empleado> {
    @Mapping(target = "perfil", source = "perfil", qualifiedByName = "perfilPrimerNombre")
    EmpleadoDTO toDto(Empleado s);

    @Named("perfilPrimerNombre")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "primerNombre", source = "primerNombre")
    PerfilDTO toDtoPerfilPrimerNombre(Perfil perfil);
}
