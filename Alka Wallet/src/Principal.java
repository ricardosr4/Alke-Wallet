import java.util.Scanner;

public class Principal {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);

        System.out.println("=== Bienvenido a Alke Wallet ===");

        System.out.print("Ingrese nombre del usuario: ");
        String nombre = teclado.nextLine();

        System.out.print("Ingrese correo del usuario: ");
        String correo = teclado.nextLine();

        System.out.print("Ingrese moneda inicial, por ejemplo CLP o USD: ");
        String monedaInicial = teclado.next();

        System.out.print("Ingrese saldo inicial: ");
        double saldoInicial = teclado.nextDouble();

        Usuario usuario = new Usuario(nombre, correo);

        CuentaWallet cuenta = new CuentaWallet(usuario, saldoInicial, monedaInicial);

        System.out.println();
        System.out.println("Cuenta creada correctamente");
        cuenta.mostrarSaldo();

        System.out.print("Ingrese monto a depositar: ");
        double montoDeposito = teclado.nextDouble();

        cuenta.depositar(montoDeposito);

        System.out.println();
        System.out.println("Despues del deposito:");
        cuenta.mostrarSaldo();

        System.out.print("Ingrese monto a retirar: ");
        double montoRetiro = teclado.nextDouble();

        cuenta.retirar(montoRetiro);

        System.out.println();
        System.out.println("Despues del retiro:");
        cuenta.mostrarSaldo();

        System.out.print("Ingrese nueva moneda: ");
        String nuevaMoneda = teclado.next();

        System.out.print("Ingrese valor de 1 " + nuevaMoneda + " en " + cuenta.getMoneda() + ": ");
        double valorMoneda = teclado.nextDouble();

        cuenta.convertirMoneda(valorMoneda, nuevaMoneda);

        System.out.println();
        System.out.println("Despues de convertir moneda:");
        cuenta.mostrarSaldo();

        teclado.close();
    }

}
