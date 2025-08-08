package com.example.ejercicio2.salida;

import com.example.ejercicio2.documento.Documento;

import java.util.List;

public class SalidaDashboard implements Salida {
    @Override
    public void mostrar(List<Documento> documentos) {
        System.out.println("Mostrar resumen de documentos por fuente");
    }
}