package org.example;

import excepciones.*;
import interfaces.*;

public class CuentaCorriente implements OperacionesBancarias, Transferible {
    private String numeroCuenta, titular;
    private double saldo;
    private static final double SOBREGIRO = 500;

    public CuentaCorriente(String numeroCuenta, String titular, double saldoInicial) {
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
        validarSaldo(monto);
        saldo -= monto;
        System.out.println("Retiro: $" + monto + " - Saldo: $" + saldo + (saldo < 0 ? " (Sobregiro usado)" : ""));
    }
    private void validarSaldo(double monto) throws SaldoInsuficienteException {
        if (saldo - monto < -SOBREGIRO) {
            throw new SaldoInsuficienteException("Sobregiro excedido en cuenta " + numeroCuenta + ": saldo $" + saldo + ", límite -$" + SOBREGIRO);
        }
    }

    @Override
    public void transferir(double monto, String cuentaDestino) throws SaldoInsuficienteException {
        validarMonto(monto);
        if (cuentaDestino == null || !cuentaDestino.matches("[0-9]{4}")) {
            throw new IllegalArgumentException("El número de cuenta debe tener 4 dígitos: " + cuentaDestino);
        }
        if (numeroCuenta.equals(cuentaDestino)) {
            throw new IllegalArgumentException("No se puede transferir a la misma cuenta");
        }
        validarSaldo(monto);
        saldo -= monto;
        System.out.println("Transferencia: $" + monto + " a cuenta " + cuentaDestino + " - Saldo: $" + saldo);
    }
}
