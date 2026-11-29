package com.nomina.business.services;

import com.nomina.business.entities.Empleado;
import java.util.List;

public interface EmpleadoManager {

    List<Empleado> obtenerTodos();

    Empleado obtenerPorDni(String dni);

    void guardar(Empleado empleado);

    void actualizar(Empleado empleado);

    void eliminar(String dni);

    List<Empleado> buscarPorCriterio(String criterio);

    int calcularSalarioPorDni(String dni);
}
