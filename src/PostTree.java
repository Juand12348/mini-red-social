public class PostTree {

    private NodoArbol contenidoRaiz;

    public PostTree(Publicacion p){

        if(this.contenidoRaiz == null){
            NodoArbol raiz = new NodoArbol(p);
            this.contenidoRaiz = raiz;
        }
    }

    public NodoArbol buscarNodo(int id){

        if(this.contenidoRaiz == null){
            return null;
        }


        TipoContenido publicacion = this.contenidoRaiz.data;
        if(publicacion.getId() == id){
            return  this.contenidoRaiz;
        }

        return  buscarNodoR(this.contenidoRaiz, id);
    }

    private NodoArbol buscarNodoR(NodoArbol item, int id){

        for(NodoArbol nodo : item.hijos){

            TipoContenido data = nodo.data;

            if(data.getId() == id){
                return  nodo;
            }

            NodoArbol resultado = buscarNodoR(nodo, id);

            if(resultado != null){
                return  resultado;
            }




        }

        return  null;


    }

    public void agregarCometario(int idPadre, Comentario c){

        if(this.contenidoRaiz == null){
            return;
        }


        NodoArbol nodoPadre = buscarNodo(idPadre);
        if(nodoPadre == null){
            System.out.println("No existe padre con id: " + idPadre);
            return;
        }

        NodoArbol hijo = new NodoArbol(c);
        nodoPadre.hijos.add(hijo);


    }



}
