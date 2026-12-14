package simulacro1;

import List.LinkedList;
import List.MyException;
import grafo.GrafoTDA;

public class RedSeguidores {
    
    private static<E> void validar(GrafoTDA<E> g, E v){
        E[] vs = g.vertices();
        boolean esta = false;
        for( int i = 0; i < vs.length && vs[i] != null && !esta; i++ ){
            if (vs[i].equals(v))
                esta = true;
        }
        if (!esta)
            throw new MyException("No existe el usuario");
    }

    private static <E> boolean pertenece(LinkedList<E> L,E x){
        boolean esta = false;
        L.First();
        while (!L.atEnd() && !esta) {
            if (L.getCurrent().equals(x))
                esta = true;
            else
                L.advance();
        }
        return esta;
    } 

    public static <E> LinkedList<E> seguidos(GrafoTDA<E> g, E v){
        validar(g, v);
        LinkedList<E> salida = new LinkedList<E>();
        E[] vs = g.vertices();
        for (int i = 0; i < vs.length && vs[i] != null; i++)
            if(g.existeArista(v, vs[i]))
                salida.addLast(vs[i]);
        return salida;
     }

     public static <E> LinkedList<E> seguidores(GrafoTDA<E> g, E v){
        LinkedList<E> seg = seguidos(g, v);
        LinkedList<E> salida = new LinkedList<E>();
        E[] vs = g.vertices();
        for (int i = 0; i < vs.length && vs[i] != null; i++)
            if(g.existeArista(vs[i], v))
                salida.addLast(vs[i]);
        return salida;
     }

     public static <E> LinkedList<E> mutuos(GrafoTDA<E> g, E v){
        LinkedList<E> seg = seguidos(g, v);
        LinkedList<E> salida = new LinkedList<E>();
        seg.First();
        while (!seg.atEnd()) {
            E w = seg.getCurrent();
            if (g.existeArista(w, v))
                salida.addLast(w);
            seg.advance();
        }
        return salida;
     }

     public static <E> LinkedList<E> recomendados(GrafoTDA<E> g, E v){
        LinkedList<E> seg = seguidos(g,v);
        LinkedList<E> salida = new LinkedList<E>();
        E[] vs = g.vertices();
        seg.First();
        while (!seg.atEnd()) {
            E s = seg.getCurrent();
            for (int i = 0; i < vs.length && vs[i] != null; i++){
                E w = vs[i];
                if(g.existeArista(s, w) && !w.equals(v) && !g.existeArista(v, w) && !pertenece(salida, w))
                    salida.addLast(w);
            }
            seg.advance();
        }
        return salida;
     }
}
