package com.mycompany.royalpets.service.impl;

import com.mycompany.royalpets.domain.HistorialClinico;
import com.mycompany.royalpets.repository.HistorialClinicoRepository;
import com.mycompany.royalpets.service.HistorialClinicoService;
import com.mycompany.royalpets.service.dto.HistorialClinicoDTO;
import com.mycompany.royalpets.service.mapper.HistorialClinicoMapper;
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
 * Service Implementation for managing {@link com.mycompany.royalpets.domain.HistorialClinico}.
 */
@Service
@Transactional
public class HistorialClinicoServiceImpl implements HistorialClinicoService {

    private static final Logger LOG = LoggerFactory.getLogger(HistorialClinicoServiceImpl.class);

    private final HistorialClinicoRepository historialClinicoRepository;

    private final HistorialClinicoMapper historialClinicoMapper;

    public HistorialClinicoServiceImpl(
        HistorialClinicoRepository historialClinicoRepository,
        HistorialClinicoMapper historialClinicoMapper
    ) {
        this.historialClinicoRepository = historialClinicoRepository;
        this.historialClinicoMapper = historialClinicoMapper;
    }

    @Override
    public HistorialClinicoDTO save(HistorialClinicoDTO historialClinicoDTO) {
        LOG.debug("Request to save HistorialClinico : {}", historialClinicoDTO);
        HistorialClinico historialClinico = historialClinicoMapper.toEntity(historialClinicoDTO);
        historialClinico = historialClinicoRepository.save(historialClinico);
        return historialClinicoMapper.toDto(historialClinico);
    }

    @Override
    public HistorialClinicoDTO update(HistorialClinicoDTO historialClinicoDTO) {
        LOG.debug("Request to update HistorialClinico : {}", historialClinicoDTO);
        HistorialClinico historialClinico = historialClinicoMapper.toEntity(historialClinicoDTO);
        historialClinico = historialClinicoRepository.save(historialClinico);
        return historialClinicoMapper.toDto(historialClinico);
    }

    @Override
    public Optional<HistorialClinicoDTO> partialUpdate(HistorialClinicoDTO historialClinicoDTO) {
        LOG.debug("Request to partially update HistorialClinico : {}", historialClinicoDTO);

        return historialClinicoRepository
            .findById(historialClinicoDTO.getId())
            .map(existingHistorialClinico -> {
                historialClinicoMapper.partialUpdate(existingHistorialClinico, historialClinicoDTO);

                return existingHistorialClinico;
            })
            .map(historialClinicoRepository::save)
            .map(historialClinicoMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<HistorialClinicoDTO> findAll(Pageable pageable) {
        LOG.debug("Request to get all HistorialClinicos");
        return historialClinicoRepository.findAll(pageable).map(historialClinicoMapper::toDto);
    }

    public Page<HistorialClinicoDTO> findAllWithEagerRelationships(Pageable pageable) {
        return historialClinicoRepository.findAllWithEagerRelationships(pageable).map(historialClinicoMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public List<HistorialClinicoDTO> findByCurrentUser() {
        LOG.debug("Request to get HistorialClinicos of current user");
        return historialClinicoRepository.findByMascotaClientePerfilUserIsCurrentUser().stream()
            .map(historialClinicoMapper::toDto)
            .collect(Collectors.toCollection(LinkedList::new));
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<HistorialClinicoDTO> findOne(Long id) {
        LOG.debug("Request to get HistorialClinico : {}", id);
        return historialClinicoRepository.findOneWithEagerRelationships(id).map(historialClinicoMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete HistorialClinico : {}", id);
        historialClinicoRepository.deleteById(id);
    }
}
