import java.util.*;

abstract class Figura {
    String color;

    abstract double calcularArea();
    abstract double calcularPerimetro();

    String descripcion(){
        return color + " Area:" + calcularArea();
    }
}

class Circulo extends Figura {
    double r;
    Circulo(double r){ this.r=r; }
    double calcularArea(){ return Math.PI*r*r; }
    double calcularPerimetro(){ return 2*Math.PI*r; }
}

class Rectangulo extends Figura {
    double b,h;
    Rectangulo(double b,double h){ this.b=b; this.h=h; }
    double calcularArea(){ return b*h; }
    double calcularPerimetro(){ return 2*(b+h); }
}

class Triangulo extends Figura {
    double b,h,l1,l2,l3;
    Triangulo(double b,double h,double l1,double l2,double l3){
        this.b=b; this.h=h; this.l1=l1; this.l2=l2; this.l3=l3;
    }
    double calcularArea(){ return (b*h)/2; }
    double calcularPerimetro(){ return l1+l2+l3; }
}

public class Main {
    public static void main(String[] args){

        ArrayList<Figura> figs = new ArrayList<>();

        figs.add(new Circulo(5));
        figs.add(new Rectangulo(3,4));
        figs.add(new Triangulo(4,3,3,4,5));

        for(Figura f:figs){
            System.out.println(f.descripcion());
        }

        // Figura f = new Figura(); ❌ ERROR (abstracta)
    }
}