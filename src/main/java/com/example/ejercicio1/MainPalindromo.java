package com.example.ejercicio1;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class MainPalindromo {
    public static void main(String[] args) {

        //obtenemos palabra
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingresa una palabra: ");
        String palabra = scanner.nextLine();

        //se pone en minuscula
        palabra = palabra.toLowerCase();

        //se obtiene longitud de la palabra
        int longitud = palabra.length();

        //se crea la estructura HashMap
        Map<Character, Integer> numLetras = new HashMap<>();

        //se toma la palabra y se guarda en el HashMAp
        for (char letra : palabra.toCharArray()) {
            //se guarda o actualiza si ya existe la letra, se obtiene el numero y se le suma uno, si no estaba se pone 0 y se le suma 1
            numLetras.put(letra, numLetras.getOrDefault(letra, 0) + 1);
        }

        //se crean variables para contar ls letras impares y guardar la letra central
        int letrasImpares = 0;
        Character letraCentral = null;

        //se recorre el HashMap, la idea es que si se encuatran mas de dos impares, no se puede formar el palindormo
        for (Map.Entry<Character, Integer> entry : numLetras.entrySet()) {
            int frecuencia = entry.getValue();
            //se realiza la condicion mirando cuantas letras impares estan en la palabra
            if (frecuencia % 2 != 0) {
                //se suman las letras impares
                letrasImpares++;
                //se guarda la letra impar, que es la que iran en la mitad
                letraCentral = entry.getKey();
            }
        }

        //se crea una variable para saber si posible formar un palindromo
        boolean puedeFormarPalindromo = false;


        if (longitud % 2 == 0) {
            //si la palabra es de longitud par, no debe haber ninguna letra con frecuencia impar
            if (letrasImpares == 0) {
                puedeFormarPalindromo = true;
            }
        } else {
            //si la palabra es de longitud impar, puede haber solo una letra con frecuencia impar
            if (letrasImpares == 1) {
                puedeFormarPalindromo = true;
            }
        }

        //si no se puede formar palindromo muestra mensaje
        if (!puedeFormarPalindromo) {
            System.out.println("Not Possible");
        }else{ //si se puede formar palindromo se crea la palabra

            //se crea un StringBulder que es donde vamos a dejar la mitad de la palabra que se va a crear, y nos va ayudar a crearle el reverso
            StringBuilder mitad = new StringBuilder();

            //se recorre el HashMap para sacar la mitad de la palabra que se va a crear
            for (Map.Entry<Character, Integer> entry : numLetras.entrySet()) {
                //se saca la letra
                char letra = entry.getKey();
                //se saca la mitad de las letras
                int repeticiones = entry.getValue() / 2;

                //se agrega la mitad de las letras a la variable StringBulder que habiamos creado
                for (int i = 0; i < repeticiones; i++) {
                    mitad.append(letra);
                }
            }

            // se crea la mitad de la palabra
            String mitadStr = mitad.toString();
            // se crea la otra mitad de la palabra
            String reversa = new StringBuilder(mitadStr).reverse().toString();

            //se forma el palindromo
            String resultado;
            // si la palabra es de longitud impar se agregan las dos mitades mas la letra central
            if (letraCentral != null && longitud % 2 != 0) {
                resultado = mitadStr + letraCentral + reversa;
            } else {
                resultado = mitadStr + reversa;
            }

            //se muestra el palindromo
            System.out.println(resultado);
        }
    }
}