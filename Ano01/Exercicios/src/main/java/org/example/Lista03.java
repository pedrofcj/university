package org.example;

import java.util.Scanner;

public final class Lista03 {
    /*
    1) Implementar um programa que calcula o desconto previdenciário de um funcionário. O programa
    deve, dado um salário, retornar o valor do desconto proporcional ao mesmo. O cálculo de
    desconto segue a seguinte regra: o desconto deve ser de 11% do valor do salário, entretanto, o
    valor máximo de desconto é 121 euros. Sendo assim, ou o método retorna 11% sobre o salário
    ou 121 euros.
    */
    public static void execicio01() {
        Scanner input = new Scanner(System.in);

        System.out.print("Informe o salário: ");
        float salario = input.nextFloat();

        float desconto = salario * 0.11f;

        if (desconto > 121) {
            desconto = 121;
        }

        System.out.println("O valor do desconto previdenciário é €" + desconto);
        input.close();
    }

    /*
    2) Um comerciante comprou um produto e quer vendê-lo com lucros diferentes dependendo do
    valor da compra. Ele quer um lucro de 45% se o valor da compra for menor do que 20 euros,
    35% se o preço for de até 50 euros e lucro de 25% se valor for maior. Entrar com o valor do
    produto e imprimir na tela o valor de venda.
    */
    public static void execicio02() {
        Scanner input = new Scanner(System.in);

        System.out.print("Informe o valor de compra do produto: ");
        float valorCompra = input.nextFloat();

        float valorVenda;

        if (valorCompra < 20) {
            valorVenda = valorCompra * 1.45f;
        } else if (valorCompra <= 50) {
            valorVenda = valorCompra * 1.35f;
        } else {
            valorVenda = valorCompra * 1.25f;
        }

        System.out.println("O valor de venda é €" + valorVenda);
        input.close();
    }

    /*
    3) Tendo como dados de entrada a altura e o gênero de uma pessoa, construa um algoritmo que
    calcule seu peso ideal, utilizando as seguintes fórmulas:
    - para homens: (72.7 * h) - 58
    - para mulheres: (62.1 * h) - 44.7
    */
    public static void execicio03() {
        Scanner input = new Scanner(System.in);

        System.out.print("Informe a altura em metros: ");
        float altura = input.nextFloat();
        System.out.print("Informe o gênero (M/F): ");
        String genero = input.next();

        float pesoIdeal;

        if (genero.equalsIgnoreCase("M")) {
            pesoIdeal = (72.7f * altura) - 58;
        } else {
            pesoIdeal = (62.1f * altura) - 44.7f;
        }

        System.out.println("O peso ideal é " + pesoIdeal + " kg");
        input.close();
    }

    /*
    4) Crie um programa para informar quais e quantas notas são necessárias para entregar o mínimo
    de cédulas para um determinado valor informado pelo usuário considerando notas de 100, 50,
    20, 10 e 5 euros. Seu programa deve mostrar apenas as notas utilizadas. Por exemplo, ao
    solicitar 35 euros, o programa deve informar apenas a seguinte informação (note que não foram
    exibidas informações sobre as demais cédulas):
    1 nota(s) de 20 euros.
    1 nota(s) de 10 euros.
    1 nota(s) de 5 euros.
    */
    public static void execicio04() {
        Scanner input = new Scanner(System.in);

        System.out.print("Informe o valor em euros: ");
        int valor = input.nextInt();

        int notas100 = valor / 100;
        valor = valor % 100;

        int notas50 = valor / 50;
        valor = valor % 50;

        int notas20 = valor / 20;
        valor = valor % 20;

        int notas10 = valor / 10;
        valor = valor % 10;

        int notas5 = valor / 5;

        if (notas100 > 0) {
            System.out.println(notas100 + " nota(s) de 100 euros.");
        }
        if (notas50 > 0) {
            System.out.println(notas50 + " nota(s) de 50 euros.");
        }
        if (notas20 > 0) {
            System.out.println(notas20 + " nota(s) de 20 euros.");
        }
        if (notas10 > 0) {
            System.out.println(notas10 + " nota(s) de 10 euros.");
        }
        if (notas5 > 0) {
            System.out.println(notas5 + " nota(s) de 5 euros.");
        }
        input.close();
    }

    /*
    5) A confederação portuguesa de natação irá promover eliminatórias para o próximo mundial.
    Fazer um algoritmo que receba a idade de um nadador e imprima a sua categoria segundo a
    tabela a seguir:
    Categoria | Idade
    Infantil A | 5-7 anos
    Infantil B | 8-10 anos
    Juvenil A | 11-13 anos
    Juvenil B | 14-17 anos
    Sênior | Maiores de 18 anos
    */
    public static void execicio05() {
        Scanner input = new Scanner(System.in);

        System.out.print("Informe a idade do nadador: ");
        int idade = input.nextInt();

        String categoria;

        if (idade >= 5 && idade <= 7) {
            categoria = "Infantil A";
        } else if (idade >= 8 && idade <= 10) {
            categoria = "Infantil B";
        } else if (idade >= 11 && idade <= 13) {
            categoria = "Juvenil A";
        } else if (idade >= 14 && idade <= 17) {
            categoria = "Juvenil B";
        } else if (idade >= 18) {
            categoria = "Sênior";
        } else {
            categoria = "Idade inválida para competição";
        }

        System.out.println("Categoria: " + categoria);
        input.close();
    }

    /*
    6) Elabore um algoritmo que calcule o que deve ser pago por um produto, considerando o preço
    normal de etiqueta e a escolha da condição de pagamento. Utilize os códigos da tabela a seguir
    para ler qual a condição de pagamento escolhida e efetuar o cálculo adequado.
    1 - À vista em dinheiro, recebe 10% de desconto
    2 - À vista no cartão de débito, preço normal da etiqueta
    3 - Em duas vezes, preço normal de etiqueta mais juros de 10%
    4 - Em três vezes, preço normal de etiqueta mais juros de 15%
    */
    public static void execicio06() {
        Scanner input = new Scanner(System.in);

        System.out.print("Informe o preço do produto: ");
        float preco = input.nextFloat();

        System.out.println("Condições de pagamento:");
        System.out.println("1 - À vista em dinheiro (10% de desconto)");
        System.out.println("2 - À vista no cartão de débito (preço normal)");
        System.out.println("3 - Em duas vezes (10% de juros)");
        System.out.println("4 - Em três vezes (15% de juros)");
        System.out.print("Escolha a condição: ");
        int condicao = input.nextInt();

        float valorFinal;
        float parcela;

        switch (condicao) {
            case 1:
                valorFinal = preco * 0.90f;
                System.out.println("Valor a pagar: €" + valorFinal);
                break;
            case 2:
                valorFinal = preco;
                System.out.println("Valor a pagar: €" + valorFinal);
                break;
            case 3:
                valorFinal = preco * 1.10f;
                parcela = valorFinal / 2;
                System.out.println("Valor total: €" + valorFinal + " (2x de €" + parcela + ")");
                break;
            case 4:
                valorFinal = preco * 1.15f;
                parcela = valorFinal / 3;
                System.out.println("Valor total: €" + valorFinal + " (3x de €" + parcela + ")");
                break;
            default:
                System.out.println("Condição de pagamento inválida.");
                break;
        }
        input.close();
    }
}