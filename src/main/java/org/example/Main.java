package org.example;

import excepciones.*;

public class Main {
    public static void main(String[] args) {
        CuentaAhorros ahorros = null;
        CuentaCorriente corriente = null;
        try {
            ahorros = new CuentaAhorros("1234", "Ana", 200);
            corriente = new CuentaCorriente("5678", "Carlos", 1000);
            System.out.println("=== CUENTA DE AHORROS ===");
            ahorros.depositar(300);
            ahorros.retirar(450);
            System.out.println("=== CUENTA CORRIENTE ===");
            corriente.retirar(1200);
            corriente.transferir(300, "9876");
            System.out.println("=== SALDOS FINALES ===");
            System.out.println("Cuenta Ahorros: $" + ahorros.consultarSaldo());
            System.out.println("Cuenta Corriente: $" + corriente.consultarSaldo());
        } catch (IllegalArgumentException | MontoInvalidoException | SaldoInsuficienteException e) {
            System.out.println(e.getMessage());
        }
        System.out.println("=== PRUEBAS DE EXCEPCIONES ===");
        try { new CuentaAhorros("1234", " ", 200); }
        catch (IllegalArgumentException e) { System.out.println("[IllegalArgumentException] " + e.getMessage()); }
        try { new CuentaCorriente("12AB", "Carlos", 1000); }
        catch (IllegalArgumentException e) { System.out.println("[IllegalArgumentException] " + e.getMessage()); }
        if (ahorros != null && corriente != null) {
            try { ahorros.depositar(-50); }
            catch (MontoInvalidoException e) { System.out.println("[MontoInvalidoException] " + e.getMessage()); }
            try { ahorros.retirar(1000); }
            catch (SaldoInsuficienteException e) { System.out.println("[SaldoInsuficienteException] " + e.getMessage()); }
            finally { System.out.println("Saldo ahorros sin cambios: $" + ahorros.consultarSaldo()); }
            try { corriente.retirar(1); }
            catch (SaldoInsuficienteException e) { System.out.println("[SaldoInsuficienteException] " + e.getMessage()); }
            try { corriente.transferir(10, "5678"); }
            catch (IllegalArgumentException e) { System.out.println("[IllegalArgumentException] " + e.getMessage()); }
            catch (SaldoInsuficienteException e) { System.out.println("[SaldoInsuficienteException] " + e.getMessage()); }
        }
        System.out.println("Fin del programa");
    }
}
