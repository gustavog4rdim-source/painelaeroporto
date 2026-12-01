package entities;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import entities.enums.StatusVoo;
import exception.BusinessException;

public class Voo {

	private String numeroVoo;
	private String companhiaAerea;
	private LocalDateTime horarioEmbarque;
	private LocalDateTime horarioSaida;
	private String destino;
	private StatusVoo status;

	public static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

	public Voo(String numeroVoo, String companhiaAerea, LocalDateTime horarioEmbarque, LocalDateTime horarioSaida,
			String destino) {
		validarTextoObrigatorio(numeroVoo, "Número do Voo");
		validarTextoObrigatorio(companhiaAerea, "Companhia Aérea");
		validarTextoObrigatorio(destino, "Destino");
		validarHorario(horarioEmbarque, horarioSaida);
		this.numeroVoo = padronizarTexto(numeroVoo);
		this.companhiaAerea = padronizarTexto(companhiaAerea);
		this.horarioEmbarque = horarioEmbarque;
		this.horarioSaida = horarioSaida;
		this.destino = padronizarTexto(destino);
		this.status = StatusVoo.PREVISTO;
	}

	public String getNumeroVoo() {
		return numeroVoo;
	}

	public String getCompanhiaAerea() {
		return companhiaAerea;
	}

	public void alterarCompanhiaAerea(String companhiaAerea) {
		validarDecolagem();
		validarTextoObrigatorio(companhiaAerea, "Companhia Aérea");
		this.companhiaAerea = padronizarTexto(companhiaAerea);
	}

	public LocalDateTime getHorarioEmbarque() {
		return horarioEmbarque;
	}

	public void alterarHorarios(LocalDateTime horarioEmbarque, LocalDateTime horarioSaida) {
		validarDecolagem();
		validarHorario(horarioEmbarque, horarioSaida);
		this.horarioEmbarque = horarioEmbarque;
		this.horarioSaida = horarioSaida;
	}

	public LocalDateTime getHorarioSaida() {
		return horarioSaida;
	}

	public String getDestino() {
		return destino;
	}

	public void alterarDestino(String destino) {
		validarDecolagem();
		validarTextoObrigatorio(destino, "Destino");
		this.destino = padronizarTexto(destino);
	}

	public StatusVoo getStatus() {
		return status;
	}

	public boolean jaDecolou() {
		return status == StatusVoo.DECOLOU;
	}

	public boolean podeSerExcluido() {
		return jaDecolou();
	}

	public void validarNovoStatus(StatusVoo novoStatus) {
		StatusVoo proximo = proximoStatus();
		if (novoStatus == null) {
			throw new BusinessException(
				"Status inválido! O próximo status permitido é: " + proximo
			);
		}
		if (novoStatus != proximo) {
			throw new BusinessException(
				"Transição inválida de " + status + " para " + novoStatus
				+ ". O próximo status permitido é: " + proximo
			);
		}
	}

	public StatusVoo alterarStatus(StatusVoo novoStatus) {
		validarNovoStatus(novoStatus);
		this.status = novoStatus;
		return this.status;
	}

	public StatusVoo avancarStatus() {
		return alterarStatus(proximoStatus());
	}

	// "DECOLOU" é o último status possível
	public StatusVoo proximoStatus() {
		validarDecolagem();
		StatusVoo[] lista = StatusVoo.values();
		return lista[status.ordinal() + 1];
	}

	public static void validarHorario(LocalDateTime horarioEmbarque, LocalDateTime horarioSaida) {
		if (horarioEmbarque == null || horarioSaida == null) {
			throw new BusinessException("Horário ausente, insira um novo horário onde a saída é depois do Embarque");
		}
		if (horarioSaida.equals(horarioEmbarque)) {
			throw new BusinessException("Horários iguais são inválidos, o embarque deve ser antes da saída");
		}
		if (!horarioEmbarque.isBefore(horarioSaida)) {
			throw new BusinessException(
					"Horário de saída inserido antes do embarque, insira um horário de saída após o embarque");
		}
	}

	private void validarDecolagem() {
		if (jaDecolou()) {
			throw new BusinessException("O Voo já decolou, alterações impossibilitadas");
		}
	}

	public static void validarTextoObrigatorio(String entrada, String campo) {
		if (entrada == null || entrada.isBlank()) {
			throw new BusinessException("Erro ao inserir uma informação inválida em " + campo);
		}
	}

	public static String padronizarTexto(String entrada) {
		if (entrada == null || entrada.isBlank()) {
			throw new BusinessException("Entrada inválida, verifique as informações relacionadas ao campo");
		}
		entrada = entrada.trim();
		entrada = entrada.toUpperCase();

		return entrada;
	}

	public String detalhes() {
		StringBuilder sb = new StringBuilder();
		sb.append("Número do voo: ").append(numeroVoo).append(System.lineSeparator());
		sb.append("Companhia aérea: ").append(companhiaAerea).append(System.lineSeparator());
		sb.append("Horário de embarque: ").append(FMT.format(horarioEmbarque)).append(System.lineSeparator());
		sb.append("Horário de saída: ").append(FMT.format(horarioSaida)).append(System.lineSeparator());
		sb.append("Destino: ").append(destino).append(System.lineSeparator());
		sb.append("Status do voo: ").append(status);
		return sb.toString();
	}

	@Override
	public String toString() {
		return numeroVoo + ", " + companhiaAerea + ", " + FMT.format(horarioEmbarque) + ", " + FMT.format(horarioSaida)
				+ ", " + destino + ", " + status;
	}

}