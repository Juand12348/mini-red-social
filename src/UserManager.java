import java.util.HashMap;
import java.util.Map;

public class UserManager {

    Map<String, Usuario> usuarios;

    public UserManager(){
        this.usuarios = new HashMap<>();
    }

    public void registrarUsuario(String username){

        if(this.usuarios.containsKey(username)){
            return;
        }

        Usuario usuario = new Usuario(username);
        this.usuarios.put(username, usuario);


    }

    public Usuario obtenerUsuario(String username){


        Usuario usuario = this.usuarios.get(username);

        if(usuario == null ){
            return null;
        }


        return usuario;


    }


}
