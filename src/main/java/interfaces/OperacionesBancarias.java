package interfaces;

import excepciones.SaldoInsuficienteException;
public interface OperacionesBancarias {
    void depositar(double monto);
    void retirar(double monto) throws SaldoInsuficienteException;
    double consultarSaldo();
}
