package io.bootify.my_appdesarrollo.service;

import io.bootify.my_appdesarrollo.domain.Conductor;
import io.bootify.my_appdesarrollo.events.BeforeDeleteConductor;
import io.bootify.my_appdesarrollo.model.ConductorDTO;
import io.bootify.my_appdesarrollo.repos.ConductorRepository;
import io.bootify.my_appdesarrollo.util.CustomCollectors;
import io.bootify.my_appdesarrollo.util.NotFoundException;
import java.util.List;
import java.util.Map;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;


@Service
public class ConductorService {

    private final ConductorRepository conductorRepository;
    private final ApplicationEventPublisher publisher;

    public ConductorService(final ConductorRepository conductorRepository,
            final ApplicationEventPublisher publisher) {
        this.conductorRepository = conductorRepository;
        this.publisher = publisher;
    }

    public List<ConductorDTO> findAll() {
        final List<Conductor> conductors = conductorRepository.findAll(Sort.by("id"));
        return conductors.stream()
                .map(conductor -> mapToDTO(conductor, new ConductorDTO()))
                .toList();
    }

    public ConductorDTO get(final Long id) {
        return conductorRepository.findById(id)
                .map(conductor -> mapToDTO(conductor, new ConductorDTO()))
                .orElseThrow(NotFoundException::new);
    }

    public Long create(final ConductorDTO conductorDTO) {
        final Conductor conductor = new Conductor();
        mapToEntity(conductorDTO, conductor);
        return conductorRepository.save(conductor).getId();
    }

    public void update(final Long id, final ConductorDTO conductorDTO) {
        final Conductor conductor = conductorRepository.findById(id)
                .orElseThrow(NotFoundException::new);
        mapToEntity(conductorDTO, conductor);
        conductorRepository.save(conductor);
    }

    public void delete(final Long id) {
        final Conductor conductor = conductorRepository.findById(id)
                .orElseThrow(NotFoundException::new);
        publisher.publishEvent(new BeforeDeleteConductor(id));
        conductorRepository.delete(conductor);
    }

    private ConductorDTO mapToDTO(final Conductor conductor, final ConductorDTO conductorDTO) {
        conductorDTO.setId(conductor.getId());
        conductorDTO.setNombre(conductor.getNombre());
        conductorDTO.setCorreo(conductor.getCorreo());
        return conductorDTO;
    }

    private Conductor mapToEntity(final ConductorDTO conductorDTO, final Conductor conductor) {
        conductor.setNombre(conductorDTO.getNombre());
        conductor.setCorreo(conductorDTO.getCorreo());
        return conductor;
    }

    public Map<Long, Long> getConductorValues() {
        return conductorRepository.findAll(Sort.by("id"))
                .stream()
                .collect(CustomCollectors.toSortedMap(Conductor::getId, Conductor::getId));
    }

}
