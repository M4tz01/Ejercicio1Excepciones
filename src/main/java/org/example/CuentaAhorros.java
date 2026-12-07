package org.example;

import excepciones.*;
import interfaces.*;

public class CuentaAhorros implements OperacionesBancarias {
    private String numeroCuenta, titular;
    private double saldo;
    private static final double SALDO_MINIMO_SIN_COMISION = 100;
    private static final double COMISION = 5;

    public CuentaAhorros(String numeroCuenta, String titular, double saldoInicial) {
        setNumeroCuenta(numeroCuenta);
        setTitular(titular);
        if (saldoInicial < 0) {
            throw new IllegalArgumentException("El saldo inicial no puede ser negativo: " + saldoInicial);
        }
        saldo = saldoInicial;
    }

    public void setNumeroCuenta(String numeroCuenta) {
        if (numeroCuenta == null || !numeroCuenta.matches("[0-9]{4}")) {
            throw new IllegalArgumentException("El número de cuenta debe tener 4 dígitos: " + numeroCuenta);
        }
        this.numeroCuenta = numeroCuenta;
    }

    public void setTitular(String titular) {
        if (titular == null || titular.trim().isEmpty()) {
            throw new IllegalArgumentException("El titular no puede estar vacío");
        }
        this.titular = titular;
    }

    private void validarMonto(double monto) {
        if (monto <= 0) {
            throw new MontoInvalidoException("El monto debe ser mayor que cero: " + monto);
        }
    }

    @Override
    public void depositar(double monto) {
        validarMonto(monto);
        saldo += monto;
        System.out.println("Depósito: $" + monto + " - Saldo: $" + saldo);
    }

    @Override
    public double consultarSaldo() { return saldo; }

    @Override
    public void retirar(double monto) throws SaldoInsuficienteException {
        validarMonto(monto);
        double comision = 0;
        if (saldo - monto < SALDO_MINIMO_SIN_COMISION) { comision = COMISION; }
        if (saldo < monto + comision) {
            throw new SaldoInsuficienteException("Saldo insuficiente en cuenta " + numeroCuenta + ": saldo $" + saldo + ", se requieren $" + (monto + comision) + (comision > 0 ? " (incluye comisión)" : ""));
        }
        saldo -= monto;
        System.out.println("Retiro: $" + monto + " - Saldo: $" + saldo);
        if (comision > 0) {
            saldo -= comision;
            System.out.println("Comisión aplicada: $" + comision + " - Saldo: $" + saldo);
        }
    }
    
}
