
public interface OperacionesCuenta {
	
	void depositar(double monto);

    void retirar(double monto);

    void convertirMoneda(double valorMoneda, String nuevaMoneda);

    void mostrarSaldo();

}
