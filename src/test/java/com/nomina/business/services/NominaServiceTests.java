package com.nomina.business.services;

import static org.junit.Assert.*;
import com.nomina.business.entities.Empleado;
import org.junit.Test;

public class NominaServiceTests {

    @Test
    public void testCalcularSueldo() {
        NominaService service = new NominaService();
        Empleado emp = new Empleado("Manu", "12345678A", 'H', 1, 2);
        assertEquals(60000, service.calcularSueldo(emp));
    }
}
