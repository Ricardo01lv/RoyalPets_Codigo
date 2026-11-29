package com.mycompany.royalpets.service.mapper;

import com.mycompany.royalpets.domain.Servicio;
import com.mycompany.royalpets.service.dto.ServicioDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link Servicio} and its DTO {@link ServicioDTO}.
 */
@Mapper(componentModel = "spring")
public interface ServicioMapper extends EntityMapper<ServicioDTO, Servicio> {}
