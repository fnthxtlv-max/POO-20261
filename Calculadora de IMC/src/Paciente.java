import java.util.*;

class Medicion {
    double p, a; String f;
    Medicion(double p, double a, String f){ this.p=p; this.a=a; this.f=f; }
}

public class Paciente {
    String n; int e;
    ArrayList<Medicion> h = new ArrayList<>();

    Paciente(String n, int e){ this.n=n; this.e=e; }

    void registrar(double p, double a, String f){
        h.add(new Medicion(p,a,f));
    }

    double imc(){
        Medicion m = h.get(h.size()-1);
        return m.p/(m.a*m.a);
    }

    String clasificar(double i){
        if(i<18.5) return "Bajo";
        if(i<25) return "Normal";
        if(i<30) return "Sobrepeso";
        return "Obesidad";
    }

    void historial(){
        for(Medicion m:h)
            System.out.println(m.f+" "+m.p);
    }

    void tendencia(){
        if(h.size()<2) return;
        double i=h.get(0).p, f=h.get(h.size()-1).p;
        System.out.println(f>i?"Sube":f<i?"Baja":"Igual");
    }

    public static void main(String[] args){
        Paciente p=new Paciente("Juan",20);
        p.registrar(70,1.75,"01");
        p.registrar(72,1.75,"02");

        double imc=p.imc();
        System.out.println(imc+" "+p.clasificar(imc));
        p.historial();
        p.tendencia();
    }
}
