package com.literalura.principal;

import com.literalura.service.ConsumoAPI;

import java.util.Scanner;

public class Principal {

    private Scanner leitura = new Scanner(System.in);
    private ConsumoAPI consumo = new ConsumoAPI();

    private final String ENDERECO =
            "https://gutendex.com/books/?search=";

    public void exibeMenu(){

        int opcao = -1;

        while(opcao != 0){

            System.out.println("""
                    1 - Buscar livro pelo título
                    2 - Listar livros registrados
                    3 - Listar autores
                    4 - Listar autores vivos em determinado ano
                    5 - Listar livros por idioma

                    0 - Sair
                    """);

            opcao = leitura.nextInt();
            leitura.nextLine();

            switch(opcao){

                case 1:
                    buscarLivro();
                    break;

                case 0:
                    System.out.println("Saindo...");
                    break;
            }
        }
    }

    private void buscarLivro(){

        System.out.println("Digite o nome do livro:");

        var nomeLivro = leitura.nextLine();

        String json = consumo.obterDados(ENDERECO + nomeLivro.replace(" ","%20"));

        System.out.println(json);
    }
}