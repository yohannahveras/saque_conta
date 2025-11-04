package entities;

import exceptions.RegraNegocio;

public class Conta {
    private int numero;
    private String titular;
    private double saldo;
    private double limiteSaque;

    public Conta() {
    }

    public Conta(int numero, String titular, double saldo, double limiteSaque) {
        this.numero = numero;
        this.titular = titular;
        this.saldo = saldo;
        this.limiteSaque = limiteSaque;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public double getSaldo() {
        return saldo;
    }

    public double getLimiteSaque() {
        return limiteSaque;
    }

    public void setLimiteSaque(double limiteSaque) {
        this.limiteSaque = limiteSaque;
    }

    public void deposito(double quantia){
        saldo += quantia;
    }

    public void saque(double quantia){
        validarSaque(quantia);
        saldo -= quantia;
    }

    private void validarSaque(double quantia) {
        if (quantia > getLimiteSaque()) {
            throw new RegraNegocio("Erro: A quantia excede o limite de saque.");
        }
        else if (quantia > getSaldo()) {
            throw new RegraNegocio("Erro: saldo insuficiente.");
        }
    }
}
