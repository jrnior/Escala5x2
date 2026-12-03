package br.com.escala;

import br.com.escala.model.Employee;
import br.com.escala.model.Schedule;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ScheduleFormatterTest {
    @TempDir
    Path tempDirectory;

    @Test
    void exportsCsvWithEmployeeColumns() throws Exception {
        Schedule schedule = new ScheduleGenerator().generate(
                List.of(new Employee("Ana")),
                LocalDate.of(2026, 12, 7),
                1);
        Path target = tempDirectory.resolve("escala.csv");

        new ScheduleFormatter().exportCsv(schedule, target);

        assertTrue(Files.exists(target));
        String content = Files.readString(target);
        assertTrue(content.contains("Ana"));
        assertTrue(content.contains("TRABALHO"));
    }
}
