import java.util.ArrayList;
import java.util.List;


public class PopularityIndex {

     private NodoAVL raiz;

     public PopularityIndex(){
         this.raiz = null;
     }

     private int altura(NodoAVL n){

         if(n == null){
             return 0;
         }

         return n.altura;

     }

     private void actualizarAltura(NodoAVL n){
         if(n != null){
             n.altura = 1 + Math.max(altura(n.izq), altura(n.der));
         }
     }

     private int getFactorEquilibrio(NodoAVL n){

         if(n == null){
             return 0;

         }
         return  altura(n.der) - altura(n.izq);

     }

     private NodoAVL rotacionDerecha(NodoAVL actual){

         NodoAVL aux = actual.izq;
         NodoAVL T2 = aux.der;

         aux.der = actual;
         actual.izq = T2;

         actualizarAltura(actual);
         actualizarAltura(aux);
         return  aux;
     }

     private NodoAVL rotacionIzquierda(NodoAVL actual){

         NodoAVL aux = actual.der;
         NodoAVL T2 = aux.izq;

         aux.izq = actual;
         actual.der = T2;

         actualizarAltura(actual);
         actualizarAltura(aux);

         return aux;
     }

    private int comparar(int pop1, int id1, int pop2, int id2) {
        if (pop1 != pop2) return pop1 - pop2;
        return id1 - id2;
    }



    public void actualizarPopularidad(int pubId, int pop) {
        this.raiz = eliminarPorPubId(this.raiz, pubId);
        this.raiz = insertarR(this.raiz, pubId, pop);
    }

    private NodoAVL insertarR(NodoAVL nodo, int pubId, int pop) {

        if (nodo == null) {
            return new NodoAVL(pubId, pop);
        }

        if (comparar(pop, pubId, nodo.popularidad, nodo.publicacionId) < 0) {
            nodo.izq = insertarR(nodo.izq, pubId, pop);
        } else if (comparar(pop, pubId, nodo.popularidad, nodo.publicacionId) > 0) {
            nodo.der = insertarR(nodo.der, pubId, pop);
        } else {
            return nodo;
        }

        actualizarAltura(nodo);

        int balance = getFactorEquilibrio(nodo);

        if (balance < -1 &&
                comparar(pop, pubId, nodo.izq.popularidad, nodo.izq.publicacionId) < 0) {
            return rotacionDerecha(nodo);
        }

        if (balance > 1 &&
                comparar(pop, pubId, nodo.der.popularidad, nodo.der.publicacionId) > 0) {
            return rotacionIzquierda(nodo);
        }

        if (balance < -1 &&
                comparar(pop, pubId, nodo.izq.popularidad, nodo.izq.publicacionId) > 0) {
            nodo.izq = rotacionIzquierda(nodo.izq);
            return rotacionDerecha(nodo);
        }

        if (balance > 1 &&
                comparar(pop, pubId, nodo.der.popularidad, nodo.der.publicacionId) < 0) {
            nodo.der = rotacionDerecha(nodo.der);
            return rotacionIzquierda(nodo);
        }

        return nodo;
    }

    private NodoAVL eliminarPorPubId(NodoAVL nodo, int pubId) {

        if (nodo == null) return null;

        if (nodo.publicacionId == pubId) {

            if (nodo.izq == null) return nodo.der;
            if (nodo.der == null) return nodo.izq;

            NodoAVL sucesor = minValor(nodo.der);

            nodo.publicacionId = sucesor.publicacionId;
            nodo.popularidad = sucesor.popularidad;

            nodo.der = eliminarPorPubId(nodo.der, sucesor.publicacionId);
        }
        else if (pubId < nodo.publicacionId) {
            nodo.izq = eliminarPorPubId(nodo.izq, pubId);
        } else {
            nodo.der = eliminarPorPubId(nodo.der, pubId);
        }

        actualizarAltura(nodo);
        return balancear(nodo);
    }



    private NodoAVL balancear(NodoAVL nodo) {

        int balance = getFactorEquilibrio(nodo);

        if (balance < -1) {
            if (getFactorEquilibrio(nodo.izq) > 0) {
                nodo.izq = rotacionIzquierda(nodo.izq);
            }
            return rotacionDerecha(nodo);
        }

        if (balance > 1) {
            if (getFactorEquilibrio(nodo.der) < 0) {
                nodo.der = rotacionDerecha(nodo.der);
            }
            return rotacionIzquierda(nodo);
        }

        return nodo;
    }

    private NodoAVL minValor(NodoAVL nodo) {
        while (nodo.izq != null) {
            nodo = nodo.izq;
        }
        return nodo;
    }

    public List<NodoAVL> obtenerTop(int n) {
        List<NodoAVL> resultado = new ArrayList<>();
        obtenerTopR(this.raiz, resultado, n);
        return resultado;
    }

    private void obtenerTopR(NodoAVL nodo, List<NodoAVL> lista, int n) {

        if (nodo == null || lista.size() >= n) {
            return;
        }

        obtenerTopR(nodo.der, lista, n);

        if (lista.size() < n) {
            lista.add(nodo);
        }

        obtenerTopR(nodo.izq, lista, n);
    }

    public int buscarPopularidadPub(int id){

         NodoAVL nodo = buscarPupularidadPubR(this.raiz, id);
         if(nodo == null){
             System.out.println("No se encontro nodo");
             return 0;
         }

         return nodo.publicacionId;


    }

    private NodoAVL buscarPupularidadPubR(NodoAVL item, int id){

        if(item == null){
            return null;
        }

        if(item.publicacionId == id){
            return item;
        }

        NodoAVL izq = buscarPupularidadPubR(item.izq, id);
        if(izq != null){
            return izq;
        }

        return buscarPupularidadPubR(item.der, id);
    }

}
