import java.util.*;

class Animal {
    String nombre;
    double peso;

    Animal(String n, double p){ nombre=n; peso=p; }

    String hacerSonido(){ return "..."; }
    void alimentar(){ System.out.println(nombre+" comiendo"); }
    double calcularAlimentoDiario(){ return peso*0.03; }
}

class Mamifero extends Animal {
    int gestacion;
    Mamifero(String n,double p,int g){ super(n,p); gestacion=g; }
}

class Ave extends Animal {
    double alas;
    Ave(String n,double p,double a){ super(n,p); alas=a; }
}

class Reptil extends Animal {
    boolean veneno;
    Reptil(String n,double p,boolean v){ super(n,p); veneno=v; }
}

class Leon extends Mamifero {
    Leon(String n,double p){ super(n,p,110); }
    String hacerSonido(){ return "ROAR"; }
    double calcularAlimentoDiario(){ return peso*0.05; }
}

class Aguila extends Ave {
    Aguila(String n,double p){ super(n,p,2); }
    String hacerSonido(){ return "SCREE"; }
}

class Cocodrilo extends Reptil {
    Cocodrilo(String n,double p){ super(n,p,false); }
    String hacerSonido(){ return "GRRR"; }
}

public class Main {
    public static void main(String[] args){

        ArrayList<Animal> zoo = new ArrayList<>();

        zoo.add(new Leon("Simba",200));
        zoo.add(new Aguila("Aquila",5));
        zoo.add(new Cocodrilo("Coco",300));

        for(Animal a : zoo){
            System.out.println(a.nombre+" "+a.hacerSonido());
            a.alimentar();
            System.out.println("Alimento: "+a.calcularAlimentoDiario());
        }
    }
}
