public class DatosBibliografia {
    public static Bibliografia[] bibliografias = new Bibliografia[200];
    public static int totalBibliografias = 0;

    public static boolean agregar(Bibliografia b) {
        if (totalBibliografias >= bibliografias.length) {
            return false;
        }
        bibliografias[totalBibliografias] = b;
        totalBibliografias++;
        return true;
    }

    public static int buscarIndicePorTitulo(String titulo) {
        for (int i = 0; i < totalBibliografias; i++) {
            Bibliografia b = bibliografias[i];
            if (b != null && b.titulo != null && b.titulo.equalsIgnoreCase(titulo)) {
                return i;
            }
        }
        return -1;
    }

    public static boolean eliminarPorIndice(int indice) {
        if (indice < 0 || indice >= totalBibliografias) {
            return false;
        }
        for (int i = indice; i < totalBibliografias - 1; i++) {
            bibliografias[i] = bibliografias[i + 1];
        }
        bibliografias[totalBibliografias - 1] = null;
        totalBibliografias--;
        return true;
    }




}