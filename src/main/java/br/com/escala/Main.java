package br.com.escala;

import br.com.escala.model.Employee;
import br.com.escala.model.Schedule;

import java.nio.file.Path;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Scanner;
import java.util.Set;

public final class Main {
    private static final DateTimeFormatter DATE = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Schedule schedule = null;

        while (true) {
            printMenu(schedule != null);
            String option = scanner.nextLine().trim();

            try {
                switch (option) {
                    case "1" -> schedule = createSchedule(scanner);
                    case "2" -> {
                        if (schedule == null) {
                            System.out.println("Gere uma escala primeiro.");
                        } else {
                            System.out.println(new ScheduleFormatter().toText(schedule));
                        }
                    }
                    case "3" -> {
                        if (schedule == null) {
                            System.out.println("Gere uma escala primeiro.");
                        } else {
                            Path path = Path.of("escala_5x2.csv");
                            Path exported = new ScheduleFormatter().exportCsv(schedule, path);
                            System.out.println("Escala exportada para: " + exported.toAbsolutePath());
                        }
                    }
                    case "0" -> {
                        System.out.println("Encerrando. Até logo!");
                        return;
                    }
                    default -> System.out.println("Opção inválida.");
                }
            } catch (Exception exception) {
                System.out.println("Erro: " + exception.getMessage());
            }
        }
    }

    private static Schedule createSchedule(Scanner scanner) {
        int employeeCount = readInteger(scanner,
                "Quantidade de colaboradores (1 a 100): ", 1, 100);

        Set<String> employeeNames = new LinkedHashSet<>();
        for (int i = 1; i <= employeeCount; i++) {
            while (true) {
                System.out.print("Nome do colaborador " + i + ": ");
                String name = scanner.nextLine().trim();
                if (name.isBlank()) {
                    System.out.println("O nome não pode estar vazio.");
                    continue;
                }
                if (!employeeNames.add(name)) {
                    System.out.println("Esse nome já foi informado.");
                    continue;
                }
                break;
            }
        }

        LocalDate startDate;
        while (true) {
            System.out.print("Data inicial (dd/MM/yyyy): ");
            try {
                startDate = LocalDate.parse(scanner.nextLine().trim(), DATE);
                break;
            } catch (DateTimeParseException exception) {
                System.out.println("Formato inválido. Use dd/MM/yyyy.");
            }
        }

        int weeks = readInteger(scanner, "Quantidade de semanas (1 a 52): ", 1, 52);

        List<Employee> employees = new ArrayList<>();
        for (String name : employeeNames) {
            employees.add(new Employee(name));
        }
        Schedule schedule = new ScheduleGenerator().generate(employees, startDate, weeks);
        System.out.println("Escala gerada com sucesso!");
        return schedule;
    }

    private static int readInteger(Scanner scanner, String prompt, int minimum, int maximum) {
        while (true) {
            System.out.print(prompt);
            try {
                int value = Integer.parseInt(scanner.nextLine().trim());
                if (value >= minimum && value <= maximum) {
                    return value;
                }
            } catch (NumberFormatException ignored) {
                // A nova tentativa é solicitada abaixo.
            }
            System.out.println("Informe um número inteiro entre " + minimum + " e " + maximum + ".");
        }
    }

    private static void printMenu(boolean hasSchedule) {
        System.out.println("\n==============================");
        System.out.println(" GERADOR DE ESCALA 5X2");
        System.out.println("==============================");
        System.out.println("1 - Criar nova escala");
        System.out.println("2 - Visualizar escala" + (hasSchedule ? "" : " (gere uma escala antes)"));
        System.out.println("3 - Exportar CSV" + (hasSchedule ? "" : " (gere uma escala antes)"));
        System.out.println("0 - Sair");
        System.out.print("Escolha uma opção: ");
    }
}
