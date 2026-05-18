public class ActivityHistory {

    private NodoDoble HEAD;
    private NodoDoble tail;

    public ActivityHistory(){
        this.HEAD = null;
        this.tail = null;
    }

    public  void registrarActividad(String descripcion){

        if(this.HEAD == null){

            NodoDoble nuevo = new NodoDoble(descripcion);
            this.HEAD = nuevo;
            this.tail = nuevo;
            return;
        }

        this.tail = registrarActividadR(this.HEAD, descripcion);


    }


    private NodoDoble registrarActividadR(NodoDoble item, String descripcion){

        if(item.sig == null){
            NodoDoble actual = item;
            NodoDoble nuevo = new NodoDoble(descripcion);

            actual.sig = nuevo;
            nuevo.ant = actual;
            return nuevo;

        }

        return  registrarActividadR(item.sig, descripcion);

    }

    public void obtenerUltimasActividades(int n){

        if(this.HEAD == null){
            System.out.println("No hay ninguna activadad");
            return;
        }


        int cantidadNodos = contadorNodos(this.HEAD);
        if(cantidadNodos < n){
            System.out.println("No hay " + n + " actividades");
            return;
        }

        obtenerUltimasActividadesR(this.tail, n);




    }

    private NodoDoble obtenerUltimasActividadesR(NodoDoble item, int n){

        if(item == null){
            return null;
        }

        if(n == 0){
            return null;
        }

        System.out.println(item.descripcion);
        return obtenerUltimasActividadesR(item.ant, n - 1);

    }


    private int contadorNodos(NodoDoble item){

        if(item == null){
            return  0;
        }


        return 1 + contadorNodos(item.sig);
    }




}
