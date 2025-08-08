package com.example.ejercicio2.fuente;

import com.example.ejercicio2.documento.Documento;

import java.util.ArrayList;
import java.util.List;

public class FuenteWeb implements FuenteDatos {
    @Override
    public List<Documento> obtenerDocumentos() {
        System.out.println("Obteniendo documentos desde web...");
        List<Documento> documentos = new ArrayList<>();
        documentos.add(new Documento("Noticias", "Contenido de la noticia", "Web"));
        documentos.add(new Documento("Blog Post", "Contenido del blog", "Web"));
        return documentos;
    }
}
