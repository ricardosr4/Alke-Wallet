import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class CuentaWalletTest {

    @Test
    public void testDepositar() {
        Usuario usuario = new Usuario("Ricardo", "ricardo@correo.cl");
        CuentaWallet cuenta = new CuentaWallet(usuario, 10000, "CLP");

        cuenta.depositar(5000);

        assertEquals(15000, cuenta.getSaldo(), 0.01);
    }

    @Test
    public void testRetirar() {
        Usuario usuario = new Usuario("Ricardo", "ricardo@correo.cl");
        CuentaWallet cuenta = new CuentaWallet(usuario, 10000, "CLP");

        cuenta.retirar(3000);

        assertEquals(7000, cuenta.getSaldo(), 0.01);
    }

    @Test
    public void testConvertirMoneda() {
        Usuario usuario = new Usuario("Ricardo", "ricardo@correo.cl");
        CuentaWallet cuenta = new CuentaWallet(usuario, 100000, "CLP");

        cuenta.convertirMoneda(940, "USD");

        assertEquals(106.38, cuenta.getSaldo(), 0.01);
        assertEquals("USD", cuenta.getMoneda());
    }
}
