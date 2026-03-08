package com.leopoldo.literatura.Model;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record LibrosEnLaAPI(
        @JsonAlias("results") List<DatosLibro> librosApi

        ) {
}
