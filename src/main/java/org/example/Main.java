package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        ContaBancaria conta = new ContaBancaria();

        Scanner input = new Scanner(System.in);

        System.out.println("Digite o nome do titular: ");
        conta.setTitular(input.nextLine());
        System.out.println("Digite o saldo do titular: ");
        conta.setSaldo(input.nextDouble());
        System.out.println("O numero gerado para a sua conta é: " + conta.getNumeroConta());

        conta.sacar(1.0);
        
        System.out.println(conta.getTitular());
        System.out.println(conta.getSaldo());
        System.out.println(conta.getNumeroConta());


    }
}