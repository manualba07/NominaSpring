package com.nomina.business.services;

import com.nomina.business.entities.Empleado;
import com.nomina.business.repositories.EmpleadoRepository;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class JPAEmpleadoManager implements EmpleadoManager {

    private final EmpleadoRepository empleadoRepository;
    private final NominaService nominaService;

    @Autowired
    public JPAEmpleadoManager(EmpleadoRepository empleadoRepository, NominaService nominaService) {
        this.empleadoRepository = empleadoRepository;
        this.nominaService = nominaService;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Empleado> obtenerTodos() {
        List<Empleado> lista = new ArrayList<>();
        empleadoRepository.findAll().forEach(lista::add);
        return lista;
    }

    @Override
    @Transactional(readOnly = true)
    public Empleado obtenerPorDni(String dni) {
        if (dni == null || dni.trim().isEmpty()) {
            return null;
        }
        return empleadoRepository.findById(dni.trim()).orElse(null);
    }

    @Override
    public void guardar(Empleado empleado) {
        empleado.setDni(empleado.getDni().trim());
        empleado.setNombre(empleado.getNombre().trim());
        empleado.setSexo(Character.toUpperCase(empleado.getSexo()));
        empleadoRepository.save(empleado);
    }

    @Override
    public void actualizar(Empleado empleado) {
        empleado.setDni(empleado.getDni().trim());
        empleado.setNombre(empleado.getNombre().trim());
        empleado.setSexo(Character.toUpperCase(empleado.getSexo()));
        empleadoRepository.save(empleado);
    }

    @Override
    public void eliminar(String dni) {
        if (dni != null && !dni.trim().isEmpty()) {
            empleadoRepository.deleteById(dni.trim());
        }
    }

    @Override
    @Transactional(readOnly = true)
    public List<Empleado> buscarPorCriterio(String criterio) {
        if (criterio == null || criterio.trim().isEmpty()) {
            return obtenerTodos();
        }
        String texto = criterio.trim();
        return empleadoRepository.findByNombreContainingIgnoreCaseOrDniContainingIgnoreCase(texto, texto);
    }

    @Override
    @Transactional(readOnly = true)
    public int calcularSalarioPorDni(String dni) {
        Empleado emp = obtenerPorDni(dni);
        return nominaService.calcularSueldo(emp);
    }
}
