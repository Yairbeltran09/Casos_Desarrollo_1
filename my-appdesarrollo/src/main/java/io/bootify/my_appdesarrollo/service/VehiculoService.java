package io.bootify.my_appdesarrollo.service;

import io.bootify.my_appdesarrollo.domain.Conductor;
import io.bootify.my_appdesarrollo.domain.Vehiculo;
import io.bootify.my_appdesarrollo.events.BeforeDeleteConductor;
import io.bootify.my_appdesarrollo.model.VehiculoDTO;
import io.bootify.my_appdesarrollo.repos.ConductorRepository;
import io.bootify.my_appdesarrollo.repos.VehiculoRepository;
import io.bootify.my_appdesarrollo.util.NotFoundException;
import io.bootify.my_appdesarrollo.util.ReferencedException;
import java.util.List;
import org.springframework.context.event.EventListener;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;


@Service
public class VehiculoService {

    private final VehiculoRepository vehiculoRepository;
    private final ConductorRepository conductorRepository;

    public VehiculoService(final VehiculoRepository vehiculoRepository,
            final ConductorRepository conductorRepository) {
        this.vehiculoRepository = vehiculoRepository;
        this.conductorRepository = conductorRepository;
    }

    public List<VehiculoDTO> findAll() {
        final List<Vehiculo> vehiculoes = vehiculoRepository.findAll(Sort.by("id"));
        return vehiculoes.stream()
                .map(vehiculo -> mapToDTO(vehiculo, new VehiculoDTO()))
                .toList();
    }

    public VehiculoDTO get(final Long id) {
        return vehiculoRepository.findById(id)
                .map(vehiculo -> mapToDTO(vehiculo, new VehiculoDTO()))
                .orElseThrow(NotFoundException::new);
    }

    
    public VehiculoDTO getByPlaca(final String placa) {
        return vehiculoRepository.findByPlaca(placa)
                .map(vehiculo -> mapToDTO(vehiculo, new VehiculoDTO()))
                .orElseThrow(() -> new NotFoundException("Vehiculo con placa " + placa + " no encontrado"));
    }

    public Long create(final VehiculoDTO vehiculoDTO) {
        final Vehiculo vehiculo = new Vehiculo();
        mapToEntity(vehiculoDTO, vehiculo);
        return vehiculoRepository.save(vehiculo).getId();
    }

    public void update(final Long id, final VehiculoDTO vehiculoDTO) {
        final Vehiculo vehiculo = vehiculoRepository.findById(id)
                .orElseThrow(NotFoundException::new);
        mapToEntity(vehiculoDTO, vehiculo);
        vehiculoRepository.save(vehiculo);
    }

    public void delete(final Long id) {
        final Vehiculo vehiculo = vehiculoRepository.findById(id)
                .orElseThrow(NotFoundException::new);
        vehiculoRepository.delete(vehiculo);
    }

    private VehiculoDTO mapToDTO(final Vehiculo vehiculo, final VehiculoDTO vehiculoDTO) {
        vehiculoDTO.setId(vehiculo.getId());
        vehiculoDTO.setPlaca(vehiculo.getPlaca());
        vehiculoDTO.setConductor(vehiculo.getConductor() == null ? null : vehiculo.getConductor().getId());
        return vehiculoDTO;
    }

    private Vehiculo mapToEntity(final VehiculoDTO vehiculoDTO, final Vehiculo vehiculo) {
        vehiculo.setPlaca(vehiculoDTO.getPlaca());
        final Conductor conductor = vehiculoDTO.getConductor() == null ? null : conductorRepository.findById(vehiculoDTO.getConductor())
                .orElseThrow(() -> new NotFoundException("conductor not found"));
        vehiculo.setConductor(conductor);
        return vehiculo;
    }

    @EventListener(BeforeDeleteConductor.class)
    public void on(final BeforeDeleteConductor event) {
        final ReferencedException referencedException = new ReferencedException();
        final Vehiculo conductorVehiculo = vehiculoRepository.findFirstByConductorId(event.getId());
        if (conductorVehiculo != null) {
            referencedException.setKey("conductor.vehiculo.conductor.referenced");
            referencedException.addParam(conductorVehiculo.getId());
            throw referencedException;
        }
    }

}