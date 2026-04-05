enum EstadoSemaforo {
    ROJO(30){
        public EstadoSemaforo siguiente(){ return VERDE; }
    },
    VERDE(25){
        public EstadoSemaforo siguiente(){ return AMARILLO; }
    },
    AMARILLO(5){
        public EstadoSemaforo siguiente(){ return ROJO; }
    };

    int duracion;

    EstadoSemaforo(int d){ duracion=d; }

    int getDuracion(){ return duracion; }

    public abstract EstadoSemaforo siguiente();
}

class Semaforo {
    EstadoSemaforo actual = EstadoSemaforo.ROJO;

    void simular(int ciclos){
        for(int i=0;i<ciclos;i++){
            System.out.println(actual+" ("+actual.getDuracion()+"s)");
            actual = actual.siguiente();
        }
    }
}

public class Main {
    public static void main(String[] args){
        Semaforo s = new Semaforo();
        s.simular(6);
    }
}
