package com.mycompany.royalpets.service.impl;

import com.mycompany.royalpets.domain.CitaMedica;
import com.mycompany.royalpets.repository.CitaMedicaRepository;
import com.mycompany.royalpets.service.CitaMedicaService;
import com.mycompany.royalpets.service.dto.CitaMedicaDTO;
import com.mycompany.royalpets.service.mapper.CitaMedicaMapper;
import java.util.LinkedList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.mycompany.royalpets.domain.CitaMedica}.
 */
@Service
@Transactional
public class CitaMedicaServiceImpl implements CitaMedicaService {

    private static final Logger LOG = LoggerFactory.getLogger(CitaMedicaServiceImpl.class);

    private final CitaMedicaRepository citaMedicaRepository;

    private final CitaMedicaMapper citaMedicaMapper;

    public CitaMedicaServiceImpl(CitaMedicaRepository citaMedicaRepository, CitaMedicaMapper citaMedicaMapper) {
        this.citaMedicaRepository = citaMedicaRepository;
        this.citaMedicaMapper = citaMedicaMapper;
    }

    @Override
    public CitaMedicaDTO save(CitaMedicaDTO citaMedicaDTO) {
        LOG.debug("Request to save CitaMedica : {}", citaMedicaDTO);
        CitaMedica citaMedica = citaMedicaMapper.toEntity(citaMedicaDTO);
        citaMedica = citaMedicaRepository.save(citaMedica);
        return citaMedicaMapper.toDto(citaMedica);
    }

    @Override
    public CitaMedicaDTO update(CitaMedicaDTO citaMedicaDTO) {
        LOG.debug("Request to update CitaMedica : {}", citaMedicaDTO);
        CitaMedica citaMedica = citaMedicaMapper.toEntity(citaMedicaDTO);
        citaMedica = citaMedicaRepository.save(citaMedica);
        return citaMedicaMapper.toDto(citaMedica);
    }

    @Override
    public Optional<CitaMedicaDTO> partialUpdate(CitaMedicaDTO citaMedicaDTO) {
        LOG.debug("Request to partially update CitaMedica : {}", citaMedicaDTO);

        return citaMedicaRepository
            .findById(citaMedicaDTO.getId())
            .map(existingCitaMedica -> {
                citaMedicaMapper.partialUpdate(existingCitaMedica, citaMedicaDTO);

                return existingCitaMedica;
            })
            .map(citaMedicaRepository::save)
            .map(citaMedicaMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<CitaMedicaDTO> findAll(Pageable pageable) {
        LOG.debug("Request to get all CitaMedicas");
        return citaMedicaRepository.findAll(pageable).map(citaMedicaMapper::toDto);
    }

    public Page<CitaMedicaDTO> findAllWithEagerRelationships(Pageable pageable) {
        return citaMedicaRepository.findAllWithEagerRelationships(pageable).map(citaMedicaMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public List<CitaMedicaDTO> findByCurrentUser() {
        LOG.debug("Request to get CitaMedicas of current user");
        return citaMedicaRepository.findByMascotaClientePerfilUserIsCurrentUser().stream()
            .map(citaMedicaMapper::toDto)
            .collect(Collectors.toCollection(LinkedList::new));
    }

    /**
     *  Get all the citaMedicas where Consulta is {@code null}.
     *  @return the list of entities.
     */
    @Transactional(readOnly = true)
    public List<CitaMedicaDTO> findAllWhereConsultaIsNull() {
        LOG.debug("Request to get all citaMedicas where Consulta is null");
        return StreamSupport.stream(citaMedicaRepository.findAll().spliterator(), false)
            .filter(citaMedica -> citaMedica.getConsulta() == null)
            .map(citaMedicaMapper::toDto)
            .collect(Collectors.toCollection(LinkedList::new));
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<CitaMedicaDTO> findOne(Long id) {
        LOG.debug("Request to get CitaMedica : {}", id);
        return citaMedicaRepository.findOneWithEagerRelationships(id).map(citaMedicaMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete CitaMedica : {}", id);
        citaMedicaRepository.deleteById(id);
    }
}
