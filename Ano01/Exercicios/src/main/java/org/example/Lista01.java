package org.example;

import java.util.Scanner;

public final class Lista01 {
    /*
    A imobiliária Imóbilis vende apenas terrenos retangulares. Faça um algoritmo leia as dimensões
    necessárias de um terreno com esse formato em metros, calcule e exiba a área desse terreno em
    metros quadrados.
     */
    public static void execicio01() {
        Scanner input = new Scanner(System.in);
        System.out.print("Informe o comprimento: ");
        float comprimento = input.nextFloat();
        System.out.print("Informe a largura: ");
        float largura = input.nextFloat();
        float area = comprimento * largura;
        System.out.println("A área do terreno é " + area + "m²");
        input.close();
    }

    /*
    Faça um algoritmo para calcular quantas ferraduras são necessárias para equipar todos os cavalos
    comprados para um haras.
     */
    public static void execicio02() {
        Scanner input = new Scanner(System.in);
        System.out.print("Informe o número de cavalos: ");
        int numCavalos = input.nextInt();
        int numFerraduras = numCavalos * 4;
        System.out.println("Serão necessárias " + numFerraduras + " ferraduras.");
        input.close();
    }

    /*
    A padaria Hotpão vende uma certa quantidade de pães e uma quantidade de broas a cada dia.
    Cada pãozinho custa €$ 0,14 e a broa custa 1 euro e vinte cêntimos. Ao final do dia, o dono quer
    saber quanto arrecadou com a venda dos pães e das broas. Faça um algoritmo que leia o número
    de pães e broas vendidos em um dia e calcule o total arrecadado em euros
     */
    public static void execicio03() {
        Scanner input = new Scanner(System.in);
        System.out.print("Informe o número de pães vendidos: ");
        int numPaes = input.nextInt();
        System.out.print("Informe o número de broas vendidas: ");
        int numBroas = input.nextInt();

        float valorPao = 0.14f;
        float valorBroa = 1.20f;

        float totalArrecadado = (numPaes * valorPao) + (numBroas * valorBroa);
        System.out.println("O total arrecadado foi de €" + totalArrecadado);
        input.close();
    }

    /*
    Um motorista deseja colocar no seu tanque X euros de combustível. Escreva um algoritmo para ler
    o preço do litro do combustível e o valor que o motorista tem disponível para abastecer. Calcule a
    quantidade de litros que foram abastecidos com o valor disponível e exiba na tela.
     */
    public static void execicio04() {
        Scanner input = new Scanner(System.in);
        System.out.print("Informe o preço do litro do combustível: ");
        float precoLitro = input.nextFloat();
        System.out.print("Informe o valor disponível para abastecer: ");
        float valorDisponivel = input.nextFloat();

        float litrosAbastecidos = valorDisponivel / precoLitro;
        System.out.println("Foram abastecidos " + litrosAbastecidos + " litros de combustível.");
        input.close();
    }

    /*
    Faça um algoritmo que leia a altura de uma pessoa em centímetros e imprima o resultado em
    metros.
     */
    public static void execicio05() {
        Scanner input = new Scanner(System.in);
        System.out.print("Informe a altura em centímetros: ");
        float alturaCm = input.nextFloat();
        float alturaM = alturaCm / 100;
        System.out.println("A altura em metros é: " + alturaM + "m");
        input.close();
    }

    /*
    Faça um algoritmo que leia o tempo em minutos e escreva o tempo equivalente em segundos na
    tela.
     */
    public static void execicio06() {
        Scanner input = new Scanner(System.in);
        System.out.print("Informe o tempo em minutos: ");
        int tempoMin = input.nextInt();
        float tempoSegundos = tempoMin * 60;

        System.out.println("O tempo em segundos é " +  tempoSegundos);
        input.close();
    }

    /*
    Durante uma liquidação uma loja resolveu dar quinze por cento de desconto nas compras feitas
    pelos clientes. Faça um programa que leia o valor total da compra e escreva o valor da compra com
    o desconto.
     */
    public static void execicio07() {
        Scanner input = new Scanner(System.in);
        System.out.print("Informe o valor total da compra: ");
        float valorTotal = input.nextFloat();

        float valorComDesconto = valorTotal * 0.85f;

        System.out.println("O valor com desconto é de €" + valorComDesconto);
        input.close();
    }

    /*
    O lojista gostou tanto do seu programa anterior que encomendou outro. Dessa vez ele quer que
    você calcule quanto cada cliente gastou na loja apenas informando o número de camisetas, calças
    e cintos comprados. As camisetas custam € 10, as calças 35 euros e os cintos 15 euros. Some o
    valor da compra e ao final dê um desconto de 10 por cento sobre o total. Exiba na tela o valor total
    sem desconto, o valor do desconto e o valor final da compra com o desconto aplicado
     */
    public static void execicio08() {
        Scanner input = new Scanner(System.in);
        short valorCamiseta = 10;
        short valorCalca = 35;
        short valorCinto = 15;

        System.out.print("Informe a quantidade de camisetas: ");
        int quantidadeCamiseta = input.nextInt();
        System.out.print("Informe a quantidade de calca: ");
        int quantidadeCalcas = input.nextInt();
        System.out.print("Informe a quantidade de cintos ");
        int quantidadeCintos = input.nextInt();

        int valorTotalCamisetas = quantidadeCamiseta * valorCamiseta;
        int valorTotalCalca = quantidadeCalcas * valorCalca;
        int valorTotalCinto = quantidadeCintos * valorCinto;

        int valorTotalCompra = valorTotalCamisetas + valorTotalCalca + valorTotalCinto;
        float valorDesconto = valorTotalCompra * 0.1f;
        float valorFinal = valorTotalCompra - valorDesconto;

        System.out.println("O valor total da compra é de €" + valorTotalCompra);
        System.out.println("O valor do desconto é de €" + valorDesconto);
        System.out.println("O valor final com desconto aplicado é de €" + valorFinal);
        input.close();
    }
}
