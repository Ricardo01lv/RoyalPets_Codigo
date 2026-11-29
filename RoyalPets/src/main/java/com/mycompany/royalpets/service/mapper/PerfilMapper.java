package com.mycompany.royalpets.service.mapper;

import com.mycompany.royalpets.domain.Perfil;
import com.mycompany.royalpets.domain.TipoDocumento;
import com.mycompany.royalpets.domain.User;
import com.mycompany.royalpets.service.dto.PerfilDTO;
import com.mycompany.royalpets.service.dto.TipoDocumentoDTO;
import com.mycompany.royalpets.service.dto.UserDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link Perfil} and its DTO {@link PerfilDTO}.
 */
@Mapper(componentModel = "spring")
public interface PerfilMapper extends EntityMapper<PerfilDTO, Perfil> {
    @Mapping(target = "user", source = "user", qualifiedByName = "userLogin")
    @Mapping(target = "tipoDocumento", source = "tipoDocumento", qualifiedByName = "tipoDocumentoNombreTipo")
    PerfilDTO toDto(Perfil s);

    @Named("userLogin")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "login", source = "login")
    UserDTO toDtoUserLogin(User user);

    @Named("tipoDocumentoNombreTipo")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "nombreTipo", source = "nombreTipo")
    TipoDocumentoDTO toDtoTipoDocumentoNombreTipo(TipoDocumento tipoDocumento);
}
