import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Tienda {
    private List<Producto> productos = new ArrayList<>();
    private double dineroTotal = 0;
    private int totalUnidadesVendidas = 0;

    public void agregarProducto(Producto p) {
        productos.add(p);
    }

    public List<Producto> getProductos() {
        return productos;
    }

    public boolean venderProducto(String nombre, int unidades) {
        for (Producto p : productos) {
            if (p.getNombre().equalsIgnoreCase(nombre)) { // <-- use getNombre()
                if (p.vender(unidades)) {
                    dineroTotal += unidades * p.getPrecioFinal();
                    totalUnidadesVendidas += unidades;
                    return true;
                }
            }
        }
        return false;
    }

    public void hacerPedido(String nombre, int unidades) {
        for (Producto p : productos) {
            if (p.getNombre().equalsIgnoreCase(nombre) && p.necesitaPedido()) {
                p.pedir(unidades);
                return;
            }
        }
    }

    public Producto masVendido() {
        return productos.stream()
                .max(Comparator.comparingInt(Producto::getVendidos))
                .orElse(null);
    }

    public Producto menosVendido() {
        return productos.stream()
                .min(Comparator.comparingInt(Producto::getVendidos))
                .orElse(null);
    }

    public double getDineroTotal() {
        return dineroTotal;
    }

    public double promedioVentas() {
        return totalUnidadesVendidas > 0 ? dineroTotal / totalUnidadesVendidas : 0;
    }
}