package com.mycompany.royalpets.service.impl;

import com.mycompany.royalpets.domain.Mascota;
import com.mycompany.royalpets.repository.MascotaRepository;
import com.mycompany.royalpets.service.MascotaService;
import com.mycompany.royalpets.service.dto.MascotaDTO;
import com.mycompany.royalpets.service.mapper.MascotaMapper;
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
 * Service Implementation for managing {@link com.mycompany.royalpets.domain.Mascota}.
 */
@Service
@Transactional
public class MascotaServiceImpl implements MascotaService {

    private static final Logger LOG = LoggerFactory.getLogger(MascotaServiceImpl.class);

    private final MascotaRepository mascotaRepository;

    private final MascotaMapper mascotaMapper;

    public MascotaServiceImpl(MascotaRepository mascotaRepository, MascotaMapper mascotaMapper) {
        this.mascotaRepository = mascotaRepository;
        this.mascotaMapper = mascotaMapper;
    }

    @Override
    public MascotaDTO save(MascotaDTO mascotaDTO) {
        LOG.debug("Request to save Mascota : {}", mascotaDTO);
        Mascota mascota = mascotaMapper.toEntity(mascotaDTO);
        mascota = mascotaRepository.save(mascota);
        return mascotaMapper.toDto(mascota);
    }

    @Override
    public MascotaDTO update(MascotaDTO mascotaDTO) {
        LOG.debug("Request to update Mascota : {}", mascotaDTO);
        Mascota mascota = mascotaMapper.toEntity(mascotaDTO);
        mascota = mascotaRepository.save(mascota);
        return mascotaMapper.toDto(mascota);
    }

    @Override
    public Optional<MascotaDTO> partialUpdate(MascotaDTO mascotaDTO) {
        LOG.debug("Request to partially update Mascota : {}", mascotaDTO);

        return mascotaRepository
            .findById(mascotaDTO.getId())
            .map(existingMascota -> {
                mascotaMapper.partialUpdate(existingMascota, mascotaDTO);

                return existingMascota;
            })
            .map(mascotaRepository::save)
            .map(mascotaMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<MascotaDTO> findAll(Pageable pageable) {
        LOG.debug("Request to get all Mascotas");
        return mascotaRepository.findAll(pageable).map(mascotaMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public List<MascotaDTO> findByCurrentUser() {
        LOG.debug("Request to get Mascotas of current user");
        return mascotaRepository.findByClientePerfilUserIsCurrentUser().stream()
            .map(mascotaMapper::toDto)
            .collect(Collectors.toCollection(LinkedList::new));
    }

    /**
     *  Get all the mascotas where HistorialClinico is {@code null}.
     *  @return the list of entities.
     */
    @Transactional(readOnly = true)
    public List<MascotaDTO> findAllWhereHistorialClinicoIsNull() {
        LOG.debug("Request to get all mascotas where HistorialClinico is null");
        return StreamSupport.stream(mascotaRepository.findAll().spliterator(), false)
            .filter(mascota -> mascota.getHistorialClinico() == null)
            .map(mascotaMapper::toDto)
            .collect(Collectors.toCollection(LinkedList::new));
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<MascotaDTO> findOne(Long id) {
        LOG.debug("Request to get Mascota : {}", id);
        return mascotaRepository.findById(id).map(mascotaMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete Mascota : {}", id);
        mascotaRepository.deleteById(id);
    }
}
