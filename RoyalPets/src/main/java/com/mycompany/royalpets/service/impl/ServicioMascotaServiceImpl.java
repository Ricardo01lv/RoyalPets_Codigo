package com.mycompany.royalpets.service.impl;

import com.mycompany.royalpets.domain.ServicioMascota;
import com.mycompany.royalpets.repository.ServicioMascotaRepository;
import com.mycompany.royalpets.service.ServicioMascotaService;
import com.mycompany.royalpets.service.dto.ServicioMascotaDTO;
import com.mycompany.royalpets.service.mapper.ServicioMascotaMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.mycompany.royalpets.domain.ServicioMascota}.
 */
@Service
@Transactional
public class ServicioMascotaServiceImpl implements ServicioMascotaService {

    private static final Logger LOG = LoggerFactory.getLogger(ServicioMascotaServiceImpl.class);

    private final ServicioMascotaRepository servicioMascotaRepository;

    private final ServicioMascotaMapper servicioMascotaMapper;

    public ServicioMascotaServiceImpl(ServicioMascotaRepository servicioMascotaRepository, ServicioMascotaMapper servicioMascotaMapper) {
        this.servicioMascotaRepository = servicioMascotaRepository;
        this.servicioMascotaMapper = servicioMascotaMapper;
    }

    @Override
    public ServicioMascotaDTO save(ServicioMascotaDTO servicioMascotaDTO) {
        LOG.debug("Request to save ServicioMascota : {}", servicioMascotaDTO);
        ServicioMascota servicioMascota = servicioMascotaMapper.toEntity(servicioMascotaDTO);
        servicioMascota = servicioMascotaRepository.save(servicioMascota);
        return servicioMascotaMapper.toDto(servicioMascota);
    }

    @Override
    public ServicioMascotaDTO update(ServicioMascotaDTO servicioMascotaDTO) {
        LOG.debug("Request to update ServicioMascota : {}", servicioMascotaDTO);
        ServicioMascota servicioMascota = servicioMascotaMapper.toEntity(servicioMascotaDTO);
        servicioMascota = servicioMascotaRepository.save(servicioMascota);
        return servicioMascotaMapper.toDto(servicioMascota);
    }

    @Override
    public Optional<ServicioMascotaDTO> partialUpdate(ServicioMascotaDTO servicioMascotaDTO) {
        LOG.debug("Request to partially update ServicioMascota : {}", servicioMascotaDTO);

        return servicioMascotaRepository
            .findById(servicioMascotaDTO.getId())
            .map(existingServicioMascota -> {
                servicioMascotaMapper.partialUpdate(existingServicioMascota, servicioMascotaDTO);

                return existingServicioMascota;
            })
            .map(servicioMascotaRepository::save)
            .map(servicioMascotaMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<ServicioMascotaDTO> findAll(Pageable pageable) {
        LOG.debug("Request to get all ServicioMascotas");
        return servicioMascotaRepository.findAll(pageable).map(servicioMascotaMapper::toDto);
    }

    public Page<ServicioMascotaDTO> findAllWithEagerRelationships(Pageable pageable) {
        return servicioMascotaRepository.findAllWithEagerRelationships(pageable).map(servicioMascotaMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<ServicioMascotaDTO> findOne(Long id) {
        LOG.debug("Request to get ServicioMascota : {}", id);
        return servicioMascotaRepository.findOneWithEagerRelationships(id).map(servicioMascotaMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete ServicioMascota : {}", id);
        servicioMascotaRepository.deleteById(id);
    }
}
