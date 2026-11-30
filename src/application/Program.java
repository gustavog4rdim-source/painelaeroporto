package application;

import java.time.LocalDateTime;
import java.time.format.DateTimeParseException;

import entities.PainelAeroporto;
import entities.Voo;
import exception.BusinessException;

public class Program {

	public static void main(String args[]) {

		PainelAeroporto painel = new PainelAeroporto();

		try {

			painel.adicionarVoo("LA3456 ", "AZUL", LocalDateTime.parse("20/12/2025 12:55", Voo.FMT),
					LocalDateTime.parse("21/12/2025 13:55", Voo.FMT), " Las Vegas ");

		} catch (BusinessException e) {
			System.out.println(e.getMessage());
			e.printStackTrace();
		}

		try {

			painel.adicionarVoo("la3456 ", "AZUL", LocalDateTime.parse("20/12/2025 12:55", Voo.FMT),
					LocalDateTime.parse("21/12/2025 13:55", Voo.FMT), " Las Vegas ");

		} catch (BusinessException e) {
			System.out.println(e.getMessage());
			e.printStackTrace();
		}

		try {

			painel.adicionarVoo("ME2945 ", "GOol", LocalDateTime.parse("25/12/2025 12:55", Voo.FMT),
					LocalDateTime.parse("26/12/2025 12:55", Voo.FMT), " Roma ");

		} catch (BusinessException e) {
			System.out.println(e.getMessage());
			e.printStackTrace();
		}

		try {

			painel.adicionarVoo("5748GU", "Latam", LocalDateTime.parse("25/12/2025 12:55", Voo.FMT),
					LocalDateTime.parse("26/12/2025 12:55", Voo.FMT), " Rio de Janeiro  ");

		} catch (BusinessException e) {
			System.out.println(e.getMessage());
			e.printStackTrace();
		}

		try {

			System.out.println(painel.buscarVoo("la3456"));

		} catch (BusinessException e) {
			System.out.println(e.getMessage());
			e.printStackTrace();
		}

		try {

			System.out.println(painel.tabelaDeVoos());

		} catch (BusinessException e) {
			System.out.println(e.getMessage());
			e.printStackTrace();

		}

		try {

			painel.buscarVoo("ZZ9999");

		} catch (BusinessException e) {
			System.out.println(e.getMessage());
			e.printStackTrace();
		}

		try {

			PainelAeroporto painel2 = new PainelAeroporto();
			painel2.adicionarVoo("    ", "    ", LocalDateTime.parse("22/12/2026 15:00", Voo.FMT),
					LocalDateTime.parse("22/12/2026 15:30", Voo.FMT), "    ");

		} catch (BusinessException e) {
			System.out.println(e.getMessage());
			e.printStackTrace();
		} catch (DateTimeParseException e) {
			System.out.println(e.getMessage());
			e.printStackTrace();
		}

		try {

			System.out.println(painel.buscarVoo(null));

		} catch (BusinessException e) {
			System.out.println(e.getMessage());
			e.printStackTrace();
		}

		try {

			painel.adicionarVoo("LA34563 ", "AZUL", LocalDateTime.parse("20/12/2025 12:55", Voo.FMT),
					LocalDateTime.parse("21/12/2025 13:55", Voo.FMT), " Las Vegas ");

		} catch (BusinessException e) {
			System.out.println(e.getMessage());
			e.printStackTrace();
		}

		try {

			System.out.println(painel.buscarVoo("    "));

		} catch (BusinessException e) {
			System.out.println(e.getMessage());
			e.printStackTrace();
		}

		try {

			System.out.println(painel.avancarStatus("LA3456"));
			System.out.println(painel.avancarStatus("LA3456"));
			System.out.println(painel.avancarStatus("LA3456"));
			System.out.println(painel.avancarStatus("LA3456"));

		} catch (BusinessException e) {
			System.out.println(e.getMessage());
			e.printStackTrace();
		}

		try {

			painel.adicionarVoo("GI8934 ", "AZUL", LocalDateTime.parse("20/12/2025 12:55", Voo.FMT),
					LocalDateTime.parse("21/12/2025 13:55", Voo.FMT), " Las Vegas ");
			System.out.println(painel.avancarStatus("GI8934"));

		} catch (BusinessException e) {
			System.out.println(e.getMessage());
			e.printStackTrace();
		}

		try {

			painel.removerVoo("LA3456");

		} catch (BusinessException e) {
			System.out.println(e.getMessage());
			e.printStackTrace();
		}
		
		try {

			System.out.println(painel.avancarStatus("5748GU"));
			System.out.println(painel.avancarStatus("5748GU"));
			System.out.println(painel.avancarStatus("5748GU"));
			System.out.println(painel.avancarStatus("5748GU"));

		} catch (BusinessException e) {
			System.out.println(e.getMessage());
			e.printStackTrace();
		}

		try {

			painel.alterarCompanhiaAerea("5748GU", "ROBALO");

		} catch (BusinessException e) {
			System.out.println(e.getMessage());
			e.printStackTrace();
		}

		try {

			painel.alterarDestino("5748GU", "Utinga");

		} catch (BusinessException e) {
			System.out.println(e.getMessage());
			e.printStackTrace();
		}

		try {

			painel.alterarHorarios("5748GU",LocalDateTime.parse("20/12/2025 12:55", Voo.FMT),
					LocalDateTime.parse("21/12/2025 13:55", Voo.FMT));

		} catch (BusinessException e) {
			System.out.println(e.getMessage());
			e.printStackTrace();
		}

		try {

			System.out.println(painel.tabelaDeVoos());

		} catch (BusinessException e) {
			System.out.println(e.getMessage());
			e.printStackTrace();
		}
	}
}
