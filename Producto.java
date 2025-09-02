public class Producto {
    private String nombre;
    private String tipo;
    private int cantidad;
    private int minimo;
    private double precioBase;
    private int vendidos;

    public Producto(String nombre, String tipo, int cantidad, int minimo, double precioBase) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.cantidad = cantidad;
        this.minimo = minimo;
        this.precioBase = precioBase;
        this.vendidos = 0;
    }

    public String getNombre() { return nombre; }
    public String getTipo() { return tipo; }
    public int getCantidad() { return cantidad; }
    public int getMinimo() { return minimo; }
    public double getPrecioBase() { return precioBase; }
    public int getVendidos() { return vendidos; }

    public double getPrecioFinal() {
        switch (tipo.toLowerCase()) {
            case "papeleria": return precioBase * 1.16;
            case "supermercado": return precioBase * 1.04;
            case "drogueria": return precioBase * 1.12;
            default: return precioBase;
        }
    }

    public boolean vender(int unidades) {
        if (unidades <= cantidad) {
            cantidad -= unidades;
            vendidos += unidades;
            return true;
        }
        return false;
    }

    public boolean necesitaPedido() {
        return cantidad <= minimo;
    }

    public void pedir(int unidades) {
        cantidad += unidades;
    }
}
