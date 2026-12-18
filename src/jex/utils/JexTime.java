package jex.utils;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.ZoneId;
import java.time.ZonedDateTime;

public final class JexTime {
	private static DateTimeFormatter formatoData = DateTimeFormatter.ofPattern("dd/MM/yyyy");
	private static DateTimeFormatter formatoDataHora = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
	private static DateTimeFormatter formatoHora = DateTimeFormatter.ofPattern("HH:mm:ss");

	public static boolean definirFormatoData(String novoFormato) {
		if (novoFormato != null && !novoFormato.trim().equals("")) {
			formatoData = DateTimeFormatter.ofPattern(novoFormato);
			return true;
		} else {
			return false;
		}
	}

	public static boolean definirFormatoHora(String novoFormato) {
		if (novoFormato != null && !novoFormato.trim().equals("")) {
			formatoHora = DateTimeFormatter.ofPattern(novoFormato);
			return true;
		} else {
			return false;
		}
	}

	public static boolean definirFormatoDataHora(String novoFormato) {
		if (novoFormato != null && !novoFormato.trim().equals("")) {
			formatoDataHora = DateTimeFormatter.ofPattern(novoFormato);
			return true;
		} else {
			return false;
		}
	}

	public static String getHorarioAtual() {
		return String.valueOf(LocalTime.now().format(formatoHora));
	}

	public static String getDataAtual() {
		return String.valueOf(LocalDate.now().format(formatoData));
	}

	public static String getDataHoraAtual() {
		return String.valueOf(LocalDateTime.now().format(formatoDataHora));
	}

	public static String getAno() {
		return String.valueOf(LocalDate.now().getYear());
	}

	public static String getMes() {
		return String.valueOf(LocalDate.now().getMonthValue());
	}

	public static String getDia() {
		return String.valueOf(LocalDate.now().getDayOfMonth());
	}

	public static String getDiaDaSemana() {
		return String.valueOf(LocalDate.now().getDayOfWeek());
	}

	public static String getDataHoraDeLocal(String local) {
		return String.valueOf(ZonedDateTime.now(ZoneId.of(local)));
	}
}
