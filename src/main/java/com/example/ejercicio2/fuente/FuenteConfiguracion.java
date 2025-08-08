package com.example.ejercicio2.fuente;

import java.util.ArrayList;
import java.util.List;

public class FuenteConfiguracion {
    public List<FuenteDatos> obtenerFuentes() {
        List<FuenteDatos> fuentes = new ArrayList<>();
        fuentes.add(new FuenteArchivo());
        fuentes.add(new FuenteWeb());
        fuentes.add(new FuenteBaseDatos());
        return fuentes;
    }
}
