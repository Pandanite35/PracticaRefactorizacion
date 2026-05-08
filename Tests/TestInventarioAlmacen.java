import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import utils.InventarioAlmacen;

public class TestInventarioAlmacen {

    @Test
    public void testCalcularAjusteCategoriaPremium() {
        double valorBase = 100.0;
        double resultado = InventarioAlmacen.calcularAjusteCategoria("premium", valorBase);
        assertEquals(20.0, resultado, 0.01);
    }

    @Test
    public void testCalcularAjusteCategoriaBasica() {
        double valorBase = 100.0;
        double resultado = InventarioAlmacen.calcularAjusteCategoria("basica", valorBase);
        assertEquals(-5.0, resultado, 0.01);
    }

    @Test
    public void testCalcularAjusteCategoriaOtra() {
        double valorBase = 100.0;
        double resultado = InventarioAlmacen.calcularAjusteCategoria("estandar", valorBase);
        assertEquals(0.0, resultado, 0.01);
    }
}
