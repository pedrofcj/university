package org.example;

import java.util.Scanner;

public final class Lista04 {
    /*
    1) Faça um algoritmo para receber um número qualquer e informar na tela se o número é par ou é
    ímpar.
     */
    public static void execicio01() {
        Scanner input = new Scanner(System.in);

        System.out.print("Informe um número: ");
        int numero = input.nextInt();

        String resultado = (numero % 2 == 0) ? "par" : "ímpar";
        System.out.println("O número " + numero + " é " + resultado + ".");

        input.close();
    }

    /*
    2) Crie um programa que verifica se um número inteiro informado pelo usuário é divisível por 5.
     */
    public static void execicio02() {
        Scanner input = new Scanner(System.in);

        System.out.print("Informe um número inteiro: ");
        int numero = input.nextInt();

        String resultado = (numero % 5 == 0) ? "é" : "não é";
        System.out.println("O número " + numero + " " + resultado + " divisível por 5.");

        input.close();
    }

    /*
    3) O IMC – Índice de Massa Corporal é um critério da Organização Mundial de Saúde para dar uma
    indicação sobre a condição de peso de uma pessoa adulta. A fórmula é
    IMC = peso / altura²
    Elabore um algoritmo que leia o peso e a altura de um adulto e mostre sua condição de acordo
    com a tabela abaixo:
    Menor que 18,5 Magreza
    Entre 18,5 e 24,9 Normal
    Entre 25,0 e 29,9 Sobrepeso
    Entre 30,0 e 39,9 Obesidade
    Maior que 40,0 Obesidade Grave
     */
    public static void execicio03() {
        Scanner input = new Scanner(System.in);

        System.out.print("Informe o peso (kg): ");
        float peso = input.nextFloat();
        System.out.print("Informe a altura (m): ");
        float altura = input.nextFloat();

        float imc = peso / (altura * altura);

        String condicao;

        if (imc < 18.5f) {
            condicao = "Magreza";
        } else if (imc < 25.0f) {
            condicao = "Normal";
        } else if (imc < 30.0f) {
            condicao = "Sobrepeso";
        } else if (imc < 40.0f) {
            condicao = "Obesidade";
        } else {
            condicao = "Obesidade Grave";
        }

        System.out.println("IMC: " + imc);
        System.out.println("Condição: " + condicao);

        input.close();
    }

    /*
    4) Crie um programa que solicite inicialmente o saldo inicial em euros de uma conta bancária.
    Em seguida, leia um código de operação (caractere) representando uma ação bancária e execute
    a ação correspondente, utilizando a estrutura switch/case:
    'D' para Depósito: solicitar o valor a depositar e atualizar o saldo.
    'S' para Saque: solicitar o valor a sacar e atualizar o saldo, se houver saldo suficiente; caso
    contrário, mostrar mensagem de saldo insuficiente.
    'C' para Consulta de saldo: mostrar o saldo atual.
    'E' para Encerrar a conta: informar que o valor foi sacado e mostrar uma mensagem de
    encerramento da conta.
    O programa deve executar apenas uma operação e terminar. Se a opção digitada for inválida,
    informar ao usuário.
     */
    public static void execicio04() {
        Scanner input = new Scanner(System.in);

        System.out.print("Informe o saldo inicial em euros: ");
        float saldo = input.nextFloat();

        System.out.println("Operações disponíveis:");
        System.out.println("D - Depósito");
        System.out.println("S - Saque");
        System.out.println("C - Consulta de saldo");
        System.out.println("E - Encerrar conta");
        System.out.print("Escolha a operação: ");
        char operacao = input.next().toUpperCase().charAt(0);

        switch (operacao) {
            case 'D':
                System.out.print("Informe o valor a depositar: ");
                float valorDeposito = input.nextFloat();
                saldo += valorDeposito;
                System.out.println("Depósito realizado. Novo saldo: €" + saldo);
                break;
            case 'S':
                System.out.print("Informe o valor a sacar: ");
                float valorSaque = input.nextFloat();
                if (valorSaque <= saldo) {
                    saldo -= valorSaque;
                    System.out.println("Saque realizado. Novo saldo: €" + saldo);
                } else {
                    System.out.println("Saldo insuficiente. Saldo atual: €" + saldo);
                }
                break;
            case 'C':
                System.out.println("Saldo atual: €" + saldo);
                break;
            case 'E':
                System.out.println("Valor sacado: €" + saldo);
                System.out.println("Conta encerrada com sucesso.");
                break;
            default:
                System.out.println("Operação inválida.");
                break;
        }

        input.close();
    }

    /*
    5) Faça um conversor de câmbio de reais/dólares/euros. O usuário deve informar inicialmente a
    cotação de cada moeda em relação ao Euro. Depois apresente o seguinte menu:
    a) Converter de Real para Euro
    b) Converter de Real para Dólar
    c) Converter de Euro para Dólar
    d) Converter de Euro para Real
    e) Converter de Dólar para Euro
    f) Converter de Dólar para Real
    Leia o valor a ser convertido na moeda de origem e imprima na tela a quantidade na moeda
    destino. Execute apenas uma vez.
     */
    public static void execicio05() {
        Scanner input = new Scanner(System.in);

        System.out.print("Informe a cotação do Real em relação ao Euro: ");
        float cotacaoReal = input.nextFloat();
        System.out.print("Informe a cotação do Dólar em relação ao Euro: ");
        float cotacaoDolar = input.nextFloat();

        System.out.println("\nMenu de conversão:");
        System.out.println("a) Converter de Real para Euro");
        System.out.println("b) Converter de Real para Dólar");
        System.out.println("c) Converter de Euro para Dólar");
        System.out.println("d) Converter de Euro para Real");
        System.out.println("e) Converter de Dólar para Euro");
        System.out.println("f) Converter de Dólar para Real");
        System.out.print("Escolha uma opção: ");
        char opcao = input.next().toLowerCase().charAt(0);

        System.out.print("Informe o valor a converter: ");
        float valor = input.nextFloat();

        float resultado;

        switch (opcao) {
            case 'a':
                resultado = valor / cotacaoReal;
                System.out.println(valor + " Reais = " + resultado + " Euros");
                break;
            case 'b':
                resultado = (valor / cotacaoReal) * cotacaoDolar;
                System.out.println(valor + " Reais = " + resultado + " Dólares");
                break;
            case 'c':
                resultado = cotacaoDolar;
                System.out.println(valor + " Euros = " + (valor * resultado) + " Dólares");
                break;
            case 'd':
                resultado = valor * cotacaoReal;
                System.out.println(valor + " Euros = " + resultado + " Reais");
                break;
            case 'e':
                resultado = valor / cotacaoDolar;
                System.out.println(valor + " Dólares = " + resultado + " Euros");
                break;
            case 'f':
                resultado = (valor / cotacaoDolar) * cotacaoReal;
                System.out.println(valor + " Dólares = " + resultado + " Reais");
                break;
            default:
                System.out.println("Opção inválida.");
                break;
        }

        input.close();
    }

    /*
    6) Efetuar a leitura de quatro números inteiros diferentes e identificar o maior e o menor valor.
     */
    public static void execicio06() {
        Scanner input = new Scanner(System.in);

        System.out.print("Informe o primeiro número: ");
        int num1 = input.nextInt();
        System.out.print("Informe o segundo número: ");
        int num2 = input.nextInt();
        System.out.print("Informe o terceiro número: ");
        int num3 = input.nextInt();
        System.out.print("Informe o quarto número: ");
        int num4 = input.nextInt();

        if (num1 == num2 || num1 == num3 || num1 == num4 ||
            num2 == num3 || num2 == num4 || num3 == num4) {
            System.out.println("Erro: Os números devem ser diferentes.");
            input.close();
            return;
        }

        int maior = num1;
        int menor = num1;

        if (num2 > maior) maior = num2;
        if (num3 > maior) maior = num3;
        if (num4 > maior) maior = num4;

        if (num2 < menor) menor = num2;
        if (num3 < menor) menor = num3;
        if (num4 < menor) menor = num4;

        System.out.println("Maior valor: " + maior);
        System.out.println("Menor valor: " + menor);

        input.close();
    }

    /*
    6.2) Versão alternativa do exercício 6 usando array e funções do Java para encontrar
    o maior e menor valor.
     */
    public static void execicio06_2() {
        Scanner input = new Scanner(System.in);

        int[] numeros = new int[4];
        boolean temRepetido = false;

        for (int i = 0; i < numeros.length; i++) {
            System.out.print("Informe o " + (i + 1) + "º número: ");
            numeros[i] = input.nextInt();

            for (int j = 0; j < i; j++) {
                if (numeros[j] == numeros[i]) {
                    temRepetido = true;
                    break;
                }
            }
        }

        if (temRepetido) {
            System.out.println("Erro: Os números devem ser diferentes.");
            input.close();
            return;
        }

        int maior = java.util.Arrays.stream(numeros).max().getAsInt();
        int menor = java.util.Arrays.stream(numeros).min().getAsInt();

        System.out.println("Maior valor: " + maior);
        System.out.println("Menor valor: " + menor);

        input.close();
    }
}
