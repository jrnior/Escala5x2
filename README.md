# Escala de Trabalho 5x2

Aplicação de console em Java para criar escalas de trabalho no formato **5x2**:
cada colaborador trabalha cinco dias consecutivos e folga dois dias consecutivos.

## Recursos

- Cadastro de colaboradores pelo terminal.
- Geração escalonada por até 52 semanas.
- Início da escala em qualquer data.
- Visualização das escalas por colaborador.
- Exportação para CSV, compatível com Excel.
- Validação de entradas e prevenção de nomes duplicados.
- Distribuição automática em ciclos rotativos de sete dias.

## Requisitos

- JDK 17 ou superior.
- Maven 3.9 ou superior.

## Executar

No diretório do projeto:

```bash
mvn clean package
java -cp target/escala-5x2-1.0.0.jar br.com.escala.Main
```

No Windows, o CSV é salvo dentro do diretório do programa (por padrão,
`escala_5x2.csv`) e pode ser aberto no Excel.

## Como usar

1. Informe a quantidade de colaboradores.
2. Digite o nome de cada colaborador.
3. Informe a data inicial no formato `dd/MM/yyyy`.
4. Informe o número de semanas da escala.
5. Use o menu para visualizar ou exportar o resultado.

## Testes

```bash
mvn test
```

## Estrutura

- `br.com.escala.model`: entidades da escala.
- `br.com.escala.ScheduleGenerator`: regras de geração.
- `br.com.escala.ScheduleFormatter`: apresentação e exportação CSV.
- `br.com.escala.Main`: interface de console.
