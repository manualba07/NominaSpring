package com.nomina.web.controllers;

import static org.junit.Assert.*;
import com.nomina.business.NominaBusinessConfig;
import com.nomina.web.NominaWebConfig;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.context.web.WebAppConfiguration;
import org.springframework.ui.ExtendedModelMap;
import org.springframework.ui.Model;

@RunWith(SpringRunner.class)
@ContextConfiguration(classes = {NominaBusinessConfig.class, NominaWebConfig.class})
@WebAppConfiguration
public class EmpleadoControllerTests {

    @Autowired
    private EmpleadoController controller;

    @Test
    public void testMostrarFormularioCrear() {
        Model model = new ExtendedModelMap();
        String view = controller.mostrarFormularioCrear(model);
        assertEquals("crear", view);
        assertNotNull(model.getAttribute("empleado"));
    }
}
