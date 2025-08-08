package com.example.ejercicio2.salida;

import java.util.ArrayList;
import java.util.List;

public class SalidaConfiguracion {
    public List<Salida> obtenerSalidas() {
        List<Salida> salidas = new ArrayList<>();
        salidas.add(new SalidaSearchUI());
        salidas.add(new SalidaDashboard());
        return salidas;
    }
}
