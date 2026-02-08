package com.example.util;

import com.example.exception.BusinessException;
import com.example.repository.domain.Alumno;
import org.junit.jupiter.api.Test;
import reactor.test.StepVerifier;

import static com.example.util.Enum.ERROR_422000001;
import static com.example.util.Enum.ERROR_422000002;
import static com.example.util.Enum.ERROR_422000003;
import static com.example.util.Enum.ERROR_422000004;
import static com.example.util.Enum.ERROR_422000006;
import static com.example.util.Enum.ERROR_422000007;
import static org.junit.jupiter.api.Assertions.assertEquals;

class ValidacionTest {

  @Test
  void validarAlumno_ok() {
    Alumno alumno = new Alumno(null, "Martin", "Cajo", "ACTIVO", "30");
    StepVerifier.create(Validacion.validarAlumno(alumno))
        .verifyComplete();
  }

  @Test
  void validarAlumno_camposVacios() {
    Alumno alumno = new Alumno(null, "", "", "", "");
    StepVerifier.create(Validacion.validarAlumno(alumno))
        .expectErrorMatches(throwable -> {
          if (throwable instanceof BusinessException ex) {
            assertEquals(ERROR_422000001.getCodigo(), ex.getCodigo());
            return true;
          }
          return false;
        })
        .verify();
  }

  @Test
  void validarAlumno_nombreLargo() {
    String longString = "a".repeat(256);
    Alumno alumno = new Alumno(null, longString, "Cajo", "ACTIVO", "30");
    StepVerifier.create(Validacion.validarAlumno(alumno))
        .expectErrorMatches(throwable -> {
          if (throwable instanceof BusinessException ex) {
            assertEquals(ERROR_422000002.getCodigo(), ex.getCodigo());
            return true;
          }
          return false;
        })
        .verify();
  }

  @Test
  void validarAlumno_apellidoLargo() {
    String longString = "a".repeat(256);
    Alumno alumno = new Alumno(null, "Martin", longString, "ACTIVO", "30");
    StepVerifier.create(Validacion.validarAlumno(alumno))
        .expectErrorMatches(throwable -> {
          if (throwable instanceof BusinessException ex) {
            assertEquals(ERROR_422000003.getCodigo(), ex.getCodigo());
            return true;
          }
          return false;
        })
        .verify();
  }

  @Test
  void validarAlumno_estadoLargo() {
    Alumno alumno = new Alumno(null, "Martin", "Cajo", "ESTADOLARGO", "30");
    StepVerifier.create(Validacion.validarAlumno(alumno))
        .expectErrorMatches(throwable -> {
          if (throwable instanceof BusinessException ex) {
            assertEquals(ERROR_422000004.getCodigo(), ex.getCodigo());
            return true;
          }
          return false;
        })
        .verify();
  }

  @Test
  void validarAlumno_estadoInvalido() {
    Alumno alumno = new Alumno(null, "Martin", "Cajo", "INVALIDO", "30");
    StepVerifier.create(Validacion.validarAlumno(alumno))
        .expectErrorMatches(throwable -> {
          if (throwable instanceof BusinessException ex) {
            assertEquals(ERROR_422000006.getCodigo(), ex.getCodigo());
            return true;
          }
          return false;
        })
        .verify();
  }

  @Test
  void validarAlumno_edadNoNumerica() {
    Alumno alumno = new Alumno(null, "Martin", "Cajo", "ACTIVO", "30a");
    StepVerifier.create(Validacion.validarAlumno(alumno))
        .expectErrorMatches(throwable -> {
          if (throwable instanceof BusinessException ex) {
            assertEquals(ERROR_422000007.getCodigo(), ex.getCodigo());
            return true;
          }
          return false;
        })
        .verify();
  }
}
