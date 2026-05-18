public class Comentario implements TipoContenido{

    private int id;
    int autorId;
    String contenido;
    long timestamp;

    private static int contadorComentarios = 1;

    public Comentario(int autorId, String contenido){
        this.id = Comentario.contadorComentarios++;
        this.autorId = autorId;
        this.contenido = contenido;
        this.timestamp = System.currentTimeMillis();
    }


    @Override
    public int getId() {
        return this.id;
    }
}
