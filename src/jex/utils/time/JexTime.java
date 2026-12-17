package jex.utils.time;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.ZoneId;
import java.time.ZonedDateTime;

public final class JexTime {
	private DateTimeFormatter formatoData = DateTimeFormatter.ofPattern("dd/MM/yyyy");
	private DateTimeFormatter formatoDataHora = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
	private DateTimeFormatter formatoHora = DateTimeFormatter.ofPattern("HH:mm:ss");

	public boolean definirFormatoData(String novoFormato) {
		if (novoFormato != null && !novoFormato.trim().equals("")) {
			formatoData = DateTimeFormatter.ofPattern(novoFormato);
			return true;
		} else {
			return false;
		}
	}

	public boolean definirFormatoHora(String novoFormato) {
		if (novoFormato != null && !novoFormato.trim().equals("")) {
			formatoHora = DateTimeFormatter.ofPattern(novoFormato);
			return true;
		} else {
			return false;
		}
	}

	public boolean definirFormatoDataHora(String novoFormato) {
		if (novoFormato != null && !novoFormato.trim().equals("")) {
			formatoDataHora = DateTimeFormatter.ofPattern(novoFormato);
			return true;
		} else {
			return false;
		}
	}

	public String getHorarioAtual() {
		return String.valueOf(LocalTime.now().format(formatoHora));
	}

	public String getDataAtual() {
		return String.valueOf(LocalDate.now().format(formatoData));
	}

	public String getDataHoraAtual() {
		return String.valueOf(LocalDateTime.now().format(formatoDataHora));
	}

	public String getAno() {
		return String.valueOf(LocalDate.now().getYear());
	}

	public String getMes() {
		return String.valueOf(LocalDate.now().getMonthValue());
	}

	public String getDia() {
		return String.valueOf(LocalDate.now().getDayOfMonth());
	}

	public String getDiaDaSemana() {
		return String.valueOf(LocalDate.now().getDayOfWeek());
	}

	public String getDataHoraDeLocal(String local) {
		return String.valueOf(ZonedDateTime.now(ZoneId.of(local)));
	}
}
