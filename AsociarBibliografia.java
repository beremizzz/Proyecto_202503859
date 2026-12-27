public class AsociarBibliografia {

    private static final int MAX_ASOCIACIONES = 2000;
    private static String[] usuariosAsociados = new String[MAX_ASOCIACIONES];
    private static int[] indicesBibliografia = new int[MAX_ASOCIACIONES];
    private static int totalAsociaciones = 0;

    //Metodo para asocial bibliografia
    public static String asociar(Usuario usuario, String autor, String titulo) {
        if (usuario == null) {
            return "No hay un usuario activo.";
        }
        String autorLimpio = (autor == null) ? "" : autor.trim();
        String tituloLimpio = (titulo == null) ? "" : titulo.trim();
        
        //si no hay autor o titulo
        if (autorLimpio.isEmpty() || tituloLimpio.isEmpty()) {
            return "Debes ingresar Autor y Título.";
        }

    //comienza búsqueda
        //busca si existe la bibliografia
        int idxBib = buscarIndiceCatalogo(autorLimpio, tituloLimpio);
        if (idxBib == -1) {
            return "No se encontró esa bibliografía (revisa Autor y Título).";
        }

        //obtiene la ID del usuario para corroborar la asociacion de la bibliografia
        String claveUsuario = obtenerClaveUsuario(usuario);
        if (estaAsociada(claveUsuario, idxBib)) {
            return "Esa bibliografía ya está asociada a tu cuenta.";
        }

        if (totalAsociaciones >= MAX_ASOCIACIONES) {
            return "Se alcanzó el límite de asociaciones.";
        }

        usuariosAsociados[totalAsociaciones] = claveUsuario;
        indicesBibliografia[totalAsociaciones] = idxBib;
        totalAsociaciones++;

        return "Bibliografía asociada a tu cuenta. Presiona Cargar para refrescar.";
    }

    //metodo para eliminar bibliografia de la cuenta
    public static String eliminar(Usuario usuario, String autor, String titulo) {
        if (usuario == null) {
            return "No hay un usuario activo.";
        }
        String autorLimpio = (autor == null) ? "" : autor.trim();
        String tituloLimpio = (titulo == null) ? "" : titulo.trim();

        //si no hay autor o titulo
        if (autorLimpio.isEmpty() || tituloLimpio.isEmpty()) {
            return "Debes ingresar Autor y Título.";
        }

        //comienza búsqueda
            //busca si existe la bibliografia
        int idxBib = buscarIndiceCatalogo(autorLimpio, tituloLimpio);
        if (idxBib == -1) {
            return "No se encontró esa bibliografía en el catálogo.";
        }

        //obtiene la ID del usuario para corroborar la asociacion de la bibliografia

        String claveUsuario = obtenerClaveUsuario(usuario);
        int pos = buscarPosicionAsociacion(claveUsuario, idxBib);
        if (pos == -1) {
            return "Esa bibliografía no está asociada a tu cuenta.";
        }

        for (int i = pos; i < totalAsociaciones - 1; i++) {
            usuariosAsociados[i] = usuariosAsociados[i + 1];
            indicesBibliografia[i] = indicesBibliografia[i + 1];
        }
        usuariosAsociados[totalAsociaciones - 1] = null;
        indicesBibliografia[totalAsociaciones - 1] = 0;
        totalAsociaciones--;

        return "Bibliografía eliminada de tu cuenta. Presiona Cargar para refrescar.";
    }




    public static Bibliografia[] obtenerAsociadas(Usuario usuario) {
        int total = contarAsociadas(usuario);
        Bibliografia[] resultado = new Bibliografia[total];
        if (usuario == null || total == 0) return resultado;

        String claveUsuario = obtenerClaveUsuario(usuario);
        int k = 0;
        for (int i = 0; i < totalAsociaciones; i++) {
            if (claveUsuario.equalsIgnoreCase(usuariosAsociados[i])) {
                int idx = indicesBibliografia[i];
                if (idx >= 0 && idx < DatosBibliografia.totalBibliografias) {
                    resultado[k++] = DatosBibliografia.bibliografias[idx];
                }
            }
        }
        return resultado;
    }

    public static int contarAsociadas(Usuario usuario) {
        if (usuario == null) return 0;
        String claveUsuario = obtenerClaveUsuario(usuario);
        int cuenta = 0;
        for (int i = 0; i < totalAsociaciones; i++) {
            if (claveUsuario.equalsIgnoreCase(usuariosAsociados[i])) {
                cuenta++;
            }
        }
        return cuenta;
    }

            //Busca la bibliografia en el catalogo
    private static int buscarIndiceCatalogo(String autor, String titulo) {
        for (int i = 0; i < DatosBibliografia.totalBibliografias; i++) {
            Bibliografia b = DatosBibliografia.bibliografias[i];
            if (b != null
                && b.autor != null && b.autor.trim().equalsIgnoreCase(autor)
                && b.titulo != null && b.titulo.trim().equalsIgnoreCase(titulo)) {
                return i;
            }
        }
        return -1;
    }

                //llama a buscarPosicionAsociacion
    private static boolean estaAsociada(String claveUsuario, int idxBib) {
        return buscarPosicionAsociacion(claveUsuario, idxBib) != -1;
    }

    private static int buscarPosicionAsociacion(String claveUsuario, int idxBib) {
        for (int i = 0; i < totalAsociaciones; i++) {
            if (claveUsuario.equalsIgnoreCase(usuariosAsociados[i])
                && indicesBibliografia[i] == idxBib) {
                return i;
            }
        }
        return -1;
    }

            //proporciona la ID del usuario
    private static String obtenerClaveUsuario(Usuario u) {
        return (u.user != null && !u.user.trim().isEmpty()) ? u.user.trim() : u.id.trim();
    }
}