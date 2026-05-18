public class Principal {

    public static void main(String[] args) {

        SocialNetworkManager sn = new SocialNetworkManager();

        // CREAR USUARIOS
        sn.crearUsuario("juan");
        sn.crearUsuario("ana");
        sn.crearUsuario("carlos");


        // CREAR PUBLICACIONES
        sn.crearPublicacion("juan", "Hola mundo soy Juan");
        sn.crearPublicacion("ana", "Hoy aprendiendo Java");
        sn.crearPublicacion("carlos", "AVL Trees son interesantes");


        // DAR LIKES
        sn.darLike(1);
        sn.darLike(1);
        sn.darLike(2);
        sn.darLike(2);
        sn.darLike(2);
        sn.darLike(3);

        // COMENTARIOS
        sn.comentarPublicacion("ana", 1, "Hola Juan");
        sn.comentarPublicacion("carlos", 1, "Buen post");
        sn.comentarPublicacion("juan", 2, "Gracias Ana");

        // TOP PUBLICACIONES
        System.out.println("===== TOP PUBLICACIONES =====");
        sn.getTopNPublicaciones(3);

        // HISTORIAL USUARIO
        System.out.println("===== HISTORIAL JUAN =====");
        sn.getHistorialDeUsuario("juan", 2);

        System.out.println("===== HISTORIAL ANA =====");
        sn.getHistorialDeUsuario("ana", 10);
    }

}
