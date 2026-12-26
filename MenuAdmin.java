import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class MenuAdmin extends JFrame implements ActionListener {

    private JButton btnCrearUsuario, btnModificarUsuario, btnEliminarUsuario, btnVerUsuarios;
    private JButton btnCrearBiblio, btnModificarBiblio, btnEliminarBiblio, btnVerBiblio;

    //Constructor
    public MenuAdmin() {
        setTitle("Usuario_Administrador");
        setSize(760, 440);
        setLayout(null);
        setResizable(false);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        getContentPane().setBackground(Color.WHITE);

    // Sección Usuarios
        JLabel lblUsuarios = new JLabel("Usuarios:");
        lblUsuarios.setFont(new Font("SansSerif", Font.BOLD, 28));
        lblUsuarios.setBounds(50, 40, 220, 40);
        add(lblUsuarios);

        //Crear
        btnCrearUsuario = new JButton("Crear");
        btnCrearUsuario.setBounds(65, 105, 130, 52);
        btnCrearUsuario.setFocusPainted(false);
        btnCrearUsuario.addActionListener(this);
        add(btnCrearUsuario);

        //modificar
        btnModificarUsuario = new JButton("Modificar");
        btnModificarUsuario.setBounds(225, 105, 130, 52);
        btnModificarUsuario.setFocusPainted(false);
        btnModificarUsuario.addActionListener(this);
        add(btnModificarUsuario);

        //eliminar
        btnEliminarUsuario = new JButton("Eliminar");
        btnEliminarUsuario.setBounds(385, 105, 130, 52);
        btnEliminarUsuario.setFocusPainted(false);
        btnEliminarUsuario.addActionListener(this);
        add(btnEliminarUsuario);

        //ver
        btnVerUsuarios = new JButton("Ver");
        btnVerUsuarios.setBounds(545, 105, 130, 52);
        btnVerUsuarios.setFocusPainted(false);
        btnVerUsuarios.addActionListener(this);
        add(btnVerUsuarios);


    // Sección Bibliografia
        JLabel lblBiblio = new JLabel("Bibliografia");
        lblBiblio.setFont(new Font("SansSerif", Font.BOLD, 28));
        lblBiblio.setBounds(50, 215, 250, 40);
        add(lblBiblio);

        //Crear
        btnCrearBiblio = new JButton("Crear");
        btnCrearBiblio.setBounds(65, 280, 130, 52);
        btnCrearBiblio.setFocusPainted(false);
        btnCrearBiblio.addActionListener(this);
        add(btnCrearBiblio);

        //Modificar
        btnModificarBiblio = new JButton("Modificar");
        btnModificarBiblio.setBounds(225, 280, 130, 52);
        btnModificarBiblio.setFocusPainted(false);
        btnModificarBiblio.addActionListener(this);
        add(btnModificarBiblio);

        //Eliminar
        btnEliminarBiblio = new JButton("Eliminar");
        btnEliminarBiblio.setBounds(385, 280, 130, 52);
        btnEliminarBiblio.setFocusPainted(false);
        btnEliminarBiblio.addActionListener(this);
        add(btnEliminarBiblio);

        //ver
        btnVerBiblio = new JButton("Ver");
        btnVerBiblio.setBounds(545, 280, 130, 52);
        btnVerBiblio.setFocusPainted(false);
        btnVerBiblio.addActionListener(this);
        add(btnVerBiblio);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object src = e.getSource();

        if (src == btnCrearUsuario) {
            GestionUsuario crear = new GestionUsuario("CREAR");
            crear.setVisible(true);
        } else if (src == btnModificarUsuario) {
            GestionUsuario editar = new GestionUsuario("EDITAR");
            editar.setVisible(true);
        } else if (src == btnEliminarUsuario) {
            GestionUsuario eliminar = new GestionUsuario("ELIMINAR");
            eliminar.setVisible(true);
        } else if (src == btnVerUsuarios) {
            new VerUsuarios().setVisible(true);
        } else if (src == btnCrearBiblio) {
            JOptionPane.showMessageDialog(this, "Bibliografía -> Crear");
        } else if (src == btnModificarBiblio) {
            JOptionPane.showMessageDialog(this, "Bibliografía -> Modificar");
        } else if (src == btnEliminarBiblio) {
            JOptionPane.showMessageDialog(this, "Bibliografía -> Eliminar");
        } else if (src == btnVerBiblio) {
            JOptionPane.showMessageDialog(this, "Bibliografía -> Ver");
        }
    }
}