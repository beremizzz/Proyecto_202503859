import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class GestionBibliografia extends JFrame implements ActionListener {

    private String modo; // "EDITAR" o "ELIMINAR"
    private int indiceEncontrado = -1;

    private JTextField txtBuscarTitulo;
    private JButton btnBuscar, btnAccion, btnLimpiar;

    private JComboBox<String> cmbTipo;
    private JTextField txtAutor, txtTitulo, txtDescripcion, txtPalabrasClave, txtEdicion;
    private JTextField txtTemas, txtFrecuencia, txtEjemplares, txtArea, txtCopias, txtDisponibles;

    //Constructor
    public GestionBibliografia(String modo) {
        this.modo = modo;

        setTitle("EDITAR".equals(modo) ? "Modificar Bibliografía" : "Eliminar Bibliografía");
        setSize(760, 610);
        setLayout(null);
        setResizable(false);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        getContentPane().setBackground(Color.WHITE);
    
        //labels
        JLabel lblEncabezado = new JLabel(getTitle());
        lblEncabezado.setFont(new Font("SansSerif", Font.BOLD, 22));
        lblEncabezado.setBounds(35, 16, 360, 32);
        add(lblEncabezado);

        JLabel lblBuscar = new JLabel("Buscar por Título:");
        lblBuscar.setBounds(35, 62, 130, 26);
        add(lblBuscar);

        //txt
        txtBuscarTitulo = new JTextField();
        txtBuscarTitulo.setBounds(160, 62, 340, 28);
        add(txtBuscarTitulo);

            //columna izquierda
        txtAutor = campo(35, 172, 310, "Autor:");
        txtTitulo = campo(35, 232, 310, "Titulo:");
        txtDescripcion = campo(35, 292, 310, "Descripcion:");
        txtPalabrasClave = campo(35, 352, 310, "Palabras Clave:");
        txtEdicion = campo(35, 412, 310, "Edicion:");

            //columna derecha
        txtTemas = campo(415, 112, 300, "Temas:");
        txtFrecuencia = campo(415, 172, 300, "Frecuencia Actual:");
        txtEjemplares = campo(415, 232, 300, "Ejemplares:");
        txtArea = campo(415, 292, 300, "Area:");
        txtCopias = campo(415, 352, 300, "Copias:");
        txtDisponibles = campo(415, 412, 300, "Disponibles:");

        //botones
        btnBuscar = new JButton("Buscar");
        btnBuscar.setBounds(515, 62, 110, 28);
        btnBuscar.addActionListener(this);
        add(btnBuscar);

        cmbTipo = new JComboBox<>(new String[]{"libro", "revista", "tesis"});
        cmbTipo.setBounds(145, 112, 200, 28);
        cmbTipo.addActionListener(this);
        add(cmbTipo);

        btnAccion = new JButton("EDITAR".equals(modo) ? "Guardar Cambios" : "Eliminar");
        btnAccion.setBounds(225, 505, 165, 38);
        btnAccion.addActionListener(this);
        add(btnAccion);

        btnLimpiar = new JButton("Limpiar");
        btnLimpiar.setBounds(410, 505, 130, 38);
        btnLimpiar.addActionListener(this);
        add(btnLimpiar);

        aplicarModo();
    }

    private JTextField campo(int x, int y, int ancho, String etiqueta) { //##############################################
        //muestra todos los labels
        JLabel lbl = new JLabel(etiqueta);
        lbl.setBounds(x, y - 22, 200, 20);
        add(lbl);

        //muestra todos los txt
        JTextField txt = new JTextField();
        txt.setBounds(x, y, ancho, 28);
        add(txt);
        return txt;
    }

    private void aplicarModo() {
        boolean editable = "EDITAR".equals(modo);
        cmbTipo.setEnabled(editable);
        txtAutor.setEnabled(editable);
        txtTitulo.setEnabled(editable);
        txtDescripcion.setEnabled(editable);
        txtPalabrasClave.setEnabled(editable);
        txtEdicion.setEnabled(editable);
        txtTemas.setEnabled(editable);
        txtFrecuencia.setEnabled(editable);
        txtEjemplares.setEnabled(editable);
        txtArea.setEnabled(editable);
        txtCopias.setEnabled(editable);
        txtDisponibles.setEnabled(editable);

        actualizarCamposPorTipo();
    }

    @Override
    //actionPerformed
    public void actionPerformed(ActionEvent e) {
        Object src = e.getSource();
        if (src == btnBuscar) {
            buscar();
        } else if (src == btnLimpiar) {
            limpiar();
        } else if (src == btnAccion) {
            if ("EDITAR".equals(modo)) {
                editar();
            } else {
                eliminar();
            }
        } else if (src == cmbTipo) {
            actualizarCamposPorTipo();
        }
    }

    //metodo para buscar una bibliografia
    private void buscar() {
        String titulo = txtBuscarTitulo.getText().trim();
        if (titulo.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingresa un título para buscar.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int idx = DatosBibliografia.buscarIndicePorTitulo(titulo);
        if (idx == -1) {
            indiceEncontrado = -1;
            JOptionPane.showMessageDialog(this, "No se encontró esa bibliografía.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        indiceEncontrado = idx;
        Bibliografia b = DatosBibliografia.bibliografias[idx];

        cmbTipo.setSelectedIndex(b.tipo);
        actualizarCamposPorTipo();
        txtFrecuencia.setText(b.frecuenciaActual);
        txtArea.setText(b.area);
        txtAutor.setText(b.autor);
        txtTitulo.setText(b.titulo);
        txtDescripcion.setText(b.descripcion);
        txtPalabrasClave.setText(b.palabrasClave);
        txtEdicion.setText(b.edicion);
        txtTemas.setText(b.temas);
        txtFrecuencia.setText(b.frecuenciaActual);
        txtEjemplares.setText(b.ejemplares);
        txtArea.setText(b.area);
        txtCopias.setText(b.copias);
        txtDisponibles.setText(b.disponibles);
    }

    //editar una bibliografia
    private void editar() {
        if (indiceEncontrado == -1) {
            JOptionPane.showMessageDialog(this, "Primero busca una bibliografía.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int tipoFinal = cmbTipo.getSelectedIndex();
        String frecuenciaFinal = (tipoFinal == 1) ? txtFrecuencia.getText().trim() : "";
        String ejemplaresFinal = (tipoFinal == 1) ? txtEjemplares.getText().trim() : "";
        String areaFinal = (tipoFinal == 2) ? txtArea.getText().trim() : "";

        Bibliografia b = DatosBibliografia.bibliografias[indiceEncontrado];
        b.tipo = tipoFinal;
        b.autor = txtAutor.getText().trim();
        b.titulo = txtTitulo.getText().trim();
        b.descripcion = txtDescripcion.getText().trim();
        b.palabrasClave = txtPalabrasClave.getText().trim();
        b.edicion = txtEdicion.getText().trim();
        b.temas = txtTemas.getText().trim();
        b.frecuenciaActual = frecuenciaFinal;
        b.ejemplares = ejemplaresFinal;
        b.area = areaFinal;
        b.copias = txtCopias.getText().trim();
        b.disponibles = txtDisponibles.getText().trim();

        JOptionPane.showMessageDialog(this, "Bibliografía actualizada.");
        limpiar();
    }

    //eliminar una bibliografia
    private void eliminar() {
        if (indiceEncontrado == -1) {
            JOptionPane.showMessageDialog(this, "Primero busca una bibliografía.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Bibliografia b = DatosBibliografia.bibliografias[indiceEncontrado];
        int resp = JOptionPane.showConfirmDialog(
            this,
            "¿Eliminar \"" + b.titulo + "\"?",
            "Confirmar eliminación",
            JOptionPane.YES_NO_OPTION
        );

        if (resp == JOptionPane.YES_OPTION) {
            DatosBibliografia.eliminarPorIndice(indiceEncontrado);
            JOptionPane.showMessageDialog(this, "Bibliografía eliminada.");
            limpiar();
        }
    }

    //limpiar casillas
    private void limpiar() {
        indiceEncontrado = -1;
        txtBuscarTitulo.setText("");
        cmbTipo.setSelectedIndex(0);
        actualizarCamposPorTipo();
        txtAutor.setText("");
        txtTitulo.setText("");
        txtDescripcion.setText("");
        txtPalabrasClave.setText("");
        txtEdicion.setText("");
        txtTemas.setText("");
        txtFrecuencia.setText("");
        txtEjemplares.setText("");
        txtArea.setText("");
        txtCopias.setText("");
        txtDisponibles.setText("");
    }

    //actualizar una bibliografia
    private void actualizarCamposPorTipo() {
    boolean esEditar = "EDITAR".equals(modo);
    int tipo = cmbTipo.getSelectedIndex(); // 0 = libro, 1 = revista, 2 = tesis

    txtFrecuencia.setEnabled(esEditar && tipo == 1);
    txtArea.setEnabled(esEditar && tipo == 2);
    txtEjemplares.setEnabled(esEditar && tipo == 1);

    if (esEditar && tipo == 2) {
        txtFrecuencia.setText("");
        txtEjemplares.setText("");
    }
    if (esEditar && tipo != 2) {
        txtArea.setText("");
    }
    if (esEditar && tipo == 0){
        txtFrecuencia.setText("");
        txtEjemplares.setText("");
    }
}
}
