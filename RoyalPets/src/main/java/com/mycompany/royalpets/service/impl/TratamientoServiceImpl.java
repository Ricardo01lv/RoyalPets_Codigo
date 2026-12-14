package com.mycompany.royalpets.service.impl;

import com.mycompany.royalpets.domain.Tratamiento;
import com.mycompany.royalpets.repository.TratamientoRepository;
import com.mycompany.royalpets.service.TratamientoService;
import com.mycompany.royalpets.service.dto.TratamientoDTO;
import com.mycompany.royalpets.service.mapper.TratamientoMapper;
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
 * Service Implementation for managing {@link com.mycompany.royalpets.domain.Tratamiento}.
 */
@Service
@Transactional
public class TratamientoServiceImpl implements TratamientoService {

    private static final Logger LOG = LoggerFactory.getLogger(TratamientoServiceImpl.class);

    private final TratamientoRepository tratamientoRepository;

    private final TratamientoMapper tratamientoMapper;

    public TratamientoServiceImpl(TratamientoRepository tratamientoRepository, TratamientoMapper tratamientoMapper) {
        this.tratamientoRepository = tratamientoRepository;
        this.tratamientoMapper = tratamientoMapper;
    }

    @Override
    public TratamientoDTO save(TratamientoDTO tratamientoDTO) {
        LOG.debug("Request to save Tratamiento : {}", tratamientoDTO);
        Tratamiento tratamiento = tratamientoMapper.toEntity(tratamientoDTO);
        tratamiento = tratamientoRepository.save(tratamiento);
        return tratamientoMapper.toDto(tratamiento);
    }

    @Override
    public TratamientoDTO update(TratamientoDTO tratamientoDTO) {
        LOG.debug("Request to update Tratamiento : {}", tratamientoDTO);
        Tratamiento tratamiento = tratamientoMapper.toEntity(tratamientoDTO);
        tratamiento = tratamientoRepository.save(tratamiento);
        return tratamientoMapper.toDto(tratamiento);
    }

    @Override
    public Optional<TratamientoDTO> partialUpdate(TratamientoDTO tratamientoDTO) {
        LOG.debug("Request to partially update Tratamiento : {}", tratamientoDTO);

        return tratamientoRepository
            .findById(tratamientoDTO.getId())
            .map(existingTratamiento -> {
                tratamientoMapper.partialUpdate(existingTratamiento, tratamientoDTO);

                return existingTratamiento;
            })
            .map(tratamientoRepository::save)
            .map(tratamientoMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<TratamientoDTO> findAll(Pageable pageable) {
        LOG.debug("Request to get all Tratamientos");
        return tratamientoRepository.findAll(pageable).map(tratamientoMapper::toDto);
    }

    public Page<TratamientoDTO> findAllWithEagerRelationships(Pageable pageable) {
        return tratamientoRepository.findAllWithEagerRelationships(pageable).map(tratamientoMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public List<TratamientoDTO> findByCurrentUser() {
        LOG.debug("Request to get Tratamientos of current user");
        return tratamientoRepository.findByConsultaHistorialClinicoMascotaClientePerfilUserIsCurrentUser().stream()
            .map(tratamientoMapper::toDto)
            .collect(Collectors.toCollection(LinkedList::new));
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<TratamientoDTO> findOne(Long id) {
        LOG.debug("Request to get Tratamiento : {}", id);
        return tratamientoRepository.findOneWithEagerRelationships(id).map(tratamientoMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete Tratamiento : {}", id);
        tratamientoRepository.deleteById(id);
    }
}
