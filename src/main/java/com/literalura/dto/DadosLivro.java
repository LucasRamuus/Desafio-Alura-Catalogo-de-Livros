package com.literalura.dto;

import java.util.List;

public record DadosLivro(

        String title,
        List<DadosAutor> authors,
        List<String> languages,
        Integer download_count

) {}