package com.mycompany.unittestingproject;

public class BankAccount {
    private double saldo;

    public void deposit(double jumlah) {
        saldo += jumlah;
    }

    public void withdraw(double jumlah) {
        if (jumlah > saldo) {
            throw new IllegalArgumentException("Saldo tidak cukup");
        }
        saldo -= jumlah;
    }

    public double getSaldo() {
        return saldo;
    }
}