package com.alura.consumoAPI.model;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)

public record DatosLibros(

        @JsonAlias("Title") String titulo,
        @JsonAlias("Year")Integer año,
        @JsonAlias("Pages")Integer numPaginas,
        @JsonAlias("ISBN") String codISBN)
{
    public String toString(){
        return String.format("Libro: %s | Año: %d | Páginas: %d", titulo, año, numPaginas);
    }
}
