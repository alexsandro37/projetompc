/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.ulbra.projeto;

/**
 *
 * @author aluno.saolucas
 */
public class conta {private String conta;
    private String banco;
    private double saldo;

    public conta() {
        this.saldo = 50;
    }

    public String getConta() {
        return conta;
    }

    public String getBanco() {
        return banco;
    }

    public void setBanco(String banco) {
        this.banco = banco;
    }

    public double getSaldo() {
        return saldo;
    }

    public void SetSaldo(double saldo) {
        this.saldo = saldo;
    }

    public void sacar(double valor) {
        if (valor <= saldo) {
            saldo = saldo - valor;
        } else {
            JOptionPane.showMessageDialog(null, "saldo insuficiente!");
        }
    }

    public void depositar(double valor) {
        if (valor > 0) {
            saldo = saldo + valor;
        } else {
            JOptionPane.showMessageDialog(null, "valores positivos");
        }

    }

    public String toString() {
        return " conta: " + conta
                + " nBanco:" + banco
                + " nSaldo: R$" + saldo;
    }

}
    

