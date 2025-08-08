package com.example.ejercicio2.fuente;

import com.example.ejercicio2.documento.Documento;

import java.util.ArrayList;
import java.util.List;

public class FuenteBaseDatos implements FuenteDatos {
    @Override
    public List<Documento> obtenerDocumentos() {
        System.out.println("Obteniendo documentos desde base de datos...");
        List<Documento> documentos = new ArrayList<>();
        documentos.add(new Documento("Registro de Cliente", "Datos del cliente", "Base de Datos"));
        documentos.add(new Documento("Factura", "Compras Realizadas", "Base de Datos"));
        return documentos;
    }
}
