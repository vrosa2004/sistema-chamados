package br.com.chamados;

import br.com.chamados.exception.ChamadoNaoEncontradoException;
import br.com.chamados.exception.TransicaoStatusInvalidaException;
import br.com.chamados.model.Chamado;
import br.com.chamados.model.Usuario;
import br.com.chamados.repository.ChamadoRepository;
import br.com.chamados.repository.ChamadoRepositoryMemoria;

import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean teste = true;
        long proximoId = 0;
        ChamadoRepository repository = new ChamadoRepositoryMemoria();

        Usuario solicitante = new Usuario(1, "Vinicius", "vinicius.teste@gmail.com");

        do {
            try {
                System.out.println("1 - Abrir chamado\n2 - Listar chamados\n3 - Iniciar atendimento\n4 - Concluir chamado\n0 - Sair\n");
                int menuChamado = sc.nextInt();
                sc.nextLine();
                switch (menuChamado) {
                    case 1:
                        System.out.println("Escreva o titulo do seu problema: ");
                        String titulo = sc.nextLine();
                        System.out.println("Descreva seu problema: ");
                        String descricao = sc.nextLine();

                        Chamado novoChamado = new Chamado(proximoId + 1, titulo, descricao, solicitante);

                        repository.salvar(novoChamado);
                        proximoId++;

                        break;

                    case 2:
                        System.out.println("Os chamados são:\n\n");
                        List<Chamado> lista = repository.listarTodos();
                        if (lista.isEmpty()){
                            System.out.println("Sem chamados cadastrados");
                            break;
                        }
                        for (Chamado prob : lista) {
                            if (prob != null) {
                                System.out.println(prob + "\n\n");
                            }
                        }
                        break;

                    case 3:
                        System.out.println("Insira o ID do chamado: \n");
                        long id = sc.nextLong();
                        sc.nextLine();

                        Chamado chamado = repository.buscarPorId(id);

                        chamado.iniciarAtendimento();

                        break;

                    case 4:
                        System.out.println("Insira o ID do chamado: \n");
                        long id2 = sc.nextLong();
                        sc.nextLine();

                        Chamado chamado2 = repository.buscarPorId(id2);

                        chamado2.concluir();

                        break;

                    case 0:
                        System.out.println("Sistema encerrado");
                        teste = false;
                        break;

                    default:
                        System.out.println("Numero não identificado, por favor digite os números correspondentes\n\n");
                }
            } catch (ChamadoNaoEncontradoException | TransicaoStatusInvalidaException e) {
                System.out.println("Erro: " + e.getMessage());
            } catch (InputMismatchException e) {
                System.out.println("Entrada inválida! Por favor, digite apenas números.");
                sc.nextLine();
                teste = true;
            }

        } while(teste);
    }
}