package com.mycompany.royalpets.service.mapper;

import com.mycompany.royalpets.domain.HistorialClinico;
import com.mycompany.royalpets.domain.Mascota;
import com.mycompany.royalpets.service.dto.HistorialClinicoDTO;
import com.mycompany.royalpets.service.dto.MascotaDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link HistorialClinico} and its DTO {@link HistorialClinicoDTO}.
 */
@Mapper(componentModel = "spring")
public interface HistorialClinicoMapper extends EntityMapper<HistorialClinicoDTO, HistorialClinico> {
    @Mapping(target = "mascota", source = "mascota", qualifiedByName = "mascotaNombre")
    HistorialClinicoDTO toDto(HistorialClinico s);

    @Named("mascotaNombre")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "nombre", source = "nombre")
    MascotaDTO toDtoMascotaNombre(Mascota mascota);
}
