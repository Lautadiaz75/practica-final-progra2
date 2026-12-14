package simulacro1;

import List.LinkedList;
import List.MyException;
import Stack.LinkedStack;
import Stack.Stack;
import priorityQueue.LinkedPriorityQueue;
import priorityQueue.PriorityQueue;

public class GuardiaHospital<P> {
    private PriorityQueue<Integer, P> espera;
    private Stack<P> atendidos;

    public GuardiaHospital(){
        espera = new LinkedPriorityQueue<Integer, P>();
        atendidos = new LinkedStack<P>();
    }

    public void llegar(P paciente, int urgencia){
        if (urgencia< 1 || urgencia >5)
            throw new MyException("Urgencia invalida");
        espera.insert(urgencia, paciente);
    }

    public P atender() {
        if (espera.isEmpty()) {
            throw new MyException("No hay pacientes esperando");
        }
        P p = espera.removeMin().getValue();
        atendidos.push(p);
        return p;
    }

    public P ultimoAtendido() {
        P res = null;
        if (!atendidos.isEmpty()){
            res = atendidos.top();
        }
        return res;
    }

    public LinkedList<P> atendidos(){
        LinkedList<P> salida = new LinkedList<P>();
        Stack<P> aux = new LinkedStack<P>();
        while (!atendidos.isEmpty()) {
            P p = atendidos.pop();
            salida.addLast(p);
            aux.push(p);
        }
        while (!aux.isEmpty()) {
            atendidos.push(aux.pop());
        }
        return salida;
    }

    public int cantidadEsperando(){
        return espera.size();
    }

    public int esperandoConUrgencia(int u){
        PriorityQueue<Integer, P> aux = new LinkedPriorityQueue<Integer, P>();
        int n = 0;
        while (!espera.isEmpty()) {
            priorityQueue.Entry<Integer,P> e = espera.removeMin();
            if (e.getKey() == u)
                n++;
            aux.insert(e.getKey(),e.getValue());
        }
        espera = aux;
        return n;
    }

}
