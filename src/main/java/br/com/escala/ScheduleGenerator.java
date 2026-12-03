package br.com.escala;

import br.com.escala.model.DaySchedule;
import br.com.escala.model.Employee;
import br.com.escala.model.Schedule;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class ScheduleGenerator {
    public Schedule generate(List<Employee> employees, LocalDate startDate, int weeks) {
        if (employees == null || employees.isEmpty()) {
            throw new IllegalArgumentException("Informe pelo menos um colaborador.");
        }
        if (startDate == null) {
            throw new IllegalArgumentException("A data inicial é obrigatória.");
        }
        if (weeks < 1 || weeks > 52) {
            throw new IllegalArgumentException("A escala deve ter entre 1 e 52 semanas.");
        }

        List<Employee> employeesCopy = List.copyOf(employees);
        long employeeCount = employeesCopy.stream().distinct().count();
        if (employeeCount != employeesCopy.size()) {
            throw new IllegalArgumentException("Não informe colaboradores com nomes repetidos.");
        }

        List<DaySchedule> days = new ArrayList<>(weeks * 7);
        for (int dayIndex = 0; dayIndex < weeks * 7; dayIndex++) {
            Map<String, Boolean> workStatus = new LinkedHashMap<>();
            for (int employeeIndex = 0; employeeIndex < employeesCopy.size(); employeeIndex++) {
                Employee employee = employeesCopy.get(employeeIndex);

                // The five-day window is shifted for each employee, producing a 5x2
                // cycle and distributing the rest days across the week.
                int offset = employeeIndex % 7;
                boolean working = ((dayIndex + offset) % 7) < 5;
                workStatus.put(employee.name(), working);
            }
            days.add(new DaySchedule(startDate.plusDays(dayIndex), workStatus));
        }

        return new Schedule(startDate, employeesCopy, days);
    }
}
