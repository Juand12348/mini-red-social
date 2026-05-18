
public class Publicacion implements  TipoContenido{

    private int id;
    int authorId;
    String contenido;
    long timestamp;

    private static int contadorPublicaciones = 1;

    public Publicacion(int authorId, String contenido){

        this.id = Publicacion.contadorPublicaciones++;

        this.authorId = authorId;
        this.contenido = contenido;
        this.timestamp = System.currentTimeMillis();
    }

    @Override
    public int getId() {
        return this.id;
    }
}
