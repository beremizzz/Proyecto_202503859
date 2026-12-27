public class OrdenarBibliografia {

    public static final int ORDEN_COPIAS_DESC = 0;
    public static final int ORDEN_DISPONIBLES_DESC = 1;


    //Filtrar la Bibliografia ordenada por la palabra clave
    public static Bibliografia[] buscarPorPalabraClave(String palabraClave) {
        String filtro = (palabraClave == null) ? "" : palabraClave.trim().toLowerCase();
        int total = DatosBibliografia.totalBibliografias;

        if (filtro.isEmpty()) {
            return obtenerCatalogoActual();
        }

        Bibliografia[] temporales = new Bibliografia[total];
        int encontrados = 0;

        for (int i = 0; i < total; i++) {
            Bibliografia b = DatosBibliografia.bibliografias[i];
            if (b == null) continue;

            String palabras = (b.palabrasClave == null) ? "" : b.palabrasClave.toLowerCase();
            String temas = (b.temas == null) ? "" : b.temas.toLowerCase();
            String titulo = (b.titulo == null) ? "" : b.titulo.toLowerCase();
            String autor = (b.autor == null) ? "" : b.autor.toLowerCase();
            String desc = (b.descripcion == null) ? "" : b.descripcion.toLowerCase();

            if (palabras.contains(filtro)
                || temas.contains(filtro)
                || titulo.contains(filtro)
                || autor.contains(filtro)
                || desc.contains(filtro)) {
                temporales[encontrados++] = b;
            }
        }

        Bibliografia[] resultado = new Bibliografia[encontrados];
        for (int i = 0; i < encontrados; i++) {
            resultado[i] = temporales[i];
        }
        return resultado;
    }

    //Obtenemos la Bibliografia sin ordenar
    public static Bibliografia[] obtenerCatalogoActual() {
        int total = DatosBibliografia.totalBibliografias;
        Bibliografia[] temporales = new Bibliografia[total];
        int n = 0;

        for (int i = 0; i < total; i++) {
            Bibliografia b = DatosBibliografia.bibliografias[i];
            if (b != null) {
                temporales[n++] = b;
            }
        }

        Bibliografia[] resultado = new Bibliografia[n];
        for (int i = 0; i < n; i++) {
            resultado[i] = temporales[i];
        }
        return resultado;
    }

    private static int obtenerValor(Bibliografia b, int criterio) {
        if (b == null) return -1;
        if (criterio == ORDEN_DISPONIBLES_DESC) {
            return parsearEnteroSeguro(b.disponibles);
        }
        return parsearEnteroSeguro(b.copias);
    }

    private static int parsearEnteroSeguro(String texto) {
        if (texto == null) return 0;
        try {
            return Integer.parseInt(texto.trim());
        } catch (NumberFormatException ex) {
            return 0;
        }
    }

    //Se reordena de mayor a menos sobre el arreglo que ya se había filtrado
    public static Bibliografia[] buscarYOrdenar(String palabraClave, int criterio) {
        Bibliografia[] base = buscarPorPalabraClave(palabraClave);

        // Bubble sort de mayor a menor sobre el arreglo ya filtrado
        for (int i = 0; i < base.length - 1; i++) {
            for (int j = 0; j < base.length - 1 - i; j++) {
                int valorA = obtenerValor(base[j], criterio);
                int valorB = obtenerValor(base[j + 1], criterio);
                if (valorA < valorB) {
                    Bibliografia temp = base[j];
                    base[j] = base[j + 1];
                    base[j + 1] = temp;
                }
            }
        }
        return base;
    }
}