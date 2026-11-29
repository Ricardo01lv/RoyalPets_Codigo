package com.mycompany.royalpets.service.mapper;

import com.mycompany.royalpets.domain.Cliente;
import com.mycompany.royalpets.domain.Mascota;
import com.mycompany.royalpets.service.dto.ClienteDTO;
import com.mycompany.royalpets.service.dto.MascotaDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link Mascota} and its DTO {@link MascotaDTO}.
 */
@Mapper(componentModel = "spring")
public interface MascotaMapper extends EntityMapper<MascotaDTO, Mascota> {
    @Mapping(target = "cliente", source = "cliente", qualifiedByName = "clienteId")
    MascotaDTO toDto(Mascota s);

    @Named("clienteId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    ClienteDTO toDtoClienteId(Cliente cliente);
}
