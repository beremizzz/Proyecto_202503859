import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class CargaIndividualBibliografia extends JFrame implements ActionListener {

    private JComboBox<String> cmbTipo;
    private JTextField txtAutor, txtTitulo, txtDescripcion, txtPalabrasClave, txtEdicion;
    private JTextField txtTemas, txtFrecuencia, txtEjemplares, txtArea, txtCopias, txtDisponibles;
    private JButton btnCargar, btnCancel;

    //constructor
    public CargaIndividualBibliografia() {
        setTitle("Carga Individual");
        setSize(760, 560);
        setLayout(null);
        setResizable(false);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        getContentPane().setBackground(Color.WHITE);

    //lables
        JLabel lblTituloVentana = new JLabel("Carga Individual");
        lblTituloVentana.setFont(new Font("SansSerif", Font.BOLD, 24));
        lblTituloVentana.setBounds(35, 20, 320, 34);
        add(lblTituloVentana);

        // Columna izquierda
        agregarLabel("Tipo:", 35, 72);
        cmbTipo = new JComboBox<>(new String[]{"libro", "revista", "tesis"});
        cmbTipo.setBounds(145, 72, 200, 30);
        cmbTipo.addActionListener(this);
        add(cmbTipo);

        agregarLabel("Autor:", 35, 122);
        txtAutor = crearCampo(35, 148, 310);

        agregarLabel("Titulo:", 35, 192);
        txtTitulo = crearCampo(35, 218, 310);

        agregarLabel("Descripcion:", 35, 262);
        txtDescripcion = crearCampo(35, 288, 310);

        agregarLabel("Palabras Clave:", 35, 332);
        txtPalabrasClave = crearCampo(35, 358, 310);

        agregarLabel("Edicion:", 35, 402);
        txtEdicion = crearCampo(35, 428, 310);

        // Columna derecha
        agregarLabel("Temas:", 415, 72);
        txtTemas = crearCampo(415, 98, 300);

        agregarLabel("Frecuencia Actual:", 415, 142);
        txtFrecuencia = crearCampo(415, 168, 300);

        agregarLabel("Ejemplares:", 415, 212);
        txtEjemplares = crearCampo(415, 238, 300);

        agregarLabel("Area:", 415, 282);
        txtArea = crearCampo(415, 308, 300);

        agregarLabel("Copias:", 415, 352);
        txtCopias = crearCampo(415, 378, 300);

        agregarLabel("Disponibles:", 415, 422);
        txtDisponibles = crearCampo(415, 448, 300);
    
    //Botones
        btnCargar = new JButton("Cargar");
        btnCargar.setFont(new Font("SansSerif", Font.BOLD, 14));
        btnCargar.setBounds(245, 482, 130, 34);
        btnCargar.setFocusPainted(false);
        btnCargar.addActionListener(this);
        add(btnCargar);

        btnCancel = new JButton("Cancel");
        btnCancel.setFont(new Font("SansSerif", Font.BOLD, 14));
        btnCancel.setBounds(400, 482, 130, 34);
        btnCancel.setFocusPainted(false);
        btnCancel.addActionListener(this);
        add(btnCancel);

        actualizarCamposPorTipo();
    }

    //Muestra todos los labels
    private void agregarLabel(String texto, int x, int y) {
        JLabel lbl = new JLabel(texto);
        lbl.setFont(new Font("SansSerif", Font.BOLD, 13));
        lbl.setBounds(x, y, 160, 24);
        add(lbl);
    }
    
    //Muestra todos los campos de texto
    private JTextField crearCampo(int x, int y, int ancho) {
        JTextField txt = new JTextField();
        txt.setBounds(x, y, ancho, 28);
        add(txt);
        return txt;
    }

    private void actualizarCamposPorTipo() {
        int tipo = cmbTipo.getSelectedIndex(); // 0=libro, 1=revista, 2=tesis

        txtFrecuencia.setEnabled(tipo == 1);
        txtArea.setEnabled(tipo == 2);
        txtEjemplares.setEnabled(tipo == 1);
        txtCopias.setEnabled(true);
        txtDisponibles.setEnabled(true);
    }

    @Override
    //actionPerformed
    public void actionPerformed(ActionEvent e) {
        Object src = e.getSource();

        if (src == cmbTipo) {
            actualizarCamposPorTipo();
        } else if (src == btnCancel) {
            dispose();
        } else if (src == btnCargar) {
            guardarBibliografia();
        }
    }

    private void guardarBibliografia() {
        int tipo = cmbTipo.getSelectedIndex();
        String autor = txtAutor.getText().trim();
        String titulo = txtTitulo.getText().trim();
        String descripcion = txtDescripcion.getText().trim();
        String palabrasClave = txtPalabrasClave.getText().trim();
        String edicion = txtEdicion.getText().trim();
        String temas = txtTemas.getText().trim();
        String frecuencia = txtFrecuencia.getText().trim();
        String ejemplares = txtEjemplares.getText().trim();
        String area = txtArea.getText().trim();
        String copias = txtCopias.getText().trim();
        String disponibles = txtDisponibles.getText().trim();

        if (autor.isEmpty() || titulo.isEmpty() || descripcion.isEmpty()
                || palabrasClave.isEmpty() || edicion.isEmpty() || temas.isEmpty()
                || copias.isEmpty() || disponibles.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Completa los campos obligatorios.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (tipo == 1 && frecuencia.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingresa la Frecuencia Actual para revista.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (tipo == 2 && area.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingresa el Area para tesis.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Bibliografia nueva = new Bibliografia(
            tipo, autor, titulo, descripcion, palabrasClave, edicion,
            temas, frecuencia, ejemplares, area, copias, disponibles
        );

        if (!DatosBibliografia.agregar(nueva)) {
            JOptionPane.showMessageDialog(this, "Capacidad máxima de bibliografías alcanzada.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        JOptionPane.showMessageDialog(this, "Bibliografía cargada correctamente.");
        dispose();
    }
}