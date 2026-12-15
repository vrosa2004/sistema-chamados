package br.com.chamados;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean teste = true;
        int i = 0;
        String[] problemas = new String[10];
        do {

            System.out.println("1 - Abrir chamado\n2 - Listar chamados\n0 - Sair\n");
            int menuChamado = sc.nextInt();
            sc.nextLine();

            switch (menuChamado) {
                case 1:
                    System.out.println("Escreva seu problema: ");
                    String problema = sc.nextLine();
                    problemas[i] = problema;
                    i++;
                    break;

                case 2:
                    System.out.println("Os chamados são:\n\n");
                    if (problemas[0] == null){
                        System.out.println("Sem chamados cadastrados");
                        break;
                    }
                    for (String prob : problemas) {
                        if (prob != null) {
                            System.out.println(prob);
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