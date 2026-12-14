package com.mycompany.royalpets.service.impl;

import com.mycompany.royalpets.domain.CitaServicio;
import com.mycompany.royalpets.repository.CitaServicioRepository;
import com.mycompany.royalpets.service.CitaServicioService;
import com.mycompany.royalpets.service.dto.CitaServicioDTO;
import com.mycompany.royalpets.service.mapper.CitaServicioMapper;
import java.util.LinkedList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.mycompany.royalpets.domain.CitaServicio}.
 */
@Service
@Transactional
public class CitaServicioServiceImpl implements CitaServicioService {

    private static final Logger LOG = LoggerFactory.getLogger(CitaServicioServiceImpl.class);

    private final CitaServicioRepository citaServicioRepository;

    private final CitaServicioMapper citaServicioMapper;

    public CitaServicioServiceImpl(CitaServicioRepository citaServicioRepository, CitaServicioMapper citaServicioMapper) {
        this.citaServicioRepository = citaServicioRepository;
        this.citaServicioMapper = citaServicioMapper;
    }

    @Override
    public CitaServicioDTO save(CitaServicioDTO citaServicioDTO) {
        LOG.debug("Request to save CitaServicio : {}", citaServicioDTO);
        CitaServicio citaServicio = citaServicioMapper.toEntity(citaServicioDTO);
        citaServicio = citaServicioRepository.save(citaServicio);
        return citaServicioMapper.toDto(citaServicio);
    }

    @Override
    public CitaServicioDTO update(CitaServicioDTO citaServicioDTO) {
        LOG.debug("Request to update CitaServicio : {}", citaServicioDTO);
        CitaServicio citaServicio = citaServicioMapper.toEntity(citaServicioDTO);
        citaServicio = citaServicioRepository.save(citaServicio);
        return citaServicioMapper.toDto(citaServicio);
    }

    @Override
    public Optional<CitaServicioDTO> partialUpdate(CitaServicioDTO citaServicioDTO) {
        LOG.debug("Request to partially update CitaServicio : {}", citaServicioDTO);

        return citaServicioRepository
            .findById(citaServicioDTO.getId())
            .map(existingCitaServicio -> {
                citaServicioMapper.partialUpdate(existingCitaServicio, citaServicioDTO);

                return existingCitaServicio;
            })
            .map(citaServicioRepository::save)
            .map(citaServicioMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<CitaServicioDTO> findAll(Pageable pageable) {
        LOG.debug("Request to get all CitaServicios");
        return citaServicioRepository.findAll(pageable).map(citaServicioMapper::toDto);
    }

    public Page<CitaServicioDTO> findAllWithEagerRelationships(Pageable pageable) {
        return citaServicioRepository.findAllWithEagerRelationships(pageable).map(citaServicioMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public List<CitaServicioDTO> findByCurrentUser() {
        LOG.debug("Request to get CitaServicios of current user");
        return citaServicioRepository.findByMascotaClientePerfilUserIsCurrentUser().stream()
            .map(citaServicioMapper::toDto)
            .collect(Collectors.toCollection(LinkedList::new));
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<CitaServicioDTO> findOne(Long id) {
        LOG.debug("Request to get CitaServicio : {}", id);
        return citaServicioRepository.findOneWithEagerRelationships(id).map(citaServicioMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete CitaServicio : {}", id);
        citaServicioRepository.deleteById(id);
    }
}
