import java.util.*;

class CalculadoraImpuesto {
    String pais;
    double calcularImpuesto(double monto){ return 0; }
}

class ImpuestoMexico extends CalculadoraImpuesto {
    double calcularImpuesto(double m){ return m*0.16; }
}

class ImpuestoEspana extends CalculadoraImpuesto {
    double calcularImpuesto(double m){ return m*0.21; }
}

class ImpuestoUSA extends CalculadoraImpuesto {
    double tasa = 0.08; // variable
    double calcularImpuesto(double m){ return m*tasa; }
}

public class Main {
    public static void main(String[] args){

        ArrayList<CalculadoraImpuesto> lista = new ArrayList<>();

        lista.add(new ImpuestoMexico());
        lista.add(new ImpuestoEspana());
        lista.add(new ImpuestoUSA());

        double monto = 1000;

        for(CalculadoraImpuesto c: lista){
            System.out.println(c.calcularImpuesto(monto));
        }
    }
}
