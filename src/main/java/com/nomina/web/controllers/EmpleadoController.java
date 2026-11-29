package com.nomina.web.controllers;

import com.nomina.business.entities.Empleado;
import com.nomina.business.services.EmpleadoManager;
import com.nomina.excepciones.DatosNoCorrectosException;
import java.util.List;
import javax.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/empleados")
public class EmpleadoController {

    private final EmpleadoManager empleadoManager;

    @Autowired
    public EmpleadoController(EmpleadoManager empleadoManager) {
        this.empleadoManager = empleadoManager;
    }

    @GetMapping({"", "/listar"})
    public String listar(Model model) {
        List<Empleado> lista = empleadoManager.obtenerTodos();
        model.addAttribute("empleados", lista);
        return "listar";
    }

    @GetMapping("/nuevo")
    public String mostrarFormularioCrear(Model model) {
        model.addAttribute("empleado", new Empleado());
        return "crear";
    }

    @PostMapping("/insertar")
    public String insertar(@Valid @ModelAttribute("empleado") Empleado empleado,
                           BindingResult result,
                           @RequestParam(value = "anyos_trabajados", required = false) Integer anyosParam,
                           Model model) {
        if (anyosParam != null) {
            try {
                empleado.setAnyosTrabajados(anyosParam);
            } catch (DatosNoCorrectosException ex) {
                model.addAttribute("error", ex.getMessage());
                return "crear";
            }
        }
        if (result.hasErrors()) {
            return "crear";
        }
        try {
            if (empleado.getCategoria() < 1 || empleado.getCategoria() > 10) {
                throw new DatosNoCorrectosException("La categoría debe estar entre 1 y 10.");
            }
            if (empleado.getAnyosTrabajados() < 0) {
                throw new DatosNoCorrectosException("Los años trabajados no pueden ser negativos.");
            }
            empleadoManager.guardar(empleado);
            return "redirect:/empleados/listar";
        } catch (DatosNoCorrectosException e) {
            model.addAttribute("error", "Error en los datos introducidos: " + e.getMessage());
            return "crear";
        }
    }

    @GetMapping("/editar")
    public String mostrarFormularioEditar(@RequestParam("dni") String dni, Model model) {
        Empleado emp = empleadoManager.obtenerPorDni(dni);
        model.addAttribute("empleado", emp != null ? emp : new Empleado());
        return "editar";
    }

    @PostMapping("/actualizar")
    public String actualizar(@Valid @ModelAttribute("empleado") Empleado empleado,
                             BindingResult result,
                             @RequestParam(value = "anyos_trabajados", required = false) Integer anyosParam,
                             Model model) {
        if (anyosParam != null) {
            try {
                empleado.setAnyosTrabajados(anyosParam);
            } catch (DatosNoCorrectosException ex) {
                model.addAttribute("error", ex.getMessage());
                return "editar";
            }
        }
        if (result.hasErrors()) {
            return "editar";
        }
        try {
            if (empleado.getCategoria() < 1 || empleado.getCategoria() > 10) {
                throw new DatosNoCorrectosException("La categoría debe estar entre 1 y 10.");
            }
            if (empleado.getAnyosTrabajados() < 0) {
                throw new DatosNoCorrectosException("Los años trabajados no pueden ser negativos.");
            }
            empleadoManager.actualizar(empleado);
            return "redirect:/empleados/listar";
        } catch (DatosNoCorrectosException e) {
            model.addAttribute("error", "Error al actualizar: " + e.getMessage());
            return "editar";
        }
    }

    @GetMapping("/eliminar")
    public String eliminar(@RequestParam("dni") String dni) {
        empleadoManager.eliminar(dni);
        return "redirect:/empleados/listar";
    }

    @GetMapping("/buscarSalario")
    public String mostrarFormularioSalario() {
        return "buscarSalario";
    }

    @GetMapping("/verSalario")
    public String verSalario(@RequestParam("dni") String dni, Model model) {
        Empleado emp = empleadoManager.obtenerPorDni(dni);
        model.addAttribute("empleado", emp);
        if (emp != null) {
            model.addAttribute("sueldoTotal", empleadoManager.calcularSalarioPorDni(dni));
        }
        return "verSalario";
    }

    @GetMapping("/busquedaAvanzada")
    public String mostrarBusquedaAvanzada() {
        return "buscarModificar";
    }

    @GetMapping("/resultadoBusqueda")
    public String resultadoBusqueda(@RequestParam("criterio") String criterio, Model model) {
        List<Empleado> listaResultados = empleadoManager.buscarPorCriterio(criterio);
        model.addAttribute("empleadosEncontrados", listaResultados);
        return "resultadoBusqueda";
    }
}
