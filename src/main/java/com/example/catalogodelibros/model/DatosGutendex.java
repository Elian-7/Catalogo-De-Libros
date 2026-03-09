package com.example.catalogodelibros.model;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public class DatosGutendex {

    @JsonAlias("results")
    private List<com.example.catalogodelibros.model.Libro> libros;

    public List<com.example.catalogodelibros.model.Libro> getLibros() {
        return libros;
    }
}

