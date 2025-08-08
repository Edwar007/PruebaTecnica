package com.example.ejercicio2.servicio;

import com.example.ejercicio2.documento.Documento;
import com.example.ejercicio2.fuente.FuenteDatos;

import java.util.ArrayList;
import java.util.List;

public class DocumentoService {
    private final List<FuenteDatos> fuentes;

    public DocumentoService(List<FuenteDatos> fuentes) {
        this.fuentes = fuentes;
    }

    public List<Documento> obtenerTodosLosDocumentos() {
        List<Documento> documentos = new ArrayList<>();
        for (FuenteDatos fuente : fuentes) {
            documentos.addAll(fuente.obtenerDocumentos());
        }
        return documentos;
    }
}
