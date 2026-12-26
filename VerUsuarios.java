import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class VerUsuarios extends JFrame{

    private JTable tablaUsuarios;
    private DefaultTableModel modeloTabla;

    //constructor
    public VerUsuarios() {
        //ventana
        setTitle("Usuarios Registrados");
        setSize(860, 440);
        setLayout(null);
        setResizable(false);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        getContentPane().setBackground(Color.WHITE);

        JLabel lblTitulo = new JLabel("Listado de Usuarios");
        lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 22));
        lblTitulo.setBounds(25, 18, 300, 32);
        add(lblTitulo);

        //Creacion de la tabla
        String[] columnas = {"No.", "ID", "Nombre", "Apellido", "User", "Rol", "Pass"};
        modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tablaUsuarios = new JTable(modeloTabla);
        tablaUsuarios.getTableHeader().setReorderingAllowed(false);

        JScrollPane scrollTabla = new JScrollPane(tablaUsuarios);
        scrollTabla.setBounds(25, 65, 805, 275);
        add(scrollTabla);

        cargarUsuarios();
    }

    public void cargarUsuarios() {
        modeloTabla.setRowCount(0);

        for (int i = 0; i < DatosUsuario.totalUsuarios; i++) {
            Usuario u = DatosUsuario.usuarios[i];
            if (u != null) {
                modeloTabla.addRow(new Object[]{
                    i + 1,
                    u.id,
                    u.nombre,
                    u.apellido,
                    u.user,
                    u.rol,
                    u.pass
                });
            }
        }
    }
}