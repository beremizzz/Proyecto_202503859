public class DatosUsuario {
    
    public static Usuario[] usuarios = new Usuario[100];
    public static int totalUsuarios = 0;

    //Comparación de ID
    public static boolean existeId(String id) {
        for (int i = 0; i < totalUsuarios; i++) {
            if (usuarios[i].id.equals(id)) {
                return true;
            }
        }
        return false;
    }

    //Busqueda de ID
    public static int buscarIndicePorId(String id) {
        for (int i = 0; i < totalUsuarios; i++) {
            if (usuarios[i] != null && usuarios[i].id.equals(id)) {
                return i;
            }
        }
        return -1;
    }

    //Eliminacion por Indice
    public static boolean eliminarUsuarioPorIndice(int indice){
        if (indice < 0 || indice >= totalUsuarios) {
            return false;
        }
        for (int i = indice; i < totalUsuarios - 1; i++) {
            usuarios[i] = usuarios[i + 1];
        }
        usuarios[totalUsuarios - 1] = null;
        totalUsuarios--;
        return true;
    }
}