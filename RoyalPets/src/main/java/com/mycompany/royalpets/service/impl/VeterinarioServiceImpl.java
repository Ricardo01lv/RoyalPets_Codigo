package com.mycompany.royalpets.service.impl;

import com.mycompany.royalpets.domain.Veterinario;
import com.mycompany.royalpets.repository.VeterinarioRepository;
import com.mycompany.royalpets.service.VeterinarioService;
import com.mycompany.royalpets.service.dto.VeterinarioDTO;
import com.mycompany.royalpets.service.mapper.VeterinarioMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.mycompany.royalpets.domain.Veterinario}.
 */
@Service
@Transactional
public class VeterinarioServiceImpl implements VeterinarioService {

    private static final Logger LOG = LoggerFactory.getLogger(VeterinarioServiceImpl.class);

    private final VeterinarioRepository veterinarioRepository;

    private final VeterinarioMapper veterinarioMapper;

    public VeterinarioServiceImpl(VeterinarioRepository veterinarioRepository, VeterinarioMapper veterinarioMapper) {
        this.veterinarioRepository = veterinarioRepository;
        this.veterinarioMapper = veterinarioMapper;
    }

    @Override
    public VeterinarioDTO save(VeterinarioDTO veterinarioDTO) {
        LOG.debug("Request to save Veterinario : {}", veterinarioDTO);
        Veterinario veterinario = veterinarioMapper.toEntity(veterinarioDTO);
        veterinario = veterinarioRepository.save(veterinario);
        return veterinarioMapper.toDto(veterinario);
    }

    @Override
    public VeterinarioDTO update(VeterinarioDTO veterinarioDTO) {
        LOG.debug("Request to update Veterinario : {}", veterinarioDTO);
        Veterinario veterinario = veterinarioMapper.toEntity(veterinarioDTO);
        veterinario = veterinarioRepository.save(veterinario);
        return veterinarioMapper.toDto(veterinario);
    }

    @Override
    public Optional<VeterinarioDTO> partialUpdate(VeterinarioDTO veterinarioDTO) {
        LOG.debug("Request to partially update Veterinario : {}", veterinarioDTO);

        return veterinarioRepository
            .findById(veterinarioDTO.getId())
            .map(existingVeterinario -> {
                veterinarioMapper.partialUpdate(existingVeterinario, veterinarioDTO);

                return existingVeterinario;
            })
            .map(veterinarioRepository::save)
            .map(veterinarioMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<VeterinarioDTO> findAll(Pageable pageable) {
        LOG.debug("Request to get all Veterinarios");
        return veterinarioRepository.findAll(pageable).map(veterinarioMapper::toDto);
    }

    public Page<VeterinarioDTO> findAllWithEagerRelationships(Pageable pageable) {
        return veterinarioRepository.findAllWithEagerRelationships(pageable).map(veterinarioMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<VeterinarioDTO> findOne(Long id) {
        LOG.debug("Request to get Veterinario : {}", id);
        return veterinarioRepository.findOneWithEagerRelationships(id).map(veterinarioMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete Veterinario : {}", id);
        veterinarioRepository.deleteById(id);
    }
}
