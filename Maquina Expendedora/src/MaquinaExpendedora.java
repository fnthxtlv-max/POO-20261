import java.util.*;

class ProductoVenta {
    String nombre;
    double precio;
    int stock;

    ProductoVenta(String n, double p, int s) {
        nombre = n;
        precio = p;
        stock = s;
    }

    void reducirStock() {
        stock--;
    }
}

public class MaquinaExpendedora {
    ArrayList<ProductoVenta> productos = new ArrayList<>();
    double dineroInsertado = 0;

    void insertarMoneda(double monto) {
        dineroInsertado += monto;
    }

    void seleccionarProducto(int i) {
        if (i >= 0 && i < productos.size()) {
            dispensar(productos.get(i));
        } else {
            System.out.println("Código inválido");
        }
    }

    void dispensar(ProductoVenta p) {
        if (p.stock <= 0) {
            System.out.println("Agotado");
            return;
        }
        if (dineroInsertado < p.precio) {
            System.out.println("Dinero insuficiente");
            return;
        }

        p.reducirStock();
        double cambio = dineroInsertado - p.precio;
        dineroInsertado = 0;

        System.out.println("Entregado: " + p.nombre + " | Cambio: " + cambio);
    }

    double calcularCambio(double precio) {
        return dineroInsertado - precio;
    }

    void recargarStock(int i, int cant) {
        productos.get(i).stock += cant;
    }

    void mostrarInventario() {
        for (int i = 0; i < productos.size(); i++) {
            ProductoVenta p = productos.get(i);
            System.out.println(i + ". " + p.nombre + " $" + p.precio + " Stock:" + p.stock);
        }
    }

    public static void main(String[] args) {
        MaquinaExpendedora m = new MaquinaExpendedora();

        m.productos.add(new ProductoVenta("Gaseosa", 3, 5));
        m.productos.add(new ProductoVenta("Snack", 2, 2));

        m.mostrarInventario();

        m.insertarMoneda(5);
        m.seleccionarProducto(0);
    }
}
