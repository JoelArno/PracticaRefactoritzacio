import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CompteBancariTest {

    // --- PROVES DEL CONSTRUCTOR ---

    @Test
    public void testCrearCompteValid() {
        CompteBancari compte = new CompteBancari("Joel Arnó", "ES1234567890", 1500.0);
        assertEquals("Joel Arnó", compte.getTitular());
        assertEquals("ES1234567890", compte.getIban());
        assertEquals(15000.0, compte.getSaldo());
    }

    @Test
    public void testConstructorTitularBuitLlançaExcepcio() {
        assertThrows(IllegalArgumentException.class, () -> {
            new CompteBancari("", "ES1234567890", 1000.0);
        });
    }

    @Test
    public void testConstructorIbanBuitLlançaExcepcio() {
        assertThrows(IllegalArgumentException.class, () -> {
            new CompteBancari("Joan", "", 1000.0);
        });
    }

    @Test
    public void testConstructorSaldoNegatiuLlançaExcepcio() {
        assertThrows(IllegalArgumentException.class, () -> {
            new CompteBancari("Joan", "ES1234567890", -50.0);
        });
    }

    // --- PROVES DEL MÈTODE INGRESSAR ---

    @Test
    public void testIngressarQuantitatValida() {
        CompteBancari compte = new CompteBancari("Joan", "ES1234", 1000.0);
        compte.ingressar(500.0);
        assertEquals(1500.0, compte.getSaldo());
    }

    @Test
    public void testIngressarQuantitatNegativaLlançaExcepcio() {
        CompteBancari compte = new CompteBancari("Joan", "ES1234", 1000.0);
        assertThrows(IllegalArgumentException.class, () -> {
            compte.ingressar(-100.0);
        });
    }

    // --- PROVES DEL MÈTODE RETIRAR ---

    @Test
    public void testRetirarQuantitatValida() {
        CompteBancari compte = new CompteBancari("Joan", "ES1234", 1000.0);
        compte.retirar(400.0);
        assertEquals(600.0, compte.getSaldo());
    }

    @Test
    public void testRetirarMesDelSaldoLlançaExcepcio() {
        CompteBancari compte = new CompteBancari("Joan", "ES1234", 500.0);
        assertThrows(IllegalArgumentException.class, () -> {
            compte.retirar(600.0);
        });
    }

    @Test
    public void testRetirarQuantitatNegativaLlançaExcepcio() {
        CompteBancari compte = new CompteBancari("Joan", "ES1234", 1000.0);
        assertThrows(IllegalArgumentException.class, () -> {
            compte.retirar(-50.0);
        });
    }
}