import java.util.ArrayList;
import java.util.List;

public class NodoArbol {

    TipoContenido data;
    List<NodoArbol> hijos;


    public NodoArbol(TipoContenido data){
        this.data = data;
        this.hijos = new ArrayList<>();
    }



}
