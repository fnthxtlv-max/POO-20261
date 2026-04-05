import java.util.*;

public class Main {
    public static void main(String[] args){

        ArrayList<Double> temps = new ArrayList<>(
                Arrays.asList(28.5,31.2,29.8,33.1,30.5,27.9,35.0)
        );

        double max = Collections.max(temps);
        double min = Collections.min(temps);
        double prom = temps.stream().mapToDouble(Double::doubleValue).average().orElse(0);

        long mayores30 = temps.stream().filter(t -> t > 30).count();

        double primero = temps.get(0);
        double ultimo = temps.get(temps.size()-1);

        String tendencia = ultimo > primero ? "Sube" :
                ultimo < primero ? "Baja" : "Igual";

        System.out.println("Max: "+max);
        System.out.println("Min: "+min);
        System.out.println("Prom: "+prom);
        System.out.println("Dias >30: "+mayores30);
        System.out.println("Tendencia: "+tendencia);
    }
}
