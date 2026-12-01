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
			System.out.println("4 - Alterar status do voo");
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
						alterarStatus(sc, painel);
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

	private static void cadastrarVoo(Scanner sc, PainelAeroporto painel) {
		System.out.println("=== CADASTRAR VOO ===");

		String numeroVoo = lerNumeroVooParaCadastro(sc, painel);
		if (numeroVoo == null) {
			System.out.println("Cadastro cancelado.");
			return;
		}

		String companhiaAerea = lerTextoValido(sc, "Companhia aérea", "Companhia Aérea");
		if (companhiaAerea == null) {
			System.out.println("Cadastro cancelado.");
			return;
		}

		String destino = lerTextoValido(sc, "Destino", "Destino");
		if (destino == null) {
			System.out.println("Cadastro cancelado.");
			return;
		}

		LocalDateTime horarioEmbarque = lerHorarioComCancelamento(sc, "Embarque");
		if (horarioEmbarque == null) {
			System.out.println("Cadastro cancelado.");
			return;
		}

		LocalDateTime horarioSaida = lerHorarioSaidaComCancelamento(sc, "Saída", horarioEmbarque);
		if (horarioSaida == null) {
			System.out.println("Cadastro cancelado.");
			return;
		}

		painel.adicionarVoo(
			numeroVoo,
			companhiaAerea,
			horarioEmbarque,
			horarioSaida,
			destino
		);

		System.out.println("Voo cadastrado com sucesso.");
	}

	private static void listarVoos(PainelAeroporto painel) {
		System.out.println(painel.tabelaDeVoos());
	}

	private static void consultarVoo(Scanner sc, PainelAeroporto painel) {
		Voo voo = buscarVooComCancelamento(sc, painel);
		if (voo == null) {
			System.out.println("Consulta cancelada.");
			return;
		}

		System.out.println(voo.detalhes());
		System.out.println("Consulta realizada com sucesso.");
	}

	private static void alterarDados(Scanner sc, PainelAeroporto painel) {
		Voo voo = buscarVooComCancelamento(sc, painel);
		if (voo == null) {
			System.out.println("Alteração cancelada.");
			return;
		}

		if (voo.jaDecolou()) {
			System.out.println("O voo já decolou e não pode ser alterado.");
			return;
		}

		System.out.println(voo.detalhes());

		while (true) {
			System.out.println("=== ALTERAR DADOS ===");
			System.out.println("1 - Companhia aérea");
			System.out.println("2 - Destino");
			System.out.println("3 - Horários de embarque e saída");
			System.out.println("0 - Cancelar");
			System.out.println("Selecione uma opção:");

			int escolha;
			try {
				escolha = Integer.parseInt(sc.nextLine().trim());
			} catch (NumberFormatException e) {
				System.out.println("Opção inválida! Digite um número inteiro.");
				continue;
			}

			switch (escolha) {
				case 1: {
					String companhiaAerea = lerTextoValido(sc, "Nova companhia aérea", "Companhia Aérea");
					if (companhiaAerea == null) {
						System.out.println("Alteração cancelada.");
						return;
					}
					painel.alterarCompanhiaAerea(voo.getNumeroVoo(), companhiaAerea);
					System.out.println("Companhia aérea alterada com sucesso.");
					return;
				}

				case 2: {
					String destino = lerTextoValido(sc, "Novo destino", "Destino");
					if (destino == null) {
						System.out.println("Alteração cancelada.");
						return;
					}
					painel.alterarDestino(voo.getNumeroVoo(), destino);
					System.out.println("Destino alterado com sucesso.");
					return;
				}

				case 3: {
					LocalDateTime horarioEmbarque = lerHorarioComCancelamento(sc, "Novo embarque");
					if (horarioEmbarque == null) {
						System.out.println("Alteração cancelada.");
						return;
					}
					LocalDateTime horarioSaida = lerHorarioSaidaComCancelamento(sc, "Nova saída", horarioEmbarque);
					if (horarioSaida == null) {
						System.out.println("Alteração cancelada.");
						return;
					}
					painel.alterarHorarios(voo.getNumeroVoo(), horarioEmbarque, horarioSaida);
					System.out.println("Horários alterados com sucesso.");
					return;
				}

				case 0:
					System.out.println("Alteração cancelada.");
					return;

				default:
					System.out.println("Opção inválida! Escolha uma opção entre 0 e 3.");
					break;
			}
		}
	}

	private static void alterarStatus(Scanner sc, PainelAeroporto painel) {
		Voo voo = buscarVooComCancelamento(sc, painel);
		if (voo == null) {
			System.out.println("Alteração de status cancelada.");
			return;
		}

		if (voo.jaDecolou()) {
			System.out.println("O voo já decolou e não pode ter o status alterado.");
			return;
		}

		System.out.println("Status atual: " + voo.getStatus());

		StatusVoo[] opcoes = StatusVoo.values();
		StatusVoo escolhido = null;

		while (escolhido == null) {
			System.out.println("=== SELECIONE O NOVO STATUS ===");
			for (int i = 0; i < opcoes.length; i++) {
				System.out.println((i + 1) + " - " + opcoes[i]);
			}
			System.out.println("0 - Cancelar");
			System.out.println("Selecione uma opção:");

			int escolha;
			try {
				escolha = Integer.parseInt(sc.nextLine().trim());
			} catch (NumberFormatException e) {
				System.out.println("Opção inválida! Digite um número inteiro.");
				continue;
			}

			if (escolha == 0) {
				System.out.println("Alteração de status cancelada.");
				return;
			}

			if (escolha < 1 || escolha > opcoes.length) {
				System.out.println("Escolha inválida! Selecione um número entre 0 e " + opcoes.length + ".");
				continue;
			}

			StatusVoo candidato = opcoes[escolha - 1];
			try {
				voo.validarNovoStatus(candidato);
				escolhido = candidato;
			} catch (BusinessException e) {
				System.out.println("Erro: " + e.getMessage());
			}
		}

		if (confirmarAcao(sc, "Confirma a alteração do status de " + voo.getStatus() + " para " + escolhido + "?")) {
			System.out.println(
				"Status atualizado com sucesso: " + painel.alterarStatus(voo.getNumeroVoo(), escolhido)
			);
		} else {
			System.out.println("Alteração de status cancelada.");
		}
	}

	private static void excluirVoo(Scanner sc, PainelAeroporto painel) {
		Voo voo = buscarVooComCancelamento(sc, painel);
		if (voo == null) {
			System.out.println("Exclusão cancelada.");
			return;
		}

		if (!voo.podeSerExcluido()) {
			System.out.println("O voo só pode ser excluído depois de decolar.");
			return;
		}

		System.out.println(voo.detalhes());

		if (confirmarAcao(sc, "Confirma a exclusão?")) {
			painel.removerVoo(voo.getNumeroVoo());
			System.out.println("Voo excluído com sucesso.");
		} else {
			System.out.println("Exclusão cancelada.");
		}
	}

	private static String lerNumeroVooParaCadastro(Scanner sc, PainelAeroporto painel) {
		while (true) {
			String numeroVoo = lerTextoValido(sc, "Número do voo", "Número do Voo");
			if (numeroVoo == null) {
				return null;
			}
			if (painel.existeVoo(numeroVoo)) {
				System.out.println("Erro: Voo já cadastrado.");
			} else {
				return numeroVoo;
			}
		}
	}

	private static String lerTextoValido(Scanner sc, String prompt, String nomeCampo) {
		while (true) {
			System.out.println(prompt + " (ou 0 para cancelar):");
			String entrada = sc.nextLine();
			if (entrada.trim().equals("0")) {
				return null;
			}
			try {
				Voo.validarTextoObrigatorio(entrada, nomeCampo);
				return entrada;
			} catch (BusinessException e) {
				System.out.println("Erro: " + e.getMessage());
			}
		}
	}

	private static Voo buscarVooComCancelamento(Scanner sc, PainelAeroporto painel) {
		while (true) {
			System.out.println("Digite o número do voo (ou 0 para cancelar):");
			String numeroVoo = sc.nextLine();
			if (numeroVoo.trim().equals("0")) {
				return null;
			}
			try {
				return painel.buscarVoo(numeroVoo);
			} catch (BusinessException e) {
				System.out.println("Erro: " + e.getMessage());
			}
		}
	}

	private static LocalDateTime lerHorarioComCancelamento(Scanner sc, String prompt) {
		while (true) {
			System.out.println(prompt + " (dd/MM/aaaa HH:mm, ou 0 para cancelar):");
			String entrada = sc.nextLine().trim();
			if (entrada.equals("0")) {
				return null;
			}
			try {
				return lerHorario(entrada);
			} catch (DateTimeParseException e) {
				System.out.println("Erro: Data inválida! Use dd/MM/aaaa HH:mm. Exemplo: 20/12/2026 14:30");
			} catch (BusinessException e) {
				System.out.println("Erro: " + e.getMessage());
			}
		}
	}

	private static LocalDateTime lerHorarioSaidaComCancelamento(
			Scanner sc, String prompt, LocalDateTime horarioEmbarque) {
		while (true) {
			LocalDateTime horarioSaida = lerHorarioComCancelamento(sc, prompt);
			if (horarioSaida == null) {
				return null;
			}
			try {
				Voo.validarHorario(horarioEmbarque, horarioSaida);
				return horarioSaida;
			} catch (BusinessException e) {
				System.out.println("Erro: " + e.getMessage());
			}
		}
	}

	private static LocalDateTime lerHorario(String entrada) {
		LocalDateTime horario = LocalDateTime.parse(entrada, Voo.FMT);

		if (!Voo.FMT.format(horario).equals(entrada)) {
			throw new BusinessException(
				"Data inválida! Informe uma data existente no formato dd/MM/aaaa HH:mm."
			);
		}

		return horario;
	}

	private static boolean confirmarAcao(Scanner sc, String mensagem) {
		while (true) {
			System.out.println(mensagem + " (S/N)");
			String confirmacao = sc.nextLine().trim();
			if (confirmacao.equalsIgnoreCase("S")) {
				return true;
			}
			if (confirmacao.equalsIgnoreCase("N") || confirmacao.equals("0")) {
				return false;
			}
			System.out.println("Resposta inválida! Digite S para confirmar ou N para cancelar.");
		}
	}

}