package com.example.service.impl;


import com.example.exception.BusinessException;
import com.example.repository.domain.Alumno;
import com.example.repository.repository.AlumnoRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.dao.DuplicateKeyException;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import static com.example.util.Constantes.ACTIVO;
import static org.mockito.ArgumentMatchers.eq;

@ExtendWith(MockitoExtension.class)
class AlumnoServiceImplTest {

  @Mock
  private AlumnoRepository repository;

  @InjectMocks
  private AlumnoServiceImpl service;

  @Test
  void grabarAlumno_ok() {

    Alumno e = new Alumno(null, "Martin", "Cajo", "ACTIVO", "30");

    Mockito.when(repository.save(Mockito.any()))
        .thenReturn(Mono.just(e));

    StepVerifier.create(service.grabarAlumno(e))
        .verifyComplete();
  }

  @Test
  void grabarAlumno_validacionError() {

    Alumno e = new Alumno(null, "", "Cajo", "ACTIVO", "30");

    StepVerifier.create(service.grabarAlumno(e))
        .expectError(BusinessException.class)
        .verify();

    Mockito.verify(repository, Mockito.never()).save(Mockito.any());
  }

  @Test
  void grabarAlumno_validacionErrorAPE() {

    Alumno e = new Alumno(null, "Cajo", "", "ACTIVO", "30");

    StepVerifier.create(service.grabarAlumno(e))
        .expectError(BusinessException.class)
        .verify();

    Mockito.verify(repository, Mockito.never()).save(Mockito.any());
  }


  @Test
  void grabarAlumno_validacionErrorEstado() {

    Alumno e = new Alumno(null, "Cajo", "Cajo", "X", "30");

    StepVerifier.create(service.grabarAlumno(e))
        .expectError(BusinessException.class)
        .verify();

    Mockito.verify(repository, Mockito.never()).save(Mockito.any());
  }


  @Test
  void grabarAlumno_duplicateKey() {

    Alumno e = new Alumno(null, "Martin", "Cajo", "ACTIVO", "30");

    Mockito.when(repository.save(Mockito.any()))
        .thenReturn(Mono.error(new DuplicateKeyException("duplicado")));

    StepVerifier.create(service.grabarAlumno(e))
        .expectError(BusinessException.class)
        .verify();
  }

  @Test
  void grabarAlumno_dataIntegrity() {

    Alumno e = new Alumno(null, "Martin", "Cajo", "ACTIVO", "30");

    Mockito.when(repository.save(Mockito.any()))
        .thenReturn(Mono.error(new DataIntegrityViolationException("error")));

    StepVerifier.create(service.grabarAlumno(e))
        .expectError(BusinessException.class)
        .verify();
  }

  @Test
  void obtenerAlumnosActivos_ok() {

    Alumno e = new Alumno(null, "Martin", "Cajo", "ACTIVO", "30");

    Mockito.when(repository.findByEstadoIgnoreCase(eq(ACTIVO)))
        .thenReturn(Flux.just(e));

    StepVerifier.create(service.obtenerAlumnosActivos())
        .expectNext(e)
        .verifyComplete();
  }

  @Test
  void obtenerAllAlumnos_ok() {

    Alumno e = new Alumno(null, "Martin", "Cajo", "ACTIVO", "30");

    Mockito.when(repository.findAll())
        .thenReturn(Flux.just(e));

    StepVerifier.create(service.obtenerAllAlumnos())
        .expectNext(e)
        .verifyComplete();
  }
}
