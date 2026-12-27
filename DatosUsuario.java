public class DatosUsuario {
    
    public static Usuario[] usuarios = new Usuario[100];
    public static int totalUsuarios = 0;
    public static boolean quemadosCargados = false;

    static {
        cargarUsuariosQuemados();
    }

    //cargar usuarios quemados (admin y user1)
    public static void cargarUsuariosQuemados() {
        if (quemadosCargados) {
            return;
        }
        quemadosCargados = true;

        //Usuario del admin
        agregarSiNoExiste(new Usuario(
            "admin",
            "admin",
            "admin",
            "admin",
            "admin",
            "admin"
        ));

        // Usuario normal de pruebas
        agregarSiNoExiste(new Usuario(
            "user1",
            "Carlos",
            "Cocon",
            "user1",
            "1234",
            "123"
        ));
    }

    //compara si ya existe o no los users quemados para no repetirlos
    private static void agregarSiNoExiste(Usuario nuevo) {
        for (int i = 0; i < totalUsuarios; i++) {
            if (usuarios[i] != null && usuarios[i].user.equalsIgnoreCase(nuevo.user)) {
                return;
            }
        }
        if (totalUsuarios < usuarios.length) {
            usuarios[totalUsuarios] = nuevo;
            totalUsuarios++;
        }
    }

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