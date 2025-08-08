package com.example.ejercicio2;

import com.example.ejercicio2.salida.Salida;
import com.example.ejercicio2.salida.SalidaConfiguracion;
import com.example.ejercicio2.buscador.Buscador;
import com.example.ejercicio2.documento.Documento;
import com.example.ejercicio2.fuente.*;
import com.example.ejercicio2.servicio.DocumentoService;

import java.util.List;

public class Main {
    public static void main(String[] args) {

        // --- Lógica problema 1 ---

        // Se crea una configuración de fuentes para simular la obtención de datos
        // Se hace de esta forma para implementar principios Solid
        FuenteConfiguracion configuracion = new FuenteConfiguracion();
        List<FuenteDatos> fuentes = configuracion.obtenerFuentes();


        // Servicio central que se encarga de recopilar documentos de todas las fuentes registradas
        DocumentoService servicio = new DocumentoService(fuentes);
        List<Documento> todosLosDocumentos = servicio.obtenerTodosLosDocumentos();

        // Muestra en consola la lista total de documentos obtenidos de todas las fuentes
        System.out.println("\n--- Lista total de documentos obtenidos ---");
        for (Documento doc : todosLosDocumentos) {
            System.out.println(doc);
        }


        // --- Lógica problema 2 ---

        // Configuracion de salidas para mostrar los documentos de diferentes maneras
        SalidaConfiguracion configuracionSalidas = new SalidaConfiguracion();
        List<Salida> salidas = configuracionSalidas.obtenerSalidas();

        // Cada salida implementa su propio comportamiento para mostrar documentos
        System.out.println("\n--- Mostrando documentos en distintas salidas ---");
        for (Salida salida : salidas) {
            salida.mostrar(todosLosDocumentos);
        }

        // --- Lógica problema 3 ---
        System.out.println("\n--- Resultados de búsqueda ---");

        // Uso de la clase Buscador para simular una búsqueda.
        Buscador buscador = new Buscador();
        List<Documento> resultados = buscador.buscar("importante", todosLosDocumentos);


        // Muestra los documentos obtenidos en la búsqueda simulada
        for (Documento doc : resultados) {
            System.out.println(doc);
        }
    }
}

