package com.example.ws.rest;

import com.example.exception.BusinessException;
import com.example.repository.domain.Alumno;
import com.example.response.ErrorResponse;
import com.example.service.AlumnoService;
import org.slf4j.Logger;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import static org.slf4j.LoggerFactory.getLogger;

@RestController
@RequestMapping(value = "alumno/")
public class Rest {

  private static final Logger LOGGER = getLogger(Rest.class);

  private final AlumnoService service;

  public Rest(AlumnoService service) {
    this.service = service;
  }

  @PostMapping("grabar")
  public Mono<ResponseEntity<Object>> grabaralumno(@RequestBody Alumno requestAlumno) {
    LOGGER.info("Inicio - API Grabar Alumno");
    return service.grabarAlumno(requestAlumno)
        .then(Mono.just(ResponseEntity.ok().build()))
        .onErrorResume(BusinessException.class, ex -> {
          LOGGER.error("Error controlado: {}", ex.getMensaje());
          return Mono.just(ResponseEntity.unprocessableEntity()
              .body(new ErrorResponse(ex.getCodigo(), ex.getMensaje())));
        })
        .doOnSuccess(r -> LOGGER.info("Fin - API Grabar Alumno"));
  }

  @GetMapping("obteneractivos")
  public Flux<Alumno> obteneralumnosactivos() {
    LOGGER.info("Inicio - API Obtener Alumnos Activos");
    return service.obtenerAlumnosActivos()
        .doOnComplete(() -> LOGGER.info("Fin - API Obtener Alumnos Activos"));
  }

  @GetMapping("obtener")
  public Flux<Alumno> obteneralumnos() {
    LOGGER.info("Inicio - API Obtener todos los Alumnos");
    return service.obtenerAllAlumnos()
        .doOnComplete(() -> LOGGER.info("Fin - API Obtener todos los Alumnos"));
  }

}
