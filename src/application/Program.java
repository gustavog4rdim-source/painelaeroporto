package application;

import java.util.Scanner;

import entities.PainelAeroporto;
import exception.BusinessException;

public class Program {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        PainelAeroporto painel = new PainelAeroporto();

        int opcao = -1;

        while (opcao != 0) {
            System.out.println();
            System.out.println("=== PAINEL DE AEROPORTO ===");
            System.out.println("1 - Cadastrar voo");
            System.out.println("2 - Listar voos");
            System.out.println("3 - Alterar dados do voo");
            System.out.println("4 - Avançar status do voo");
            System.out.println("5 - Excluir voo");
            System.out.println("6 - Consultar voo pelo número");
            System.out.println("0 - Sair");
            System.out.println("Selecione uma opção:");

            try {
                opcao = Integer.parseInt(sc.nextLine().trim());

                switch (opcao) {
                    case 1:
                        System.out.println("Cadastro ainda não integrado.");
                        break;

                    case 2:
                        listarVoos(painel);
                        break;

                    case 3:
                        System.out.println("Alteração de dados ainda não integrada.");
                        break;

                    case 4:
                        System.out.println("Avanço de status ainda não integrado.");
                        break;

                    case 5:
                        System.out.println("Exclusão ainda não integrada.");
                        break;

                    case 6:
                        consultarVoo(sc, painel);
                        break;

                    case 0:
                        System.out.println("Encerrando o programa...");
                        break;

                    default:
                        System.out.println("Opção inválida!");
                        break;
                }
            } catch (NumberFormatException e) {
                System.out.println("Opção inválida! Digite um número inteiro.");
            } catch (BusinessException e) {
                System.out.println("Erro: " + e.getMessage());
            }
        }

        sc.close();
    }

    public static void listarVoos(PainelAeroporto painel) {
        System.out.println(painel.tabelaDeVoos());
    }

    public static void consultarVoo(Scanner sc, PainelAeroporto painel) {
        System.out.println("Digite o número do voo:");
        String numeroVoo = sc.nextLine();

        System.out.println(painel.buscarVoo(numeroVoo));
        System.out.println("Consulta realizada com sucesso.");
    }
}