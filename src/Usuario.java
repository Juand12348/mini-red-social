public class Usuario {

    private int id;
    private String username;
    private static int contadorUsuarios = 1;

    public Usuario(String username){
        this.id = Usuario.contadorUsuarios++;
        this.username = username;
    }

    public String getUsername() {
        return username;
    }

    public int getId() {
        return id;
    }
}
