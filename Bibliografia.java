public class Bibliografia {
    
    public int tipo; // 0 = libro, 1 = revista, 2 = tesis
    public String autor, titulo, descripcion, palabrasClave, edicion, temas, frecuenciaActual, ejemplares, area, copias, disponibles;

    public Bibliografia(int tipo, String autor, String titulo, String descripcion,
                        String palabrasClave, String edicion, String temas,
                        String frecuenciaActual, String ejemplares, String area,
                        String copias, String disponibles) {
        this.tipo = tipo;
        this.autor = autor;
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.palabrasClave = palabrasClave;
        this.edicion = edicion;
        this.temas = temas;
        this.frecuenciaActual = frecuenciaActual;
        this.ejemplares = ejemplares;
        this.area = area;
        this.copias = copias;
        this.disponibles = disponibles;
    }

    public String getTipoTexto() {
        if (tipo == 0) return "libro";
        if (tipo == 1) return "revista";
        return "tesis";
    }
}