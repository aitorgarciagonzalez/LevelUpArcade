import static org.junit.Assert.*;
import org.junit.Test;

public class InventarioTest {
    @Test
    public void testCalcularTotal() {
        Inventario inv = new Inventario();
        inv.añadir(new Producto("Laptop", 1000));
        inv.añadir(new Producto("Mouse", 20));
        // Aserción: verifica que el valor esperado (1020) coincida con el real
        assertEquals(1020, inv.getValorTotal()); 
    }
    public void procesarStock(int cantidad) {
        if (validarCantidad(cantidad)) {
            actualizarInventario(cantidad);
        }
    }
}

/**
 * Calcula el total del inventario.
 * @author Tu Nombre
 * @param listaProductos la lista de items actuales.
 * @return la suma total de los precios.
 */