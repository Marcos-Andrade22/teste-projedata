package com.projedata;

import java.math.BigDecimal;
import java.text.NumberFormat;
import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.stream.Collectors;

public class Principal {
    public static void main(String[] args) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        List<Funcionario> funcionarios = new ArrayList<>();
        funcionarios.add(new Funcionario("Maria", LocalDate.parse("18/10/2000", formatter), new BigDecimal("2009.44"), "Operador"));
        funcionarios.add(new Funcionario("João", LocalDate.parse("12/05/1990", formatter), new BigDecimal("2284.38"), "Operador"));
        funcionarios.add(new Funcionario("Caio", LocalDate.parse("02/05/1961", formatter), new BigDecimal("9836.14"), "Coordenador"));
        funcionarios.add(new Funcionario("Miguel", LocalDate.parse("14/10/1988", formatter), new BigDecimal("19119.88"), "Diretor"));
        funcionarios.add(new Funcionario("Alice", LocalDate.parse("05/01/1995", formatter), new BigDecimal("2234.68"), "Recepcionista"));
        funcionarios.add(new Funcionario("Heitor", LocalDate.parse("19/11/1999", formatter), new BigDecimal("1582.72"), "Operador"));
        funcionarios.add(new Funcionario("Arthur", LocalDate.parse("31/03/1993", formatter), new BigDecimal("4071.84"), "Contador"));
        funcionarios.add(new Funcionario("Laura", LocalDate.parse("08/07/1994", formatter), new BigDecimal("3017.45"), "Gerente"));
        funcionarios.add(new Funcionario("Heloísa", LocalDate.parse("24/05/2003", formatter), new BigDecimal("1606.85"), "Eletricista"));
        funcionarios.add(new Funcionario("Helena", LocalDate.parse("02/09/1996", formatter), new BigDecimal("2799.93"), "Gerente"));

        System.out.println("Funcionários inseridos com sucesso! (Requisito 3.1)");

        // Aqui a gente remove o funcionário João da lista (Requisito 3.2)
        funcionarios.removeIf(f -> f.getNome().equalsIgnoreCase("João"));
        System.out.println("\n\nFuncionário João removido com sucesso! (Requisito 3.2)");

        //Imprimir todos os funcionários com todas as informações, formatando data e salário conforme especificado (Requisito 3.3)
        NumberFormat currencyFormat = NumberFormat.getCurrencyInstance(new Locale("pt", "BR"));
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        System.out.println("\n\nLista de funcionários: (Requisito 3.3)");

        for (Funcionario f : funcionarios) {
            String dataFormatada = f.getDataNascimento().format(dateFormatter);
            String salarioFormatado = currencyFormat.format(f.getSalario());
            System.out.printf("Nome: %s, Data Nascimento: %s, Salário: %s, Função: %s%n",
                    f.getNome(), dataFormatada, salarioFormatado, f.getFuncao());
        }

        // Aplicar aumento de 10% no salário de todos os funcionários (Requisito 3.4)

        BigDecimal aumento = new BigDecimal("0.10");

        for (Funcionario f : funcionarios) {
            BigDecimal novoSalario = f.getSalario().add(f.getSalario().multiply(aumento));
            f.setSalario(novoSalario);
        }

        System.out.println("\n\nSalários atualizados com aumento de 10% (Requisito 3.4)");

        //Agrupa funcionários por função em um map (requisito 3.5)
        Map<String, List<Funcionario>> funcionariosPorFuncao = funcionarios.stream()
                .collect(Collectors.groupingBy(Funcionario::getFuncao));

        //Imprime os funcionários agrupados por função (requisito 3.6)
        System.out.println("\n\nFuncionários agrupados por função: (requisito 3.6)");
        funcionariosPorFuncao.forEach((funcao, lista) -> {
            System.out.println("Função: " + funcao);
            lista.forEach(f -> System.out.println(" - " + f.getNome()));
        });

        //Imprimir funcionários com aniversário nos meses 10 e 12 (requisito 3.8)
        System.out.println("\n\nFuncionários com aniversário nos meses 10 e 12 (requisito 3.8)");
        funcionarios.stream()
                .filter(f -> {
                    int mes = f.getDataNascimento().getMonthValue();
                    return mes == 10 || mes == 12;
                })
                .forEach(f -> {
                    System.out.printf("Nome: %s, Aniversário: %s%n",
                            f.getNome(),
                            f.getDataNascimento().format(dateFormatter));
                });

        //Imprimir o funcionário com a maior idade (mostrar nome e idade) (Requisito 3.9)
        Funcionario maisVelho = funcionarios.stream()
                .min((f1, f2) -> f1.getDataNascimento().compareTo(f2.getDataNascimento()))
                .orElse(null);

        if (maisVelho != null) {
            int idade = Period.between(maisVelho.getDataNascimento(), LocalDate.now()).getYears();
            System.out.printf("\n\nFuncionário mais velho: %s, Idade: %d anos%n (Requisito 3.9)", maisVelho.getNome(), idade);
        }

        //Imprimir a lista de funcionários por ordem alfabética (nome) (Requisito 3.10)
        System.out.println("\n\nFuncionários em ordem alfabética: (Requisito 3.10)");

        funcionarios.stream()
                .sorted((f1, f2) -> f1.getNome().compareToIgnoreCase(f2.getNome()))
                .forEach(f -> {
                    System.out.printf("Nome: %s, Data Nascimento: %s, Salário: %s, Função: %s%n",
                            f.getNome(),
                            f.getDataNascimento().format(dateFormatter),
                            currencyFormat.format(f.getSalario()),
                            f.getFuncao());
                });

        //Imprimir o total dos salários dos funcionários (requisito 3.11)
        BigDecimal totalSalarios = funcionarios.stream()
                .map(Funcionario::getSalario)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        System.out.println("\n\nTotal dos salários: " + currencyFormat.format(totalSalarios) + " (Requisito 3.11)");

        //Imprimir quantos salários mínimos ganha cada funcionário, considerando o salário mínimo de R$1212,00 (Requisito 3.12)
        BigDecimal salarioMinimo = new BigDecimal("1212.00");

        System.out.println("\n\nQuantidade de salários mínimos ganhos por funcionário: (requisito 3.12)");

        for (Funcionario f : funcionarios) {
            BigDecimal qtdeSalarios = f.getSalario().divide(salarioMinimo, 2, BigDecimal.ROUND_HALF_UP);
            System.out.printf("Nome: %s, Salários mínimos: %s%n", f.getNome(), qtdeSalarios.toString());
        }

    }
}
