package com.example.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Getter;
import lombok.Setter;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Getter
@Setter
public class ErrorResponse {
  private String codigo;
  private String mensaje;

  public ErrorResponse(String codigo, String mensaje) {
    this.codigo = codigo;
    this.mensaje = mensaje;
  }
}
