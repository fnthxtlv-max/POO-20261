import java.util.*;

interface Pagable {
    double calcularMonto();
    boolean procesarPago();
}

interface Imprimible {
    void imprimir();
    String formatear();
}

interface Exportable {
    String exportar(String formato);
    String getFormato();
}

class Factura implements Pagable, Imprimible, Exportable {
    double monto;

    Factura(double m){ monto=m; }

    public double calcularMonto(){ return monto; }

    public boolean procesarPago(){
        System.out.println("Pago realizado");
        return true;
    }

    public void imprimir(){
        System.out.println(formatear());
    }

    public String formatear(){
        return "Factura: $" + monto;
    }

    public String exportar(String f){
        return "Exportado a " + f;
    }

    public String getFormato(){
        return "PDF";
    }
}

public class Main {
    public static void main(String[] args){

        Factura f = new Factura(100);

        // Polimorfismo
        Pagable p = f;
        Imprimible i = f;
        Exportable e = f;

        System.out.println(p.calcularMonto());
        p.procesarPago();

        i.imprimir();

        System.out.println(e.exportar("PDF"));
    }
}