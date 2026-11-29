package com.mycompany.royalpets.service.mapper;

import com.mycompany.royalpets.domain.Perfil;
import com.mycompany.royalpets.domain.Veterinario;
import com.mycompany.royalpets.service.dto.PerfilDTO;
import com.mycompany.royalpets.service.dto.VeterinarioDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link Veterinario} and its DTO {@link VeterinarioDTO}.
 */
@Mapper(componentModel = "spring")
public interface VeterinarioMapper extends EntityMapper<VeterinarioDTO, Veterinario> {
    @Mapping(target = "perfil", source = "perfil", qualifiedByName = "perfilPrimerNombre")
    VeterinarioDTO toDto(Veterinario s);

    @Named("perfilPrimerNombre")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "primerNombre", source = "primerNombre")
    PerfilDTO toDtoPerfilPrimerNombre(Perfil perfil);
}
