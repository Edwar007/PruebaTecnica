package com.example.ejercicio2.fuente;

import com.example.ejercicio2.documento.Documento;

import java.util.ArrayList;
import java.util.List;

public class FuenteArchivo implements FuenteDatos {
    @Override
    public List<Documento> obtenerDocumentos() {
        System.out.println("Obteniendo documentos desde archivo...");
        List<Documento> documentos = new ArrayList<>();
        documentos.add(new Documento("Manual de juegos", "Intrucciones de juegos ", "Archivo"));
        documentos.add(new Documento("Manual de autos", "Especificaciones del carro", "Archivo"));
        return documentos;
    }
}
