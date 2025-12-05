package org.example;

import java.util.Random;

public class ContaBancaria {

    private Integer numeroConta;
    private String titular;
    private Double saldo;

    public ContaBancaria() {
        Random gerador = new Random();

        this.numeroConta = gerador.nextInt(10000);
    }

    public Integer getNumeroConta() {
        return numeroConta;
    }

    public void setNumeroConta(Integer numeroConta) {
        this.numeroConta = numeroConta;
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public Double getSaldo() {
        return saldo;
    }

    public void setSaldo(Double saldo) {
        this.saldo = saldo;
    }

    public void depositar(Double valor) {
        this.saldo += valor;

        if(valor < 0)  throw new IllegalArgumentException("Você não pode depositar um valor negativo!");

        System.out.println("O valor de " + valor + " foi depositado com sucesso!");
    }

    public void sacar(Double valor) {
        this.saldo -= valor;

        if(valor > saldo) throw new IllegalArgumentException("Você não pode sacar um valor maior que o saldo");
        if(valor < 0)  throw new IllegalArgumentException("Você não pode sacar um valor negativo!");

        System.out.println("O valor de " + valor + " foi sacado com sucesso!");
    }
}
