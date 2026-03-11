package com.literalura.dto;

import com.fasterxml.jackson.annotation.JsonAlias;

public record DadosAutor(

        String name,

        @JsonAlias("birth_year")
        Integer birthYear,

        @JsonAlias("death_year")
        Integer deathYear
) {}