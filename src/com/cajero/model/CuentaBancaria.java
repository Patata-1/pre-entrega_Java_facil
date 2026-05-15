package com.cajero.model;

public class CuentaBancaria {
    private int id;
    private String titular;
    private double saldo;
    private String tipoCuenta; // (si tiene una caja de ahorro o cuenta corriente, por ejemplo)

    public CuentaBancaria(String titular, double saldoInicial, String tipoCuenta) {
        this.titular = titular;
        this.saldo = saldoInicial;
        this.tipoCuenta = tipoCuenta;
    }

    //------------------------------------------ 
    //GETTERS Y SETTERS
    //------------------------------------------
    
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public double getSaldo() { return saldo; }
    public void setSaldo(double saldo) { this.saldo = saldo; }
    public String getTitular() { return titular; }

    @Override
    public String toString() {
        return "CBU: " + id + " | Titular: " + titular + " | Saldo: $" + saldo + " | Tipo: " + tipoCuenta;
    }
}