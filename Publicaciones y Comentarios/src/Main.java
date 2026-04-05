import java.util.*;
import java.time.*;

class Publicacion {
    String autor, contenido;
    ArrayList<Comentario> comentarios = new ArrayList<>();

    Publicacion(String a,String c){
        autor=a; contenido=c;
    }

    // Clase interna
    class Comentario {
        String texto, autorC;
        LocalDateTime fecha;

        Comentario(String t,String a){
            texto=t; autorC=a;
            fecha=LocalDateTime.now();
        }

        void notificarAutor(){
            System.out.println("Notificar a " + Publicacion.this.autor);
        }
    }

    void agregarComentario(String t,String a){
        Comentario c = new Comentario(t,a);
        comentarios.add(c);
        c.notificarAutor();
    }

    void eliminarComentario(int i){
        if(i>=0 && i<comentarios.size())
            comentarios.remove(i);
    }

    void contarComentarios(){
        System.out.println("Total: " + comentarios.size());
    }
}

public class Main {
    public static void main(String[] args){

        Publicacion p = new Publicacion("Juan","Hola");

        p.agregarComentario("Buen post","Ana");
        p.agregarComentario("Me gusta","Luis");

        p.contarComentarios();
    }
}
