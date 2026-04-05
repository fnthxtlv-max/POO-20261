import java.util.*;

abstract class Envio {
    String origen, destino;
    double peso, distancia;

    Envio(String o,String d,double p,double dis){
        origen=o; destino=d; peso=p; distancia=dis;
    }

    abstract double calcularCosto();
    abstract int calcularTiempoHoras();

    String generarGuia(){
        return "Costo:"+calcularCosto()+" Tiempo:"+calcularTiempoHoras()+"h";
    }
}

class EnvioTerrestre extends Envio {
    EnvioTerrestre(String o,String d,double p,double dis){
        super(o,d,p,dis);
    }
    double calcularCosto(){ return peso*distancia*0.02; }
    int calcularTiempoHoras(){ return (int)(distancia/60); }
}

class EnvioAereo extends Envio {
    EnvioAereo(String o,String d,double p,double dis){
        super(o,d,p,dis);
    }
    double calcularCosto(){ return peso*distancia*0.05; }
    int calcularTiempoHoras(){ return (int)(distancia/800); }
}

class EnvioMaritimo extends Envio {
    EnvioMaritimo(String o,String d,double p,double dis){
        super(o,d,p,dis);
    }
    double calcularCosto(){ return peso*distancia*0.01; }
    int calcularTiempoHoras(){ return (int)(distancia/30); }
}

public class Main {
    public static void main(String[] args){

        ArrayList<Envio> envios = new ArrayList<>();

        envios.add(new EnvioTerrestre("A","B",10,300));
        envios.add(new EnvioAereo("A","C",5,1000));
        envios.add(new EnvioMaritimo("A","D",20,2000));

        for(Envio e:envios){
            System.out.println(e.generarGuia());
        }
    }
}