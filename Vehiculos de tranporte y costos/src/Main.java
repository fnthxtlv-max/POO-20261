import java.util.*;

class Vehiculo {
    String marca, modelo;
    int capacidad;
    double consumo; // km por litro

    Vehiculo(String m, String mo, int c, double con){
        marca=m; modelo=mo; capacidad=c; consumo=con;
    }

    double costoViaje(double km, double precio){
        return (km/consumo)*precio;
    }

    String descripcion(){
        return marca+" "+modelo+" Cap:"+capacidad;
    }
}

class Automovil extends Vehiculo {
    int puertas;
    Automovil(String m,String mo,int c,double con,int p){
        super(m,mo,c,con);
        puertas=p;
    }
}

class Autobus extends Vehiculo {
    int pisos;
    Autobus(String m,String mo,double con,int pisos){
        super(m,mo,pisos*40,con);
        this.pisos=pisos;
    }
}

class Motocicleta extends Vehiculo {
    int cc;
    Motocicleta(String m,String mo,double con,int cc){
        super(m,mo,2,con);
        this.cc=cc;
    }
}

public class Main {
    public static void main(String[] args){

        ArrayList<Vehiculo> flota = new ArrayList<>();

        flota.add(new Automovil("Toyota","Corolla",5,15,4));
        flota.add(new Autobus("Volvo","Bus",5,2));
        flota.add(new Motocicleta("Yamaha","R15",30,150));

        double km=100, precio=5, totalCap=0;

        for(Vehiculo v:flota){
            System.out.println(v.descripcion());
            System.out.println("Costo: "+v.costoViaje(km,precio));
            totalCap += v.capacidad;
        }

        System.out.println("Capacidad total: "+totalCap);
    }
}
