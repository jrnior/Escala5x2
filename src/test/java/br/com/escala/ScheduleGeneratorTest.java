package br.com.escala;

import br.com.escala.model.Employee;
import br.com.escala.model.Schedule;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ScheduleGeneratorTest {
    private final ScheduleGenerator generator = new ScheduleGenerator();

    @Test
    void generatesTheRequestedNumberOfDays() {
        Schedule schedule = generator.generate(
                List.of(new Employee("Ana"), new Employee("Bruno")),
                LocalDate.of(2026, 12, 7),
                4);

        assertEquals(28, schedule.days().size());
    }

    @Test
    void usesAValidFiveWorkTwoRestCycleForEveryEmployee() {
        Schedule schedule = generator.generate(
                List.of(new Employee("Ana")),
                LocalDate.of(2026, 12, 7),
                2);

        int workCount = 0;
        int restCount = 0;
        for (var day : schedule.days()) {
            if (day.workStatus().get("Ana")) {
                workCount++;
            } else {
                restCount++;
            }
        }
        assertEquals(10, workCount);
        assertEquals(4, restCount);
    }

    @Test
    void rejectsDuplicateEmployees() {
        assertThrows(IllegalArgumentException.class, () ->
                generator.generate(
                        List.of(new Employee("Ana"), new Employee("ana")),
                        LocalDate.of(2026, 12, 7),
                        1));
    }

    @Test
    void rejectsInvalidWeekRange() {
        assertThrows(IllegalArgumentException.class, () ->
                generator.generate(
                        List.of(new Employee("Ana")),
                        LocalDate.of(2026, 12, 7),
                        53));
    }
}
