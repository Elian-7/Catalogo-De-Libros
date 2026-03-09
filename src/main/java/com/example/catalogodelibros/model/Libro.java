package com.example.catalogodelibros.model;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public class Libro {

    @JsonAlias("title")
    private String titulo;

    @JsonAlias("authors")
    private List<Autor> autores;

    @JsonAlias("languages")
    private List<String> idiomas;

    @JsonAlias("download_count")
    private Integer descargas;

    public Libro() {}

    public String getTitulo() {
        return titulo;
    }

    public Autor getAutorPrincipal() {
        return (autores != null && !autores.isEmpty()) ? autores.get(0) : null;
    }

    public String getIdioma() {
        return (idiomas != null && !idiomas.isEmpty()) ? idiomas.get(0) : "No disponible";
    }

    public Integer getDescargas() {
        return descargas != null ? descargas : 0;
    }

    @Override
    public String toString() {
        return "Título: " + getTitulo() +
                ", Autor: " + (getAutorPrincipal() != null ? getAutorPrincipal() : "No disponible") +
                ", Idioma: " + getIdioma() +
                ", Descargas: " + getDescargas();
    }
}
