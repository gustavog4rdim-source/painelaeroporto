package entities;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import entities.enums.StatusVoo;
import exception.BusinessException;

public class PainelAeroporto {

	private List<Voo> voos = new ArrayList<>();

	public void adicionarVoo(String numeroVoo, String companhiaAerea, LocalDateTime horarioEmbarque,
			LocalDateTime horarioSaida, String destino) {
		Voo voo = new Voo(numeroVoo, companhiaAerea, horarioEmbarque, horarioSaida, destino);
		if (existeVoo(numeroVoo)) {
			throw new BusinessException("Voo já cadastrado");
		}
		voos.add(voo);
	}

	public void removerVoo(String numeroVoo) {
		Voo resultado = buscarVoo(numeroVoo);
		if (!resultado.podeSerExcluido()) {
			throw new BusinessException("Voo impossível de remover pois ainda não decolou");
		}
		voos.remove(resultado);
	}

	public Voo buscarVoo(String numeroVoo) {
		Voo resultado = localizarVoo(numeroVoo);
		if (resultado == null) {
			throw new BusinessException("Voo inexistente");
		}
		return resultado;
	}

	public String consultarVoo(String numeroVoo) {
		return buscarVoo(numeroVoo).detalhes();
	}

	public void alterarCompanhiaAerea(String numeroVoo, String companhiaAerea) {
		buscarVoo(numeroVoo).alterarCompanhiaAerea(companhiaAerea);
	}

	public void alterarHorarios(String numeroVoo, LocalDateTime horarioEmbarque, LocalDateTime horarioSaida) {
		buscarVoo(numeroVoo).alterarHorarios(horarioEmbarque, horarioSaida);
	}

	public void alterarDestino(String numeroVoo, String destino) {
		buscarVoo(numeroVoo).alterarDestino(destino);
	}

	public StatusVoo alterarStatus(String numeroVoo, StatusVoo novoStatus) {
		return buscarVoo(numeroVoo).alterarStatus(novoStatus);
	}

	public StatusVoo avancarStatus(String numeroVoo) {
		return buscarVoo(numeroVoo).avancarStatus();
	}

	public String tabelaDeVoos() {
		if (voos.isEmpty()) {
			return "Essa tabela não contém voos cadastrados ainda";
		}
		String formato = "%-13s| %-15s| %-19s| %-19s| %-16s| %-19s|%n";
		StringBuilder sb = new StringBuilder();
		String cabecalho = String.format(formato, "NÚMERO DO VOO", "COMPANHIA AÉREA", "HORÁRIO DE EMBARQUE",
				"HORÁRIO DE SAÍDA", "DESTINO", "STATUS DO VOO");
		sb.append(cabecalho);
		sb.append("-".repeat(cabecalho.stripTrailing().length())).append("%n".formatted());

		for (Voo voo : voos) {
			sb.append(String.format(formato, voo.getNumeroVoo(), voo.getCompanhiaAerea(),
					Voo.FMT.format(voo.getHorarioEmbarque()), Voo.FMT.format(voo.getHorarioSaida()),
					voo.getDestino(), voo.getStatus()));
		}
		return sb.toString();
	}

	public boolean existeVoo(String numeroVoo) {
		return localizarVoo(numeroVoo) != null;
	}

	private Voo localizarVoo(String numeroVoo) {
		numeroVoo = Voo.padronizarTexto(numeroVoo);
		for (Voo v : voos) {
			if (v.getNumeroVoo().equals(numeroVoo)) {
				return v;
			}
		}
		return null;
	}

}