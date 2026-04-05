import java.util.*;

enum EstadoPedido {
    PENDIENTE("Esperando", "#FFA500"),
    CONFIRMADO("Confirmado", "#2196F3"),
    EN_PREPARACION("Preparando", "#9C27B0"),
    ENVIADO("En camino", "#4CAF50"),
    ENTREGADO("Entregado", "#00BCD4"),
    CANCELADO("Cancelado", "#F44336");

    String desc, color;

    EstadoPedido(String d, String c){
        desc=d; color=c;
    }

    String getDescripcion(){ return desc; }

    // Validar transiciones
    boolean puedeTransicionarA(EstadoPedido e){
        return switch(this){
            case PENDIENTE -> e==CONFIRMADO || e==CANCELADO;
            case CONFIRMADO -> e==EN_PREPARACION || e==CANCELADO;
            case EN_PREPARACION -> e==ENVIADO;
            case ENVIADO -> e==ENTREGADO;
            default -> false;
        };
    }
}

class Pedido {
    EstadoPedido estado = EstadoPedido.PENDIENTE;

    void cambiarEstado(EstadoPedido nuevo){
        if(estado.puedeTransicionarA(nuevo)){
            estado = nuevo;
            System.out.println("Estado: "+estado);
        } else {
            System.out.println("Transición no válida");
        }
    }
}

public class Main {
    public static void main(String[] args){

        Pedido p = new Pedido();

        p.cambiarEstado(EstadoPedido.CONFIRMADO);
        p.cambiarEstado(EstadoPedido.EN_PREPARACION);
        p.cambiarEstado(EstadoPedido.ENVIADO);
        p.cambiarEstado(EstadoPedido.ENTREGADO);
    }
}
