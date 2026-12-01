package application;

import java.time.LocalDateTime;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

import entities.PainelAeroporto;
import entities.Voo;
import entities.enums.StatusVoo;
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
                        cadastrarVoo(sc, painel);
                        break;

                    case 2:
                        listarVoos(painel);
                        break;

                    case 3:
                        alterarDados(sc, painel);
                        break;

                    case 4:
                        avancarStatus(sc, painel);
                        break;

                    case 5:
                        excluirVoo(sc, painel);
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
            } catch (DateTimeParseException e) {
                System.out.println(
                    "Data inválida! Use dd/MM/aaaa HH:mm. Exemplo: 20/12/2026 14:30"
                );
            } catch (BusinessException e) {
                System.out.println("Erro: " + e.getMessage());
            }
        }

        sc.close();
    }

    public static void cadastrarVoo(Scanner sc, PainelAeroporto painel) {
        System.out.println("=== CADASTRAR VOO ===");

        System.out.println("Número do voo:");
        String numeroVoo = sc.nextLine();

        System.out.println("Companhia aérea:");
        String companhiaAerea = sc.nextLine();

        System.out.println("Destino:");
        String destino = sc.nextLine();

        System.out.println("Embarque (dd/MM/aaaa HH:mm):");
        LocalDateTime horarioEmbarque = lerHorario(sc);

        System.out.println("Saída (dd/MM/aaaa HH:mm):");
        LocalDateTime horarioSaida = lerHorario(sc);

        painel.adicionarVoo(
            numeroVoo,
            companhiaAerea,
            horarioEmbarque,
            horarioSaida,
            destino
        );

        System.out.println("Voo cadastrado com sucesso.");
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

    public static void alterarDados(Scanner sc, PainelAeroporto painel) {
        System.out.println("Digite o número do voo:");
        String numeroVoo = sc.nextLine();

        Voo voo = painel.buscarVoo(numeroVoo);

        if (voo.getStatus() == StatusVoo.DECOLOU) {
            System.out.println("O voo já decolou e não pode ser alterado.");
        } else {
            System.out.println(voo);
            System.out.println("=== ALTERAR DADOS ===");
            System.out.println("1 - Companhia aérea");
            System.out.println("2 - Destino");
            System.out.println("3 - Horários de embarque e saída");
            System.out.println("0 - Cancelar");

            int escolha = Integer.parseInt(sc.nextLine().trim());

            switch (escolha) {
                case 1:
                    System.out.println("Nova companhia aérea:");
                    String companhiaAerea = sc.nextLine();

                    painel.alterarCompanhiaAerea(numeroVoo, companhiaAerea);
                    System.out.println("Companhia aérea alterada com sucesso.");
                    break;

                case 2:
                    System.out.println("Novo destino:");
                    String destino = sc.nextLine();

                    painel.alterarDestino(numeroVoo, destino);
                    System.out.println("Destino alterado com sucesso.");
                    break;

                case 3:
                    System.out.println("Novo embarque (dd/MM/aaaa HH:mm):");
                    LocalDateTime horarioEmbarque = lerHorario(sc);

                    System.out.println("Nova saída (dd/MM/aaaa HH:mm):");
                    LocalDateTime horarioSaida = lerHorario(sc);

                    painel.alterarHorarios(
                        numeroVoo,
                        horarioEmbarque,
                        horarioSaida
                    );

                    System.out.println("Horários alterados com sucesso.");
                    break;

                case 0:
                    System.out.println("Alteração cancelada.");
                    break;

                default:
                    System.out.println("Opção inválida! Nenhum dado foi alterado.");
                    break;
            }
        }
    }

    public static void avancarStatus(Scanner sc, PainelAeroporto painel) {
        System.out.println("Digite o número do voo:");
        String numeroVoo = sc.nextLine();

        Voo voo = painel.buscarVoo(numeroVoo);

        System.out.println("Status atual: " + voo.getStatus());
        System.out.println("Próximo status: " + voo.proximoStatus());
        System.out.println("Confirma o avanço? (S/N)");

        String confirmacao = sc.nextLine().trim();

        if (confirmacao.equalsIgnoreCase("S")) {
            System.out.println(
                "Status atualizado com sucesso: " + painel.avancarStatus(numeroVoo)
            );
        } else if (confirmacao.equalsIgnoreCase("N")) {
            System.out.println("Avanço cancelado.");
        } else {
            System.out.println("Resposta inválida! O status não foi alterado.");
        }
    }

    public static void excluirVoo(Scanner sc, PainelAeroporto painel) {
        System.out.println("Digite o número do voo:");
        String numeroVoo = sc.nextLine();

        Voo voo = painel.buscarVoo(numeroVoo);

        if (voo.getStatus() != StatusVoo.DECOLOU) {
            System.out.println("O voo só pode ser excluído depois de decolar.");
        } else {
            System.out.println(voo);
            System.out.println("Confirma a exclusão? (S/N)");

            String confirmacao = sc.nextLine().trim();

            if (confirmacao.equalsIgnoreCase("S")) {
                painel.removerVoo(numeroVoo);
                System.out.println("Voo excluído com sucesso.");
            } else if (confirmacao.equalsIgnoreCase("N")) {
                System.out.println("Exclusão cancelada.");
            } else {
                System.out.println("Resposta inválida! O voo não foi excluído.");
            }
        }
    }

    public static LocalDateTime lerHorario(Scanner sc) {
        String entrada = sc.nextLine().trim();
        LocalDateTime horario = LocalDateTime.parse(entrada, Voo.FMT);

        if (!Voo.FMT.format(horario).equals(entrada)) {
            throw new BusinessException(
                "Data inválida! Informe uma data existente no formato dd/MM/aaaa HH:mm."
            );
        }

        return horario;
    }
}