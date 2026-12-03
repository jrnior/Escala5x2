package br.com.escala;

import br.com.escala.model.DaySchedule;
import br.com.escala.model.Employee;
import br.com.escala.model.Schedule;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public final class ScheduleFormatter {
    private static final DateTimeFormatter DATE = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public String toText(Schedule schedule) {
        StringBuilder result = new StringBuilder();
        result.append("ESCALA 5X2\n");
        result.append("Inicio: ").append(DATE.format(schedule.startDate())).append('\n');
        result.append("Colaboradores:\n");

        for (Employee employee : schedule.employees()) {
            result.append("\n").append(employee.name()).append(":\n");
            for (DaySchedule day : schedule.days()) {
                Boolean works = day.workStatus().get(employee.name());
                result.append("  ").append(DATE.format(day.date()))
                        .append(" - ").append(works ? "TRABALHO" : "FOLGA")
                        .append('\n');
            }
        }
        return result.toString();
    }

    public Path exportCsv(Schedule schedule, Path target) throws IOException {
        if (schedule == null) {
            throw new IllegalArgumentException("Não há escala para exportar.");
        }
        if (target == null) {
            throw new IllegalArgumentException("Informe o arquivo de destino.");
        }

        Path parent = target.toAbsolutePath().getParent();
        if (parent != null) {
            Files.createDirectories(parent);
        }

        try (BufferedWriter writer = Files.newBufferedWriter(target, StandardCharsets.UTF_8)) {
            writer.write('\ufeff');
            writer.write("Data");
            for (Employee employee : schedule.employees()) {
                writer.write(',');
                writer.write(csv(employee.name()));
            }
            writer.newLine();

            for (DaySchedule day : schedule.days()) {
                writer.write(csv(DATE.format(day.date())));
                for (Employee employee : schedule.employees()) {
                    Boolean works = day.workStatus().get(employee.name());
                    writer.write(',');
                    writer.write(works ? "TRABALHO" : "FOLGA");
                }
                writer.newLine();
            }
        }
        return target;
    }

    private String csv(String value) {
        if (value == null) {
            return "";
        }
        String escaped = value.replace("\"", "\"\"");
        return "\"" + escaped + "\"";
    }
}
