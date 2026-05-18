import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SocialNetworkManager {

    UserManager userManager;
    Map<Integer, PostTree> posts;
    PopularityIndex popularityIndex;
    Map<Integer, ActivityHistory> userActivity;

    public SocialNetworkManager(){
        this.posts = new HashMap<>();
        this.userActivity = new HashMap<>();
        this.userManager = new UserManager();
        this.popularityIndex = new PopularityIndex();
    }

    public void crearUsuario(String username){
        this.userManager.registrarUsuario(username);
        Usuario usuario = userManager.obtenerUsuario(username);
        this.userActivity.putIfAbsent(usuario.getId(), new ActivityHistory());
    }

    public void crearPublicacion(String user, String cont){

        Usuario usuario = userManager.obtenerUsuario(user);
        Publicacion publicacion = new Publicacion(usuario.getId(), cont);
        PostTree postTree = new PostTree(publicacion);
        this.posts.put(publicacion.getId(), postTree);
        popularityIndex.actualizarPopularidad(publicacion.getId(), 0);


        ActivityHistory activityHistory = userActivity.get(usuario.getId());
        activityHistory.registrarActividad("Se ha agregado una publicación");
    }

    public void comentarPublicacion(String user, int padId, String cont){

        Usuario usuario = userManager.obtenerUsuario(user);
        Comentario comentario = new Comentario(usuario.getId(), cont);
        PostTree postTree = posts.get(padId);
        if(postTree == null){
            System.out.println("No existe el post con id: " + padId);
            return;
        }
        postTree.agregarCometario(padId, comentario);


        ActivityHistory activityHistory = userActivity.get(usuario.getId());
        activityHistory.registrarActividad("Haz comentado a la publicacion con ID popularidad: " + padId);

    }

    public void darLike(int publicacionId){

        int pop = popularityIndex.buscarPopularidadPub(publicacionId);
        popularityIndex.actualizarPopularidad(publicacionId, pop + 1);


    }

    public void getTopNPublicaciones(int n){

        List<NodoAVL> top = popularityIndex.obtenerTop(n);
        for(NodoAVL nodo : top){
            System.out.println(nodo.popularidad);
        }
    }

    public void getHistorialDeUsuario(String user, int n){

        Usuario usuario = userManager.obtenerUsuario(user);
        ActivityHistory activityHistory = userActivity.get(usuario.getId());
        if(activityHistory == null){
            System.out.println("No se encontro actividad");
            return;
        }
        activityHistory.obtenerUltimasActividades(n);
    }
}