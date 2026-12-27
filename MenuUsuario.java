import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class MenuUsuario extends JFrame implements ActionListener {

    private Usuario usuarioActual;
    private Interfaz ventanaPrincipal;
    private JButton btnLogout, btnAgregar, btnEliminar, btnBuscar, btnOrdenar, btnCargar, btnBibliotecaVirtual;
    private JTextField txtAutor, txtTitulo, txtPalabraClave;
    private JComboBox<String> cmbOrdenar;
    private JTable tablaBibliografias;
    private DefaultTableModel modeloTabla;

    //constructor
    public MenuUsuario(Usuario usuarioActual, Interfaz ventanaPrincipal) {
        this.usuarioActual = usuarioActual;
        this.ventanaPrincipal = ventanaPrincipal;

    //Ventana
        setTitle("Usuario Normal");
        setSize(1020, 600);
        setLayout(null);
        setResizable(false);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        getContentPane().setBackground(Color.WHITE);

    //Logo Usac
        ImageIcon logoUsacImport = new ImageIcon("img//logo.png");
        Image logoUsacEscalado = logoUsacImport.getImage().getScaledInstance(248, 100, Image.SCALE_SMOOTH);
        JLabel logoUsac = new JLabel(new ImageIcon(logoUsacEscalado));
        logoUsac.setBounds(40, 0, 248, 100);
        add(logoUsac);

    //Nombre del usuario
        String textoUsuario = "Usuario: ";
        if (usuarioActual != null) {
            textoUsuario += usuarioActual.nombre + " " + usuarioActual.apellido;
        }
        JLabel lblUsuario = new JLabel(textoUsuario);
        lblUsuario.setFont(new Font("SansSerif", Font.BOLD, 16));
        lblUsuario.setBounds(340, 28, 380, 30);
        add(lblUsuario);
    
    //Logout
        btnLogout = new JButton("Logout");
        btnLogout.setFont(new Font("SansSerif", Font.BOLD, 13));
        btnLogout.setBounds(855, 25, 130, 38);
        btnLogout.setFocusPainted(false);
        btnLogout.addActionListener(this);
        add(btnLogout);

    // Bloque izquierdo: Autor, Titulo, Agregar, Eliminar
        JLabel lblAutor = new JLabel("Autor:");
        lblAutor.setFont(new Font("SansSerif", Font.PLAIN, 14));
        lblAutor.setBounds(25, 112, 70, 26);
        add(lblAutor);

        txtAutor = new JTextField();
        txtAutor.setBounds(95, 112, 230, 30);
        add(txtAutor);

        JLabel lblTitulo = new JLabel("Titulo:");
        lblTitulo.setFont(new Font("SansSerif", Font.PLAIN, 14));
        lblTitulo.setBounds(25, 155, 70, 26);
        add(lblTitulo);

        txtTitulo = new JTextField();
        txtTitulo.setBounds(95, 155, 230, 30);
        add(txtTitulo);

        btnAgregar = new JButton("Agregar");
        btnAgregar.setFont(new Font("SansSerif", Font.BOLD, 13));
        btnAgregar.setBounds(95, 200, 110, 36);
        btnAgregar.setFocusPainted(false);
        btnAgregar.addActionListener(this);
        add(btnAgregar);

        btnEliminar = new JButton("Eliminar");
        btnEliminar.setFont(new Font("SansSerif", Font.BOLD, 13));
        btnEliminar.setBounds(215, 200, 110, 36);
        btnEliminar.setFocusPainted(false);
        btnEliminar.addActionListener(this);
        add(btnEliminar);

    // Bloque central: Palabra Clave + Buscar
        JLabel lblPalabraClave = new JLabel("Palabra Clave", SwingConstants.CENTER);
        lblPalabraClave.setFont(new Font("SansSerif", Font.PLAIN, 14));
        lblPalabraClave.setBounds(410, 102, 220, 24);
        add(lblPalabraClave);

        txtPalabraClave = new JTextField();
        txtPalabraClave.setBounds(410, 132, 220, 32);
        add(txtPalabraClave);

        btnBuscar = new JButton("Buscar");
        btnBuscar.setFont(new Font("SansSerif", Font.BOLD, 13));
        btnBuscar.setBounds(465, 178, 110, 36);
        btnBuscar.setFocusPainted(false);
        btnBuscar.addActionListener(this);
        add(btnBuscar);

    // Bloque derecho: ComboBox + Ordenar
        cmbOrdenar = new JComboBox<>(new String[]{
            "Copias - Mayor a Menor",
            "Disponibles - Mayor a Menor"
        });
        cmbOrdenar.setBounds(715, 132, 270, 32);
        add(cmbOrdenar);

        btnOrdenar = new JButton("Ordenar");
        btnOrdenar.setFont(new Font("SansSerif", Font.BOLD, 13));
        btnOrdenar.setBounds(795, 178, 115, 36);
        btnOrdenar.setFocusPainted(false);
        btnOrdenar.addActionListener(this);
        add(btnOrdenar);

    // Botones sobre la tabla
        btnCargar = new JButton("Cargar");
        btnCargar.setFont(new Font("SansSerif", Font.BOLD, 13));
        btnCargar.setBounds(610, 255, 150, 38);
        btnCargar.setFocusPainted(false);
        btnCargar.addActionListener(this);
        add(btnCargar);

        btnBibliotecaVirtual = new JButton("Ver Biblioteca Virtual");
        btnBibliotecaVirtual.setFont(new Font("SansSerif", Font.BOLD, 13));
        btnBibliotecaVirtual.setBounds(775, 255, 210, 38);
        btnBibliotecaVirtual.setFocusPainted(false);
        btnBibliotecaVirtual.addActionListener(this);
        add(btnBibliotecaVirtual);

    // Tabla con scrolls horizontal y vertical
        String[] columnas = {
            "No.", "Tipo", "Autor", "Titulo", "Palabras Clave", "Edicion",
            "Descripcion", "Temas", "Frecuencia Actual", "Ejemplares",
            "Area", "Copias", "Disponibles"
        };

        modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tablaBibliografias = new JTable(modeloTabla);
        tablaBibliografias.getTableHeader().setReorderingAllowed(false);
        tablaBibliografias.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        int[] anchos = {55, 80, 120, 140, 170, 75, 180, 150, 130, 95, 120, 75, 95};
        for (int i = 0; i < anchos.length && i < tablaBibliografias.getColumnCount(); i++) {
            tablaBibliografias.getColumnModel().getColumn(i).setPreferredWidth(anchos[i]);
        }

        JScrollPane scroll = new JScrollPane(
            tablaBibliografias,
            JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED,
            JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED
        );
        scroll.setBounds(25, 305, 960, 235);
        add(scroll);
    }

    @Override
    //actionPerformed
    public void actionPerformed(ActionEvent e) {
        Object src = e.getSource();

        //boton Logout
        if (src == btnLogout) {
            dispose();
            if (ventanaPrincipal != null) {
                ventanaPrincipal.setVisible(true);
            } else {
                new VentanaLogin(null).setVisible(true);
            }
        //Boton Agregar    
        } else if (src == btnAgregar) {
            String msg = AsociarBibliografia.asociar(usuarioActual, txtAutor.getText(),
                                                    txtTitulo.getText());
            JOptionPane.showMessageDialog(this, msg);
        }   
        //Boton Eliminar
        else if (src == btnEliminar) {
            String msg = AsociarBibliografia.eliminar(
                usuarioActual,
                txtAutor.getText(),
                txtTitulo.getText()
            );
            JOptionPane.showMessageDialog(this, msg);
            }

        //Boton Cargar
        else if (src == btnCargar) {
            pintarTabla(OrdenarBibliografia.obtenerCatalogoActual());

        //Boton Ordenar
        } else if (src == btnOrdenar) {
            int criterio = (cmbOrdenar.getSelectedIndex() == 1)
                ? OrdenarBibliografia.ORDEN_DISPONIBLES_DESC
                : OrdenarBibliografia.ORDEN_COPIAS_DESC;
            pintarTabla(OrdenarBibliografia.buscarYOrdenar(txtPalabraClave.getText(), criterio));

        //Boton Buscar
        } else if (src == btnBuscar) {
            Bibliografia[] resultados = OrdenarBibliografia.buscarPorPalabraClave(txtPalabraClave.getText());
            pintarTabla(resultados);
            if (resultados.length == 0) {
                JOptionPane.showMessageDialog(this, "No se encontraron bibliografías con esa palabra clave.");
            }
        
        //Boton de Biblioteca Virtual
        } else if (src == btnBibliotecaVirtual) {
            new BibliotecaVirtual(usuarioActual).setVisible(true);
        }


    }//fin actionPerformed

    //dibuja la tabla 
    private void pintarTabla(Bibliografia[] lista) {
        modeloTabla.setRowCount(0);
        if (lista == null) return;

        for (int i = 0; i < lista.length; i++) {
            Bibliografia b = lista[i];
            if (b != null) {
                modeloTabla.addRow(new Object[]{
                    i + 1,
                    b.getTipoTexto(),
                    b.autor,
                    b.titulo,
                    b.palabrasClave,
                    b.edicion,
                    b.descripcion,
                    b.temas,
                    b.frecuenciaActual,
                    b.ejemplares,
                    b.area,
                    b.copias,
                    b.disponibles
                });
            }
        }
    }
}