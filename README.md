# Sistema de cuentas bancarias



a) No compila porque el método que implementa la interfaz no puede agregar una excepción checked que la interfaz no declaró

b) MontoInvalidoException hereda de RuntimeException, por eso no es obligatorio capturarla. SaldoInsuficienteException hereda de Exception y se debe capturar o declarar con throws

c) No compila porque Exception también captura SaldoInsuficienteException y el segundo catch queda inalcanzable

d) Porque el saldo solo debe cambiar mediante las operaciones bancarias, respetando sus reglas y validaciones

e) No. Si el constructor lanza una excepción, la expresión new no termina normalmente y no se asigna la referencia a la variable
