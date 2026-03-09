package com.example.catalogodelibros;

import com.example.catalogodelibros.model.Autor;
import com.example.catalogodelibros.model.DatosGutendex;
import com.example.catalogodelibros.model.Libro;
import com.example.catalogodelibros.service.ConsumoAPI;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

@SpringBootApplication
public class CatalogoDeLibrosApplication {

    public static void main(String[] args) throws Exception {

        ConsumoAPI consumoAPI = new ConsumoAPI();
        ObjectMapper mapper = new ObjectMapper();
        Scanner scanner = new Scanner(System.in);

        List<Libro> catalogoLocal = new ArrayList<>(); // libros ya buscados
        boolean salir = false;

        while (!salir) {
            System.out.println("\n===== CATÁLOGO DE LIBROS =====");
            System.out.println("1 - Buscar libro por título");
            System.out.println("2 - Listar libros registrados");
            System.out.println("3 - Listar autores registrados");
            System.out.println("4 - Listar libros por idioma");
            System.out.println("0 - Salir");
            System.out.print("Elegí una opción: ");
            String opcion = scanner.nextLine();

            switch (opcion) {

                case "1":
                    System.out.print("Ingrese el título del libro: ");
                    String busqueda = scanner.nextLine();
                    try {
                        String url = "https://gutendex.com/books/?search=" + URLEncoder.encode(busqueda, "UTF-8");
                        String json = consumoAPI.obtenerDatos(url);
                        DatosGutendex datos = mapper.readValue(json, DatosGutendex.class);

                        if (datos.getLibros() != null && !datos.getLibros().isEmpty()) {
                            Libro libro = datos.getLibros().get(0);
                            catalogoLocal.add(libro);
                            System.out.println("\nLibro encontrado:");
                            imprimirLibro(libro);
                        } else {
                            System.out.println("No se encontró ningún libro con autor e idioma disponible");
                        }

                    } catch (Exception e) {
                        System.out.println("Error al consultar la API: " + e.getMessage());
                    }
                    break;

                case "2":
                    System.out.println("\n=== LIBROS REGISTRADOS ===");
                    if (catalogoLocal.isEmpty()) {
                        System.out.println("No se han registrado libros todavía.");
                    } else {
                        for (Libro libro : catalogoLocal) {
                            imprimirLibro(libro);
                        }
                    }
                    break;

                case "3":
                    System.out.println("\n=== AUTORES REGISTRADOS ===");
                    List<Autor> autoresRegistrados = new ArrayList<>();
                    for (Libro libro : catalogoLocal) {
                        Autor autor = libro.getAutorPrincipal();
                        if (autor != null && !autoresRegistrados.contains(autor)) {
                            autoresRegistrados.add(autor);
                        }
                    }
                    if (autoresRegistrados.isEmpty()) {
                        System.out.println("No hay autores registrados.");
                    } else {
                        for (Autor autor : autoresRegistrados) {
                            imprimirAutor(autor);
                        }
                    }
                    break;

                case "4":
                    System.out.print("Ingrese el idioma a filtrar (ej: en, es, fr): ");
                    String idiomaFiltro = scanner.nextLine();
                    boolean encontradosIdioma = false;
                    for (Libro libro : catalogoLocal) {
                        String idioma = libro.getIdioma() != null ? libro.getIdioma() : "No disponible";
                        if (idioma.equalsIgnoreCase(idiomaFiltro)) {
                            if (!encontradosIdioma) {
                                System.out.println("\n=== LIBROS EN IDIOMA: " + idiomaFiltro + " ===");
                                encontradosIdioma = true;
                            }
                            imprimirLibro(libro);
                        }
                    }
                    if (!encontradosIdioma) {
                        System.out.println("No se encontraron libros en ese idioma.");
                    }
                    break;

                case "0":
                    salir = true;
                    System.out.println("¡Hasta luego!");
                    break;

                default:
                    System.out.println("Opción inválida. Intenta nuevamente.");
                    break;
            }
        }

        scanner.close();
    }

    private static void imprimirLibro(Libro libro) {
        System.out.println("Título: " + libro.getTitulo());
        String autor = libro.getAutorPrincipal() != null ? libro.getAutorPrincipal().getNombre() : "No disponible";
        System.out.println("Autor: " + autor);
        String idioma = libro.getIdioma() != null ? libro.getIdioma() : "No disponible";
        System.out.println("Idioma: " + idioma);
        System.out.println("Descargas: " + libro.getDescargas());
        System.out.println("------------------------------");
    }

    private static void imprimirAutor(Autor autor) {
        System.out.println("Nombre: " + autor.getNombre());
        System.out.println("Año de nacimiento: " + (autor.getAnioNacimiento() != null ? autor.getAnioNacimiento() : "No disponible"));
        System.out.println("Año de fallecimiento: " + (autor.getAnioFallecimiento() != null ? autor.getAnioFallecimiento() : "No disponible"));
        System.out.println("------------------------------");
    }
}
