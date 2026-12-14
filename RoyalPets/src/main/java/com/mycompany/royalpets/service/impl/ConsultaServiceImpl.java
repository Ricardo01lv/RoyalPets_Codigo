package com.mycompany.royalpets.service.impl;

import com.mycompany.royalpets.domain.Consulta;
import com.mycompany.royalpets.repository.ConsultaRepository;
import com.mycompany.royalpets.service.ConsultaService;
import com.mycompany.royalpets.service.dto.ConsultaDTO;
import com.mycompany.royalpets.service.mapper.ConsultaMapper;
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
 * Service Implementation for managing {@link com.mycompany.royalpets.domain.Consulta}.
 */
@Service
@Transactional
public class ConsultaServiceImpl implements ConsultaService {

    private static final Logger LOG = LoggerFactory.getLogger(ConsultaServiceImpl.class);

    private final ConsultaRepository consultaRepository;

    private final ConsultaMapper consultaMapper;

    public ConsultaServiceImpl(ConsultaRepository consultaRepository, ConsultaMapper consultaMapper) {
        this.consultaRepository = consultaRepository;
        this.consultaMapper = consultaMapper;
    }

    @Override
    public ConsultaDTO save(ConsultaDTO consultaDTO) {
        LOG.debug("Request to save Consulta : {}", consultaDTO);
        Consulta consulta = consultaMapper.toEntity(consultaDTO);
        consulta = consultaRepository.save(consulta);
        return consultaMapper.toDto(consulta);
    }

    @Override
    public ConsultaDTO update(ConsultaDTO consultaDTO) {
        LOG.debug("Request to update Consulta : {}", consultaDTO);
        Consulta consulta = consultaMapper.toEntity(consultaDTO);
        consulta = consultaRepository.save(consulta);
        return consultaMapper.toDto(consulta);
    }

    @Override
    public Optional<ConsultaDTO> partialUpdate(ConsultaDTO consultaDTO) {
        LOG.debug("Request to partially update Consulta : {}", consultaDTO);

        return consultaRepository
            .findById(consultaDTO.getId())
            .map(existingConsulta -> {
                consultaMapper.partialUpdate(existingConsulta, consultaDTO);

                return existingConsulta;
            })
            .map(consultaRepository::save)
            .map(consultaMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<ConsultaDTO> findAll(Pageable pageable) {
        LOG.debug("Request to get all Consultas");
        return consultaRepository.findAll(pageable).map(consultaMapper::toDto);
    }

    public Page<ConsultaDTO> findAllWithEagerRelationships(Pageable pageable) {
        return consultaRepository.findAllWithEagerRelationships(pageable).map(consultaMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ConsultaDTO> findByCurrentUser() {
        LOG.debug("Request to get Consultas of current user");
        return consultaRepository.findByHistorialClinicoMascotaClientePerfilUserIsCurrentUser().stream()
            .map(consultaMapper::toDto)
            .collect(Collectors.toCollection(LinkedList::new));
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<ConsultaDTO> findOne(Long id) {
        LOG.debug("Request to get Consulta : {}", id);
        return consultaRepository.findOneWithEagerRelationships(id).map(consultaMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete Consulta : {}", id);
        consultaRepository.deleteById(id);
    }
}
