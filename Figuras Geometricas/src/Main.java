import java.util.*;

class Figura {
    String color;
    double calcularArea(){ return 0; }
    double calcularPerimetro(){ return 0; }
}

class Circulo extends Figura {
    double r;
    Circulo(double r){ this.r = r; }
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
    public static void main(String[] args) {

        ArrayList<Figura> figuras = new ArrayList<>();

        figuras.add(new Circulo(5));
        figuras.add(new Rectangulo(3,4));
        figuras.add(new Triangulo(4,3,3,4,5));

        double total = 0;

        for(Figura f : figuras){
            total += f.calcularArea();
        }

        System.out.println("Area total: " + total);
    }
}
