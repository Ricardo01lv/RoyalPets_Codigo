package com.mycompany.royalpets.service.mapper;

import com.mycompany.royalpets.domain.CitaMedica;
import com.mycompany.royalpets.domain.Mascota;
import com.mycompany.royalpets.domain.Veterinario;
import com.mycompany.royalpets.service.dto.CitaMedicaDTO;
import com.mycompany.royalpets.service.dto.MascotaDTO;
import com.mycompany.royalpets.service.dto.VeterinarioDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link CitaMedica} and its DTO {@link CitaMedicaDTO}.
 */
@Mapper(componentModel = "spring")
public interface CitaMedicaMapper extends EntityMapper<CitaMedicaDTO, CitaMedica> {
    @Mapping(target = "mascota", source = "mascota", qualifiedByName = "mascotaNombre")
    @Mapping(target = "veterinario", source = "veterinario", qualifiedByName = "veterinarioLicenciaProfesional")
    CitaMedicaDTO toDto(CitaMedica s);

    @Named("mascotaNombre")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "nombre", source = "nombre")
    MascotaDTO toDtoMascotaNombre(Mascota mascota);

    @Named("veterinarioLicenciaProfesional")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "licenciaProfesional", source = "licenciaProfesional")
    VeterinarioDTO toDtoVeterinarioLicenciaProfesional(Veterinario veterinario);
}
