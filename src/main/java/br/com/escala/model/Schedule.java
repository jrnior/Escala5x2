package br.com.escala.model;

import java.time.LocalDate;
import java.util.Collections;
import java.util.List;

public record Schedule(LocalDate startDate, List<Employee> employees, List<DaySchedule> days) {
    public Schedule {
        employees = List.copyOf(employees);
        days = Collections.unmodifiableList(List.copyOf(days));
    }
}
