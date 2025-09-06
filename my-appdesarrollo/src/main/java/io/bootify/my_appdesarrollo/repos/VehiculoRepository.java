package io.bootify.my_appdesarrollo.repos;

import io.bootify.my_appdesarrollo.domain.Vehiculo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface VehiculoRepository extends JpaRepository<Vehiculo, Long> {

    
    Vehiculo findFirstByConductorId(Long id);

    
    Optional<Vehiculo> findByPlaca(String placa);
}
