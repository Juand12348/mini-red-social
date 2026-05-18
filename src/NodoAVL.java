public class NodoAVL {

    NodoAVL izq;
    NodoAVL der;
    int popularidad;
    int publicacionId;
    int altura;

    public NodoAVL(int publicacionId, int popularidad){

        this.popularidad = popularidad;
        this.publicacionId = publicacionId;
        this.altura = 1;

    }

}
