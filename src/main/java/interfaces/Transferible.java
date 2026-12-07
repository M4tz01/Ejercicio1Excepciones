package interfaces;

import excepciones.SaldoInsuficienteException;
public interface Transferible {
    void transferir(double monto, String cuentaDestino) throws SaldoInsuficienteException;
}
