package com.example.service.impl;

import com.example.exception.BusinessException;
import com.example.repository.domain.Alumno;
import com.example.repository.repository.AlumnoRepository;
import com.example.service.AlumnoService;
import org.slf4j.Logger;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;


import static com.example.util.Constantes.ACTIVO;
import static com.example.util.Enum.ERROR_422000005;
import static com.example.util.Validacion.validarAlumno;
import static org.slf4j.LoggerFactory.getLogger;

@Service
public class AlumnoServiceImpl implements AlumnoService {

  private static final Logger LOGGER = getLogger(AlumnoServiceImpl.class);

  private final AlumnoRepository repository;

  public AlumnoServiceImpl(AlumnoRepository repository) {
    this.repository = repository;
  }

  @Override
  public Mono<Void> grabarAlumno(Alumno e) {
    return validarAlumno(e)
        .then(homogenizarEstado(e))
        .flatMap(repository::save)
        .doOnSuccess(r -> LOGGER.info("Se almaceno de alumno {} {} correctamente", e.getNombre(), e.getApellido()))
        .onErrorResume(DuplicateKeyException.class, ex -> Mono.error(new BusinessException(ERROR_422000005.getCodigo(), ERROR_422000005.getMensaje())))
        .onErrorResume(DataIntegrityViolationException.class, ex -> Mono.error(new BusinessException(ERROR_422000005.getCodigo(), ERROR_422000005.getMensaje())))
        .then();
  }

  @Override
  public Flux<Alumno> obtenerAlumnosActivos() {
    return repository.findByEstadoIgnoreCase(ACTIVO)
        .doOnNext(r -> LOGGER.info("Todos los Alumnos Activos"));
  }

  @Override
  public Flux<Alumno> obtenerAllAlumnos() {
    return repository.findAll()
        .doOnNext(r -> LOGGER.info("Todos los Alumnos"));
  }

  private Mono<Alumno> homogenizarEstado(Alumno alumno) {
    String estado = alumno.getEstado();
    if (estado != null && !estado.isEmpty()) {
      String estadoFormateado = estado.substring(0, 1).toUpperCase() + estado.substring(1).toLowerCase();
      alumno.setEstado(estadoFormateado);
    }
    return Mono.just(alumno);
  }
}
