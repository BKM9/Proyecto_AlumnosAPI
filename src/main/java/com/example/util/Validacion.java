package com.example.util;

import com.example.exception.BusinessException;
import com.example.repository.domain.Alumno;
import org.slf4j.Logger;
import reactor.core.publisher.Mono;

import static com.example.util.Constantes.ESTADOS_PERMITIDOS;
import static com.example.util.Constantes.LOG_ERROR;
import static com.example.util.Enum.ERROR_422000001;
import static com.example.util.Enum.ERROR_422000002;
import static com.example.util.Enum.ERROR_422000003;
import static com.example.util.Enum.ERROR_422000004;
import static com.example.util.Enum.ERROR_422000006;
import static com.example.util.Enum.ERROR_422000007;
import static com.example.util.Util.isEmpty;
import static org.slf4j.LoggerFactory.getLogger;

public class Validacion {

  private static final Logger LOGGER = getLogger(Validacion.class);

  public static Mono<Void> validarAlumno(Alumno e) {
    LOGGER.info("Iniciando validacion de Alumnos");
    return validarVacios(e)
        .doOnSuccess(c -> LOGGER.info("Validacion existosa de Alumnos"));
  }


  public static Mono<Void> validarVacios(Alumno datos) {

    if (isEmpty(datos.getNombre()) ||
        isEmpty(datos.getApellido()) ||
        isEmpty(datos.getEstado()) ||
        isEmpty(datos.getEdad())) {
      LOGGER.error(LOG_ERROR, ERROR_422000001.getMensaje());
      return Mono.error(new BusinessException(
          ERROR_422000001.getCodigo(),
          ERROR_422000001.getMensaje()
              ));
    }

    if (datos.getNombre().length() > 255) {
      LOGGER.error(LOG_ERROR, ERROR_422000002.getMensaje());
      return Mono.error(new BusinessException(
          ERROR_422000002.getCodigo(),
          ERROR_422000002.getMensaje()
      ));
    }

    if (datos.getApellido().length() > 255) {
      LOGGER.error(LOG_ERROR, ERROR_422000003.getMensaje());
      return Mono.error(new BusinessException(
          ERROR_422000003.getCodigo(),
          ERROR_422000003.getMensaje()
      ));
    }

    if (datos.getEstado().length() > 8) {
      LOGGER.error(LOG_ERROR, ERROR_422000004.getMensaje());
      return Mono.error(new BusinessException(
          ERROR_422000004.getCodigo(),
          ERROR_422000004.getMensaje()
      ));
    }

    if (ESTADOS_PERMITIDOS.stream().noneMatch(e -> e.equalsIgnoreCase(datos.getEstado()))) {
      LOGGER.error(LOG_ERROR, ERROR_422000006.getMensaje());
      return Mono.error(new BusinessException(
          ERROR_422000006.getCodigo(),
          ERROR_422000006.getMensaje()
      ));
    }

    if (!datos.getEdad().matches("\\d+")) {
      LOGGER.error(LOG_ERROR, ERROR_422000007.getMensaje());
      return Mono.error(new BusinessException(
          ERROR_422000007.getCodigo(),
          ERROR_422000007.getMensaje()
      ));
    }

    return Mono.empty();
  }
}
