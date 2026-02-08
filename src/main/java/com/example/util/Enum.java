package com.example.util;

public enum Enum {
  ERROR_422000001("422000001", "Campos Vacios o nulos"),
  ERROR_422000002("422000002", "Longitud Maxima del campo nombre 255"),
  ERROR_422000003("422000003", "Longitud Maxima del campo apellido 255"),
  ERROR_422000004("422000004", "Longitud Maxima del campo estado 1"),
  ERROR_422000005("422000005", "No se pudo hacer la grabación, el documento ya existe en la colección"),
  ERROR_422000006("422000006", "Estado Invalido"),
  ERROR_422000007("422000007", "El campo edad es solo numérico"),
  ;

  private final String codigo;
  private final String mensaje;

  Enum(String codigo, String mensaje) {
    this.codigo = codigo;
    this.mensaje = mensaje;
  }

  public String getCodigo() {
    return codigo;
  }

  public String getMensaje() {
    return mensaje;
  }
}
