package com.example.repository.repository;

import com.example.repository.domain.Alumno;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;

@Repository
public interface AlumnoRepository extends ReactiveCrudRepository<Alumno, String> {

    Flux<Alumno> findByEstadoIgnoreCase(String estado);

}
