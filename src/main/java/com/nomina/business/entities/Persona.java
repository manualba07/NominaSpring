package com.nomina.business.entities;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

public class Persona {

    @NotBlank(message = "El nombre es obligatorio")
    public String nombre;

    public String dni;

    @NotNull(message = "El sexo es obligatorio")
    public char sexo;

    public Persona() {
    }

    public Persona(String nombre, String dni, char sexo) {
        this.nombre = nombre;
        this.dni = dni;
        this.sexo = sexo;
    }

    public Persona(String nombre, char sexo) {
        this.nombre = nombre;
        this.sexo = sexo;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public char getSexo() {
        return sexo;
    }

    public void setSexo(char sexo) {
        this.sexo = sexo;
    }

    public void imprime(String dni, String nombre) {
        System.out.println(dni + "  " + nombre);
    }
}
