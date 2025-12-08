package org.example;

public class ContaPoupanca extends ContaBancaria{

    @Override
    public void sacar(Double valor) {

        Double taxa = 0.50;

        Double valorTotal = valor + taxa;

        System.out.println("Aplicando taxa de saque na poupança: " + taxa);

        super.sacar(valorTotal);

    }

}
