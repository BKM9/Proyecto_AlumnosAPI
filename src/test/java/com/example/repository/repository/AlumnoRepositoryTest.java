package com.example.repository.repository;

import com.example.main.ProjectDigitalFactoryApplication;
import com.example.repository.domain.Alumno;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.data.r2dbc.DataR2dbcTest;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.r2dbc.core.R2dbcEntityTemplate;
import org.springframework.test.context.ContextConfiguration;
import reactor.test.StepVerifier;

import static com.example.util.Constantes.ACTIVO;
import static com.example.util.Constantes.INACTIVO;

@DataR2dbcTest
@ContextConfiguration(classes = ProjectDigitalFactoryApplication.class)
class AlumnoRepositoryTest {

  @Autowired
  private AlumnoRepository repository;

  @Autowired
  private R2dbcEntityTemplate entityTemplate;

  @BeforeEach
  void setUp() {
    entityTemplate.getDatabaseClient().sql("DELETE FROM alumno").fetch().rowsUpdated().block();
  }

  @Test
  void findByEstado_ok() {
    Alumno alumnoActivo = new Alumno("1", "Martin", "Cajo", ACTIVO, "30");
    Alumno alumnoInactivo = new Alumno("2", "Juan", "Perez", INACTIVO, "25");

    entityTemplate.insert(alumnoActivo).block();
    entityTemplate.insert(alumnoInactivo).block();

    StepVerifier.create(repository.findByEstadoIgnoreCase(ACTIVO))
        .expectNextMatches(alumno -> alumno.getEstado().equals(ACTIVO))
        .verifyComplete();
  }

  @Test
  void save_duplicateIdError() {
    Alumno alumno1 = new Alumno("1", "Martin", "Cajo", ACTIVO, "30");
    entityTemplate.insert(alumno1).block();

    Alumno alumno2 = new Alumno("1", "Juan", "Perez", ACTIVO, "25");

    StepVerifier.create(repository.save(alumno2))
        .expectError(DataIntegrityViolationException.class)
        .verify();
  }
}
