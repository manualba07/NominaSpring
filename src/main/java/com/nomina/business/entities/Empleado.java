package com.nomina.business.entities;

import com.nomina.excepciones.DatosNoCorrectosException;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;

@Entity
@Table(name = "empleados")
public class Empleado extends Persona {

    @Id
    @NotBlank(message = "El DNI es obligatorio")
    @Column(name = "dni", length = 20, nullable = false)
    private String dni;

    @Column(name = "nombre", nullable = false)
    private String nombre;

    @Column(name = "sexo", nullable = false)
    private char sexo;

    @Min(value = 1, message = "La categoría debe estar entre 1 y 10")
    @Max(value = 10, message = "La categoría debe estar entre 1 y 10")
    @Column(name = "categoria", nullable = false)
    private int categoria;

    @Min(value = 0, message = "Los años trabajados no pueden ser negativos")
    @Column(name = "anyos_Trabajados", nullable = false)
    public int anyos_Trabajados;

    public Empleado() {
        super();
    }

    public Empleado(String nombre, String dni, char sexo) throws DatosNoCorrectosException {
        super(nombre, dni, sexo);
        this.nombre = nombre;
        this.dni = dni;
        this.sexo = sexo;
    }

    public Empleado(String nombre, String dni, char sexo, int categoria, int anyos_Trabajados) throws DatosNoCorrectosException {
        super(nombre, dni, sexo);
        this.nombre = nombre;
        this.dni = dni;
        this.sexo = sexo;
        if (categoria < 1 || categoria > 10) {
            throw new DatosNoCorrectosException("La categoría debe estar entre 1 y 10.");
        }
        if (anyos_Trabajados < 0) {
            throw new DatosNoCorrectosException("Los años trabajados no pueden ser negativos.");
        }
        this.categoria = categoria;
        this.anyos_Trabajados = anyos_Trabajados;
    }

    @Override
    public String getDni() {
        return this.dni;
    }

    @Override
    public void setDni(String dni) {
        this.dni = dni;
        super.setDni(dni);
    }

    @Override
    public String getNombre() {
        return this.nombre;
    }

    @Override
    public void setNombre(String nombre) {
        this.nombre = nombre;
        super.setNombre(nombre);
    }

    @Override
    public char getSexo() {
        return this.sexo;
    }

    @Override
    public void setSexo(char sexo) {
        this.sexo = sexo;
        super.setSexo(sexo);
    }

    public void setCategoria(int categoria) throws DatosNoCorrectosException {
        if (categoria < 1 || categoria > 10) {
            throw new DatosNoCorrectosException("La categoría debe estar entre 1 y 10.");
        }
        this.categoria = categoria;
    }

    public int getCategoria() {
        return categoria;
    }

    public int getAñosTrabajados() {
        return anyos_Trabajados;
    }

    public int getAnyosTrabajados() {
        return anyos_Trabajados;
    }

    public void setAnyosTrabajados(int anyos_Trabajados) {
        if (anyos_Trabajados < 0) {
            throw new DatosNoCorrectosException("Los años trabajados no pueden ser negativos.");
        }
        this.anyos_Trabajados = anyos_Trabajados;
    }

    public void setanyos_Trabajados(int anyos_Trabajados) {
        setAnyosTrabajados(anyos_Trabajados);
    }

    public void incrAnyo() {
        anyos_Trabajados++;
    }

    public void imprime(String dni, String nombre, char sexo, int categoria, int anyos_Trabajados) {
        System.out.println(dni + " " + nombre + " " + sexo + " Años trabajados:" + anyos_Trabajados + " Categoria:" + categoria);
    }
}
