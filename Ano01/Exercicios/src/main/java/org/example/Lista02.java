package org.example;

import java.util.Scanner;

public class Lista02 {
    /*
    O restaurante a quilo Bem-Gostoso cobra 21,00 euros por quilo de refeição. Escreva um algoritmo
    que leia o peso do prato montado pelo cliente (em gramas) e imprima o valor a pagar. A balança
    já desconta automaticamente o peso do prato.
    */
    public static void execicio01() {
        Scanner input = new Scanner(System.in);
        float precoKg = 21.00f;

        System.out.print("Informe o peso do prato em gramas: ");
        float pesoGramas = input.nextFloat();

        float pesoKg = pesoGramas / 1000;
        float valorPagar = pesoKg * precoKg;

        System.out.println("O valor a pagar é €" + valorPagar);
        input.close();
    }

    /*
    Faça um algoritmo para ler o salário de um funcionário e aumentá-lo em 15%. Após o aumento,
    desconte 8% de impostos. Imprima o salário inicial, o salário com o aumento e o salário final.
    */
    public static void execicio02() {
        Scanner input = new Scanner(System.in);

        System.out.print("Informe o salário do funcionário: ");
        float salarioInicial = input.nextFloat();

        float salarioComAumento = salarioInicial * 1.15f;
        float salarioFinal = salarioComAumento * 0.92f;

        System.out.println("Salário inicial: €" + salarioInicial);
        System.out.println("Salário com aumento de 15%: €" + salarioComAumento);
        System.out.println("Salário final (após 8% de impostos): €" + salarioFinal);
        input.close();
    }

    /*
    A fábrica de sucos Suco Meu vende seu produto em três formatos: garrafas de 33 cl, de 750 ml e
    de 1,3 litros. Se um comerciante compra uma determinada quantidade de cada formato, faça um
    algoritmo para calcular quantos litros de suco ele comprou.
    */
    public static void execicio03() {
        Scanner input = new Scanner(System.in);

        System.out.print("Quantidade de garrafas de 33cl: ");
        int qtd33cl = input.nextInt();
        System.out.print("Quantidade de garrafas de 750ml: ");
        int qtd750ml = input.nextInt();
        System.out.print("Quantidade de garrafas de 1,3L: ");
        int qtd1_3L = input.nextInt();

        float total33cl = qtd33cl * 0.33f;
        float total750ml = qtd750ml * 0.75f;
        float total1_3L = qtd1_3L * 1.3f;

        float totalLitros = total33cl + total750ml + total1_3L;

        System.out.println("Total de litros comprados: " + totalLitros + "L");
        input.close();
    }

    /*
    O Pedrinho tem um cofrinho com muitas moedas e deseja saber quantos reais conseguiu poupar.
    Faça um algoritmo para ler a quantidade de cada tipo de moeda, e imprimir o valor total
    economizado, em euros. Considere que existam moedas de 1, 2, 5, 10, 20, 50 cêntimos e ainda
    moedas de 1 e de dois euros. Não havendo moeda de um tipo, a quantidade respectiva é zero.
    */
    public static void execicio04() {
        Scanner input = new Scanner(System.in);

        System.out.print("Quantidade de moedas de 1 cêntimo: ");
        int moedas1c = input.nextInt();
        System.out.print("Quantidade de moedas de 2 cêntimos: ");
        int moedas2c = input.nextInt();
        System.out.print("Quantidade de moedas de 5 cêntimos: ");
        int moedas5c = input.nextInt();
        System.out.print("Quantidade de moedas de 10 cêntimos: ");
        int moedas10c = input.nextInt();
        System.out.print("Quantidade de moedas de 20 cêntimos: ");
        int moedas20c = input.nextInt();
        System.out.print("Quantidade de moedas de 50 cêntimos: ");
        int moedas50c = input.nextInt();
        System.out.print("Quantidade de moedas de 1 euro: ");
        int moedas1e = input.nextInt();
        System.out.print("Quantidade de moedas de 2 euros: ");
        int moedas2e = input.nextInt();

        float totalCentimos = moedas1c * 0.01f + moedas2c * 0.02f + moedas5c * 0.05f +
                              moedas10c * 0.10f + moedas20c * 0.20f + moedas50c * 0.50f;
        float totalEuros = moedas1e * 1.0f + moedas2e * 2.0f;
        float total = totalCentimos + totalEuros;

        System.out.println("Total economizado: €" + total);
        input.close();
    }

    /*
    Faça um algoritmo que receba o valor do salário mínimo e o valor do salário recebido por um
    funcionário, calcule e mostre quantos salários mínimos que ganha esse funcionário.
    */
    public static void execicio05() {
        Scanner input = new Scanner(System.in);

        System.out.print("Informe o valor do salário mínimo: ");
        float salarioMinimo = input.nextFloat();
        System.out.print("Informe o salário do funcionário: ");
        float salarioFuncionario = input.nextFloat();

        float quantidadeSalariosMinimos = salarioFuncionario / salarioMinimo;

        System.out.println("O funcionário ganha " + quantidadeSalariosMinimos + " salários mínimos.");
        input.close();
    }

    /*
    Após dois anos de namoro, um casal resolveu morar junto para diminuir as despesas e dividi-las
    de forma equilibrada. Leia a informação do salário de cada um, o total das despesas e calcule o
    percentual e o valor que cada um deve pagar: quem ganha mais, paga mais.
    */
    public static void execicio06() {
        Scanner input = new Scanner(System.in);

        System.out.print("Informe o salário da pessoa 1: ");
        float salario1 = input.nextFloat();
        System.out.print("Informe o salário da pessoa 2: ");
        float salario2 = input.nextFloat();
        System.out.print("Informe o total das despesas: ");
        float totalDespesas = input.nextFloat();

        float salarioTotal = salario1 + salario2;

        float percentual1 = (salario1 / salarioTotal) * 100;
        float percentual2 = (salario2 / salarioTotal) * 100;

        float valor1 = totalDespesas * (salario1 / salarioTotal);
        float valor2 = totalDespesas * (salario2 / salarioTotal);

        System.out.println("Pessoa 1 deve pagar " + percentual1 + "% (€" + valor1 + ")");
        System.out.println("Pessoa 2 deve pagar " + percentual2 + "% (€" + valor2 + ")");
        input.close();
    }
}
