package com.example.ejercicio2.salida;

import com.example.ejercicio2.documento.Documento;

import java.util.List;

public class SalidaSearchUI implements Salida {
    @Override
    public void mostrar(List<Documento> documentos) {
        System.out.println("Mostrar " + documentos.size() + " documentos en la UI de búsqueda");
    }
}
