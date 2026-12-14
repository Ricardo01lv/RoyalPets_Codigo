package com.mycompany.royalpets.service.impl;

import com.mycompany.royalpets.domain.Perfil;
import com.mycompany.royalpets.repository.PerfilRepository;
import com.mycompany.royalpets.service.PerfilService;
import com.mycompany.royalpets.service.dto.PerfilDTO;
import com.mycompany.royalpets.service.mapper.PerfilMapper;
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
 * Service Implementation for managing {@link com.mycompany.royalpets.domain.Perfil}.
 */
@Service
@Transactional
public class PerfilServiceImpl implements PerfilService {

    private static final Logger LOG = LoggerFactory.getLogger(PerfilServiceImpl.class);

    private final PerfilRepository perfilRepository;

    private final PerfilMapper perfilMapper;

    public PerfilServiceImpl(PerfilRepository perfilRepository, PerfilMapper perfilMapper) {
        this.perfilRepository = perfilRepository;
        this.perfilMapper = perfilMapper;
    }

    @Override
    public PerfilDTO save(PerfilDTO perfilDTO) {
        LOG.debug("Request to save Perfil : {}", perfilDTO);
        Perfil perfil = perfilMapper.toEntity(perfilDTO);
        perfil = perfilRepository.save(perfil);
        return perfilMapper.toDto(perfil);
    }

    @Override
    public PerfilDTO update(PerfilDTO perfilDTO) {
        LOG.debug("Request to update Perfil : {}", perfilDTO);
        Perfil perfil = perfilMapper.toEntity(perfilDTO);
        perfil = perfilRepository.save(perfil);
        return perfilMapper.toDto(perfil);
    }

    @Override
    public Optional<PerfilDTO> partialUpdate(PerfilDTO perfilDTO) {
        LOG.debug("Request to partially update Perfil : {}", perfilDTO);

        return perfilRepository
            .findById(perfilDTO.getId())
            .map(existingPerfil -> {
                perfilMapper.partialUpdate(existingPerfil, perfilDTO);

                return existingPerfil;
            })
            .map(perfilRepository::save)
            .map(perfilMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<PerfilDTO> findAll(Pageable pageable) {
        LOG.debug("Request to get all Perfils");
        return perfilRepository.findAll(pageable).map(perfilMapper::toDto);
    }

    public Page<PerfilDTO> findAllWithEagerRelationships(Pageable pageable) {
        return perfilRepository.findAllWithEagerRelationships(pageable).map(perfilMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public List<PerfilDTO> findByCurrentUser() {
        LOG.debug("Request to get Perfil of current user");
        return perfilRepository.findByUserIsCurrentUser().stream()
            .map(perfilMapper::toDto)
            .collect(Collectors.toCollection(LinkedList::new));
    }

    /**
     *  Get all the perfils where Empleado is {@code null}.
     *  @return the list of entities.
     */
    @Transactional(readOnly = true)
    public List<PerfilDTO> findAllWhereEmpleadoIsNull() {
        LOG.debug("Request to get all perfils where Empleado is null");
        return StreamSupport.stream(perfilRepository.findAll().spliterator(), false)
            .filter(perfil -> perfil.getEmpleado() == null)
            .map(perfilMapper::toDto)
            .collect(Collectors.toCollection(LinkedList::new));
    }

    /**
     *  Get all the perfils where Veterinario is {@code null}.
     *  @return the list of entities.
     */
    @Transactional(readOnly = true)
    public List<PerfilDTO> findAllWhereVeterinarioIsNull() {
        LOG.debug("Request to get all perfils where Veterinario is null");
        return StreamSupport.stream(perfilRepository.findAll().spliterator(), false)
            .filter(perfil -> perfil.getVeterinario() == null)
            .map(perfilMapper::toDto)
            .collect(Collectors.toCollection(LinkedList::new));
    }

    /**
     *  Get all the perfils where Cliente is {@code null}.
     *  @return the list of entities.
     */
    @Transactional(readOnly = true)
    public List<PerfilDTO> findAllWhereClienteIsNull() {
        LOG.debug("Request to get all perfils where Cliente is null");
        return StreamSupport.stream(perfilRepository.findAll().spliterator(), false)
            .filter(perfil -> perfil.getCliente() == null)
            .map(perfilMapper::toDto)
            .collect(Collectors.toCollection(LinkedList::new));
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<PerfilDTO> findOne(Long id) {
        LOG.debug("Request to get Perfil : {}", id);
        return perfilRepository.findOneWithEagerRelationships(id).map(perfilMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete Perfil : {}", id);
        perfilRepository.deleteById(id);
    }
}
