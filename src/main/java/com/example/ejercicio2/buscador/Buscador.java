package com.example.ejercicio2.buscador;

import com.example.ejercicio2.documento.Documento;

import java.util.List;

public class Buscador {
    public List<Documento> buscar(String termino, List<Documento> documentos) {
        System.out.println("Buscando término: " + termino + " en " + documentos.size() + " documentos.");
        return documentos.stream().limit(2).toList();
    }
}
