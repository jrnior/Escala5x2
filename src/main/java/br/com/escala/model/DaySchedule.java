package br.com.escala.model;

import java.time.LocalDate;
import java.util.Map;

public record DaySchedule(LocalDate date, Map<String, Boolean> workStatus) {
}
