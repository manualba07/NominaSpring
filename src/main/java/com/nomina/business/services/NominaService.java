package com.nomina.business.services;

import com.nomina.business.entities.Empleado;
import org.springframework.stereotype.Component;

@Component
public class NominaService {

    private static final int[] SUELDO_BASE = {
        50000, 70000, 90000, 110000, 130000,
        150000, 170000, 190000, 210000, 230000
    };

    public int calcularSueldo(Empleado e) {
        if (e == null) {
            return 0;
        }
        int indice = e.getCategoria() - 1;
        if (indice < 0 || indice >= SUELDO_BASE.length) {
            indice = 0;
        }
        int sueldoBase = SUELDO_BASE[indice];
        return sueldoBase + (5000 * e.getAnyosTrabajados());
    }
}
