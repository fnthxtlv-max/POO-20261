import java.util.*;

class Producto {
    String nombre;
    double precio;
    int cantidad;
    String categoria;

    Producto(String n, double p, int c, String cat) {
        nombre = n;
        precio = p;
        cantidad = c;
        categoria = cat;
    }
}

public class Carrito {
    ArrayList<Producto> carrito = new ArrayList<>();

    void agregarAlCarrito(Producto p) {
        carrito.add(p);
    }

    void eliminarDelCarrito(String nombre) {
        carrito.removeIf(p -> p.nombre.equalsIgnoreCase(nombre));
    }

    double calcularSubtotal() {
        return carrito.stream()
                .mapToDouble(p -> p.precio * p.cantidad)
                .sum();
    }

    double aplicarDescuento(double porcentaje) {
        double subtotal = calcularSubtotal();
        return subtotal - (subtotal * porcentaje / 100);
    }

    void mostrarResumen() {
        for (Producto p : carrito) {
            System.out.println(p.nombre + " x" + p.cantidad + " = " + (p.precio * p.cantidad));
        }
        System.out.println("Total: " + calcularSubtotal());
    }

    void filtrarPorCategoria(String cat) {
        for (Producto p : carrito) {
            if (p.categoria.equalsIgnoreCase(cat)) {
                System.out.println(p.nombre);
            }
        }
    }

    public static void main(String[] args) {
        Carrito c = new Carrito();

        c.agregarAlCarrito(new Producto("Leche", 4.5, 2, "Comida"));
        c.agregarAlCarrito(new Producto("Laptop", 2500, 1, "Tecnologia"));

        c.mostrarResumen();

        System.out.println("Con descuento: " + c.aplicarDescuento(10));

        System.out.println("Categoria comida:");
        c.filtrarPorCategoria("Comida");
    }
}
