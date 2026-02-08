package com.example.repository.domain;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.domain.Persistable;
import org.springframework.data.relational.core.mapping.Table;

@Table("alumno")
@Getter
@Setter
public class Alumno implements Persistable<String> {

  @Id
  private String id;
  private String nombre;
  private String apellido;
  private String estado;
  private String edad;

  public Alumno() {
  }

  @Override
  public String getId() {
    return id;
  }

  @Override
  public boolean isNew() {
    return true;
  }

  public Alumno(String id, String nombre, String apellido, String estado, String edad) {
    this.id = id;
    this.nombre = nombre;
    this.apellido = apellido;
    this.estado = estado;
    this.edad = edad;
  }

  @Override
  public String toString() {
    return "Alumno{" +
        "id='" + id + '\'' +
        ", nombre='" + nombre + '\'' +
        ", apellido='" + apellido + '\'' +
        ", estado='" + estado + '\'' +
        ", edad='" + edad + '\'' +
        '}';
  }
}
