import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class VentanaLogin extends JFrame implements ActionListener{

    private JButton btnIngresar, btnCancelar;
    private JTextField txtUsuario;
    private JPasswordField txtPassword;

    //constructor
    public VentanaLogin(Interfaz ventanaPrincipal) {
        
        setTitle("Login");
        setSize(520, 300);
        setLayout(null);
        setResizable(false);
        setLocationRelativeTo(ventanaPrincipal);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        getContentPane().setBackground(Color.WHITE);

    //labels
        JLabel lblUsuario = new JLabel("Usuario:");
        lblUsuario.setFont(new Font("SansSerif", Font.PLAIN, 14));
        lblUsuario.setBounds(30, 30, 120, 25);
        add(lblUsuario);
        
        JLabel lblPassword = new JLabel("Contraseña:");
        lblPassword.setFont(new Font("SansSerif", Font.PLAIN, 14));
        lblPassword.setBounds(30, 105, 120, 25);
        add(lblPassword);

    //botones
        btnIngresar = new JButton("Ingresar");
        btnIngresar.setBounds(30, 200, 120, 38);
        btnIngresar.setFocusPainted(false);
        btnIngresar.addActionListener(this);
        add(btnIngresar);

        btnCancelar = new JButton("Cancelar");
        btnCancelar.setBounds(170, 200, 120, 38);
        btnCancelar.setFocusPainted(false);
        btnCancelar.addActionListener(this);
        add(btnCancelar);
    
    //textos
        txtUsuario = new JTextField();
        txtUsuario.setBounds(30, 60, 260, 32);
        add(txtUsuario);

        txtPassword = new JPasswordField();
        txtPassword.setBounds(30, 135, 260, 32);
        add(txtPassword);

    //Imagen del candado
        ImageIcon candadoImport = new ImageIcon("img/passIcon.png");
        Image candadoEscalado = candadoImport.getImage().getScaledInstance(140, 140, Image.SCALE_SMOOTH);
        JLabel imgCandado = new JLabel(new ImageIcon(candadoEscalado));
        imgCandado.setBounds(325, 55, 140, 140);
        add(imgCandado);
        
    }

    @Override
    //metodo actionPerformed
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnCancelar) {
            txtUsuario.setText("");
            txtPassword.setText("");
        }
        else if (e.getSource() == btnIngresar) {
            String usuario = txtUsuario.getText().trim(); //obtenemos Usuario
            String password = new String(txtPassword.getPassword()); //Obtenemos pasword

            Usuario encontrado = null;
            for (int i = 0; i < DatosUsuario.totalUsuarios; i++) {
                Usuario u = DatosUsuario.usuarios[i];
                if (u != null && u.user.equals(usuario) && u.pass.equals(password)) {
                    encontrado = u;
                    break;
                }
            }

            if (encontrado == null) {
                JOptionPane.showMessageDialog(this, "Usuario o contraseña incorrectos.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            JOptionPane.showMessageDialog(this, "Bienvenido, " + encontrado.user + ".", "Bienvenido", JOptionPane.INFORMATION_MESSAGE);
            dispose();

            if ("ADMIN".equalsIgnoreCase(encontrado.rol)) {
                MenuAdmin menuAdmin = new MenuAdmin();
                menuAdmin.setVisible(true);
            } else {
                // Aquí abres tu pantalla de usuario normal cuando la crees (ej. MenuUsuario)
                JOptionPane.showMessageDialog(this, "Módulo de usuario normal pendiente.", "Aviso", JOptionPane.INFORMATION_MESSAGE);
            }
        }
    }
}