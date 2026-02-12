package com.alura.consumoAPI.principal;

import com.alura.consumoAPI.model.Datos;
import com.alura.consumoAPI.model.DatosLibros;
import com.alura.consumoAPI.service.ConsumoAPI;
import com.alura.consumoAPI.service.ConvierteDatos;

import java.net.URL;
import java.util.Calendar;
import java.util.Comparator;
import java.util.IntSummaryStatistics;
import java.util.Scanner;
import java.util.stream.Collectors;

public class Principal {

    private Scanner teclado = new Scanner(System.in);
    private ConsumoAPI consumirApi  = new ConsumoAPI();
    private ConvierteDatos convierteDatos = new ConvierteDatos();
    private String URL_BASE = "https://stephen-king-api.onrender.com/api/books" ;

    public void menuPrincipal(){
        var json = consumirApi.obtenerDatos(URL_BASE);
        System.out.println(json);
        var datos = convierteDatos.obtenerDatos(json, Datos.class);
        System.out.println(datos);

        System.out.println("-----------------------------------------------------");
        System.out.println(("Los 5 libros con mas paginas son: "));
        System.out.println("---------------------------------------------------");

        datos.libros().stream()
                .sorted(Comparator.comparing(DatosLibros::numPaginas).reversed())
                .limit(5)
                .forEach(System.out::println);

        System.out.println("-----------------------------------------------------");
        System.out.println(("Algunos de los libros de la ultima decada son: "));
        System.out.println("---------------------------------------------------");
        datos.libros().stream()
                .filter(l -> l.año() >=2015)
                .sorted(Comparator.comparingInt(DatosLibros::año))
                .limit(5)
                .forEach(System.out::println);

        System.out.println("---------------------------------------------------");
        System.out.println("Opciones para busca un titulo de Sthepen King");
        System.out.println("---------------------------------------------------");
        System.out.println("Ingresar al menu? 1. Si. 2. No");
        var ingreso = teclado.nextInt();
        while (ingreso == 1){
            System.out.println("Opcion 1. Buscar por titulo");
            System.out.println("Opcion 2. Buscar por codigo ISBN");
            System.out.println("Opcion 3. Salir");
            System.out.println();
            var menu = teclado.nextInt();
            teclado.nextLine();
            switch (menu) {
                case 1:
                    // Buscar por titulo
                    System.out.println("Ingresa el titulo del libro de Sthphen King a buscar");
                    var searchBook = teclado.nextLine();
                    datos.libros().stream()
                            .filter(b -> b.titulo().toUpperCase().contains(searchBook.toUpperCase()))
                            .findFirst()
                            .ifPresent(System.out::println);
                    System.out.println("------------");
                    break;
                case 2:
                    //Buscar por codigo
                    System.out.println("Ingresa el codigo ISBN");
                    var codISBM = teclado.nextLine();
                    datos.libros().stream()
                            .filter(c -> c.codISBN().contains(codISBM))
                            .findFirst()
                            .ifPresent(System.out::println);
                    System.out.println("---------------------------");
                    break;
                case 3:
                    ingreso = 2;
                    System.out.println("Gracias por usar el menu");
                    System.out.println("-----Saliendo-----");
                    break;
            }

            }

        // Estadisticas

            System.out.println();

            IntSummaryStatistics est = datos.libros().stream()
                    .filter(d -> d.numPaginas()>0)
                    .collect(Collectors.summarizingInt(DatosLibros::numPaginas));
            System.out.println("Cantidad media de paginas: " + est.getAverage());
            System.out.println("El libro mas largo es: "+ est.getMax());
            System.out.println("El numero total de libros escritas por el autor es de: " + est.getCount());
            System.out.println("El numero total de paginas escritas por el autor es de: " + est.getSum());

            }
    }

