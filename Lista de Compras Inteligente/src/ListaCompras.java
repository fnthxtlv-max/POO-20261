import java.util.*;

public class ListaCompras {
    ArrayList<String> productos = new ArrayList<>();

    void agregarProducto(String p) {
        if (productos.contains(p)) {
            System.out.println("¡Ya existe, pero se agregará igual!");
        }
        productos.add(p);

    }

    void eliminarProducto(String p) {
        productos.remove(p); // elimina solo uno
    }

    void buscarProducto(String p) {
        System.out.println(productos.contains(p) ? "Existe" : "No existe");
    }

    void contarProductos() {
        System.out.println("Total: " + productos.size());
    }

    void ordenarAlfabeticamente() {
        Collections.sort(productos);
        System.out.println(productos);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ListaCompras l = new ListaCompras();
        int op;

        do {
            System.out.println("1.Agregar 2.Eliminar 3.Buscar 4.Contar 5.Mostrar 6.Salir");
            op = sc.nextInt(); sc.nextLine();

            if (op == 1) l.agregarProducto(sc.nextLine());
            if (op == 2) l.eliminarProducto(sc.nextLine());
            if (op == 3) l.buscarProducto(sc.nextLine());
            if (op == 4) l.contarProductos();
            if (op == 5) l.ordenarAlfabeticamente();

        } while (op != 6);
    }
}