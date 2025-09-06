package io.bootify.my_appdesarrollo.repos;

import io.bootify.my_appdesarrollo.domain.Conductor;
import org.springframework.data.jpa.repository.JpaRepository;


public interface ConductorRepository extends JpaRepository<Conductor, Long> {
}
