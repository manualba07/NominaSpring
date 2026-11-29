package com.nomina.business.repositories;

import com.nomina.business.entities.Empleado;
import java.util.List;
import org.springframework.data.repository.CrudRepository;

public interface EmpleadoRepository extends CrudRepository<Empleado, String> {

    List<Empleado> findByNombreContainingIgnoreCaseOrDniContainingIgnoreCase(String nombre, String dni);
}
