package com.nomina.business.entities;

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;

public class EmpleadoTests {

    private Empleado empleado;

    @Before
    public void setUp() {
        empleado = new Empleado();
    }

    @Test
    public void testSetAndGetNombreYCategoria() {
        empleado.setNombre("Ana");
        empleado.setCategoria(3);
        empleado.setAnyosTrabajados(4);
        assertEquals("Ana", empleado.getNombre());
        assertEquals(3, empleado.getCategoria());
        assertEquals(4, empleado.getAnyosTrabajados());
    }
}
