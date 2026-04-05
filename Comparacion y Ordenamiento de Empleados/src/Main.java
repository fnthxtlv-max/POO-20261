import java.util.*;

class Empleado implements Comparable<Empleado> {
    String nombre;
    double salario;
    int anios;

    Empleado(String n,double s,int a){
        nombre=n; salario=s; anios=a;
    }

    // Orden natural: salario
    public int compareTo(Empleado o){
        return Double.compare(this.salario, o.salario);
    }

    public String toString(){
        return nombre+" $"+salario+" "+anios+"a";
    }
}

public class Main {
    public static void main(String[] args){

        ArrayList<Empleado> lista = new ArrayList<>();

        lista.add(new Empleado("Juan",2000,5));
        lista.add(new Empleado("Ana",3000,2));
        lista.add(new Empleado("Luis",1500,8));

        // 1. Orden por salario (Comparable)
        Collections.sort(lista);
        System.out.println("Salario: " + lista);

        // 2. Orden por nombre (Comparator)
        Collections.sort(lista, (a,b)->a.nombre.compareTo(b.nombre));
        System.out.println("Nombre: " + lista);

        // 3. Orden por antigüedad (Comparator)
        Collections.sort(lista, (a,b)->a.anios-b.anios);
        System.out.println("Antigüedad: " + lista);
    }
}
