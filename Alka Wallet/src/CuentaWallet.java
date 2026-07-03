
public class CuentaWallet implements OperacionesCuenta {

    private Usuario usuario;
    private double saldo;
    private String moneda;

    public CuentaWallet() {
    }

    public CuentaWallet(Usuario usuario, double saldo, String moneda) {
        this.usuario = usuario;
        this.saldo = saldo;
        this.moneda = moneda;
    }

    public void depositar(double monto) {
        saldo = saldo + monto;
    }

    public void retirar(double monto) {
        saldo = saldo - monto;
    }

    public void convertirMoneda(double valorMoneda, String nuevaMoneda) {
        saldo = saldo / valorMoneda;
        moneda = nuevaMoneda;
    }

    public void mostrarSaldo() {
        System.out.println("Usuario: " + usuario.getNombre());
        System.out.println("Correo: " + usuario.getCorreo());
        System.out.println("Saldo actual: " + saldo + " " + moneda);
        System.out.println("-----------------------------------");
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public double getSaldo() {
        return saldo;
    }

    public String getMoneda() {
        return moneda;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public void setMoneda(String moneda) {
        this.moneda = moneda;
    }
}
