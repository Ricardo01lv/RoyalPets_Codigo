package com.mycompany.royalpets.service.mapper;

import com.mycompany.royalpets.domain.Cliente;
import com.mycompany.royalpets.domain.Perfil;
import com.mycompany.royalpets.service.dto.ClienteDTO;
import com.mycompany.royalpets.service.dto.PerfilDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link Cliente} and its DTO {@link ClienteDTO}.
 */
@Mapper(componentModel = "spring")
public interface ClienteMapper extends EntityMapper<ClienteDTO, Cliente> {
    @Mapping(target = "perfil", source = "perfil", qualifiedByName = "perfilPrimerNombre")
    ClienteDTO toDto(Cliente s);

    @Named("perfilPrimerNombre")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "primerNombre", source = "primerNombre")
    PerfilDTO toDtoPerfilPrimerNombre(Perfil perfil);
}
