package br.com.chamados;

import br.com.chamados.model.Chamado;
import br.com.chamados.model.Usuario;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean teste = true;
        int i = 0;
        Chamado[] chamados = new Chamado[10];

        Usuario solicitante = new Usuario(1, "Vinicius", "vinicius.teste@gmail.com");

        do {

            System.out.println("1 - Abrir chamado\n2 - Listar chamados\n0 - Sair\n");
            int menuChamado = sc.nextInt();
            sc.nextLine();

            switch (menuChamado) {
                case 1:
                    System.out.println("Escreva o titulo do seu problema: ");
                    String titulo = sc.nextLine();
                    System.out.println("Descreva seu probllema: ");
                    String descricao = sc.nextLine();

                    chamados[i] = new Chamado(i + 1, titulo, descricao, solicitante);
                    i++;
                    break;

                case 2:
                    System.out.println("Os chamados são:\n\n");
                    if (chamados[0] == null){
                        System.out.println("Sem chamados cadastrados");
                        break;
                    }
                    for (Chamado prob : chamados) {
                        if (prob != null) {
                            System.out.println(prob + "\n\n");
                        }
                    }
                    break;

                case 0:
                    System.out.println("Sistema encerrado");
                    teste = false;
                    break;

                default:
                    System.out.println("Numero não identificado, por favor digite os números correspondentes\n\n");
            }
        } while(teste);
    }
}