package com.example.ws.rest;

import com.example.exception.BusinessException;
import com.example.repository.domain.Alumno;
import com.example.response.ErrorResponse;
import com.example.service.AlumnoService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import static org.junit.jupiter.api.Assertions.assertNotNull;

@ExtendWith(MockitoExtension.class)
class RestTest {

  @Mock
  private AlumnoService service;

  @InjectMocks
  private Rest rest;

  @Test
  void grabarAlumno_ok() {
    Alumno alumno = new Alumno(null, "Martin", "Cajo", "ACTIVO", "30");
    Mockito.when(service.grabarAlumno(alumno))
        .thenReturn(Mono.empty());

    StepVerifier.create(rest.grabaralumno(alumno))
        .expectNextMatches(response -> response.getStatusCode().is2xxSuccessful())
        .verifyComplete();
  }

  @Test
  void grabarAlumno_businessException() {
    Alumno alumno = new Alumno(null, "Martin", "Cajo", "ACTIVO", "30");
    String codigoError = "422.000.001";
    String mensajeError = "Error de validacion simulado";

    Mockito.when(service.grabarAlumno(alumno))
        .thenReturn(Mono.error(new BusinessException(codigoError, mensajeError)));

    StepVerifier.create(rest.grabaralumno(alumno))
        .expectNextMatches(response -> {
          boolean statusOk = response.getStatusCode() == HttpStatus.UNPROCESSABLE_ENTITY;
          
          ErrorResponse body = (ErrorResponse) response.getBody();
          assertNotNull(body);
          boolean codigoOk = body.getCodigo().equals(codigoError);
          boolean mensajeOk = body.getMensaje().equals(mensajeError);

          return statusOk && codigoOk && mensajeOk;
        })
        .verifyComplete();
  }

  @Test
  void obtenerAlumnoActivos_ok() {
    Alumno alumno = new Alumno(null, "Martin", "Cajo", "ACTIVO", "30");
    Mockito.when(service.obtenerAlumnosActivos())
        .thenReturn(Flux.just(alumno));

    StepVerifier.create(rest.obteneralumnosactivos())
        .expectNext(alumno)
        .verifyComplete();
  }

  @Test
  void obteneresAlumno_ok() {
    Alumno alumno = new Alumno(null, "Martin", "Cajo", "ACTIVO", "30");
    Mockito.when(service.obtenerAllAlumnos())
        .thenReturn(Flux.just(alumno));

    StepVerifier.create(rest.obteneralumnos())
        .expectNext(alumno)
        .verifyComplete();
  }
}
