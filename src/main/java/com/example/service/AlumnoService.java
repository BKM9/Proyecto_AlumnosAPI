package com.example.service;

import com.example.repository.domain.Alumno;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface AlumnoService {

  Mono<Void> grabarAlumno(Alumno e);

  Flux<Alumno> obtenerAlumnosActivos();

  Flux<Alumno> obtenerAllAlumnos();
}
