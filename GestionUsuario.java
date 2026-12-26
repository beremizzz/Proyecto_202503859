import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class GestionUsuario extends JFrame implements ActionListener {

    private String modo; // "CREAR", "VER", "MODIFICAR", "ELIMINAR"

    private JLabel lblId, lblNombre, lblApellido, lblUser, lblRol, lblPass, lblConfirmPass; 
    private JTextField txtId, txtNombre, txtApellido, txtUser, txtRol;
    private JPasswordField txtPass, txtConfirmPass;
    private JButton btnBuscar, btnAccion, btnLimpiar;
    private int indiceEncontrado;

    //constructor
    public GestionUsuario(String modo) {
        this.modo = modo;
    //ventana
        setTitle("Gestión de Usuarios - " + modo);
        setSize(450, 430);
        setLayout(null);
        setResizable(false);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        getContentPane().setBackground(Color.WHITE);

    //Labels
        lblId = new JLabel("ID:");
        lblId.setFont(new Font("SansSerif", Font.BOLD, 14));
        lblId.setBounds(30, 30, 110, 30);
        add(lblId);

        lblNombre = new JLabel("Nombre:");
        lblNombre.setFont(new Font("SansSerif", Font.BOLD, 14));
        lblNombre.setBounds(30, 72, 110, 30);
        add(lblNombre);

        lblApellido = new JLabel("Apellido:");
        lblApellido.setFont(new Font("SansSerif", Font.BOLD, 14));
        lblApellido.setBounds(30, 114, 110, 30);
        add(lblApellido);

        lblUser = new JLabel("User:");
        lblUser.setFont(new Font("SansSerif", Font.BOLD, 14));
        lblUser.setBounds(30, 156, 110, 30);
        add(lblUser);

        lblRol = new JLabel("Rol:");
        lblRol.setFont(new Font("SansSerif", Font.BOLD, 14));
        lblRol.setBounds(30, 198, 110, 30);
        add(lblRol);

        lblPass = new JLabel("Contraseña:");
        lblPass.setFont(new Font("SansSerif", Font.BOLD, 14));
        lblPass.setBounds(30, 240, 110, 30);
        add(lblPass);

        lblConfirmPass = new JLabel("Confirmar:");
        lblConfirmPass.setFont(new Font("SansSerif", Font.BOLD, 14));
        lblConfirmPass.setBounds(30, 282, 110, 30);
        add(lblConfirmPass);

    //Campos de texto
        txtId = new JTextField();
        txtId.setBounds(150, 30, 155, 30);
        add(txtId);
        
        txtNombre = new JTextField();
        txtNombre.setBounds(150, 72, 260, 30);
        add(txtNombre);
        
        txtApellido = new JTextField();
        txtApellido.setBounds(150, 114, 260, 30);
        add(txtApellido);
        
        txtUser = new JTextField();
        txtUser.setBounds(150, 156, 260, 30);
        add(txtUser);
        
        txtRol = new JTextField();
        txtRol.setBounds(150, 198, 260, 30);
        add(txtRol);
        
        txtPass = new JPasswordField();
        txtPass.setBounds(150, 240, 260, 30);
        add(txtPass);
        
        txtConfirmPass = new JPasswordField();
        txtConfirmPass.setBounds(150, 282, 260, 30);
        add(txtConfirmPass);
    //Botones
        btnAccion = new JButton("");
        btnAccion.setBounds(40, 335, 175, 40);
        btnAccion.addActionListener(this);
        add(btnAccion);
        
        btnLimpiar = new JButton("Limpiar");
        btnLimpiar.setBounds(235, 335, 175, 40);
        btnLimpiar.addActionListener(this);
        add(btnLimpiar);

        btnBuscar = new JButton("Buscar");
        btnBuscar.setBounds(315, 30, 95, 30);
        btnBuscar.addActionListener(this);
        add(btnBuscar);    

        aplicarModo();
    }

    //Se escoge el botón de Crear, editar o eliminar de los usuarios
    private void aplicarModo() {


        boolean esCrear = "CREAR".equals(modo);
        boolean esEditar = "EDITAR".equals(modo);
        boolean esEliminar = "ELIMINAR".equals(modo);

        btnBuscar.setVisible(esEditar || esEliminar);
        lblConfirmPass.setVisible(esCrear);
        txtConfirmPass.setVisible(esCrear);
        txtConfirmPass.setEnabled(esCrear);
        txtId.setEnabled(true);
        txtNombre.setEnabled(esCrear || esEditar);
        txtApellido.setEnabled(esCrear || esEditar);
        txtUser.setEnabled(esCrear || esEditar);       
        txtRol.setEnabled(esCrear || esEditar);       
        txtPass.setEnabled(esCrear || esEditar);        

        if (esCrear) {
            btnAccion.setText("Crear");
        } else if (esEditar) {
            btnAccion.setText("Guardar cambios");
        } else if (esEliminar) {
            btnAccion.setText("Eliminar");
        }
    }

    @Override

    //Metodo actionPerformed
    public void actionPerformed(ActionEvent e){
        Object src = e.getSource();

        if (src == btnLimpiar) {
            limpiarCampos();
            return;
        }
        if (src == btnBuscar){
            buscarUsuario();
            return;
        }

        if (src == btnAccion){
            if ("CREAR".equals(modo)) {
                crearUsuario();
            } else if ("EDITAR".equals(modo)) {
                editarUsuario();
            } else if ("ELIMINAR".equals(modo)) {
                eliminarUsuario();
            }
        }
    }

    //Metodo para crer Usuario
    private void crearUsuario() {
        String id = txtId.getText().trim();
        String nombre = txtNombre.getText().trim();
        String apellido = txtApellido.getText().trim();
        String user = txtUser.getText().trim();
        String rol = txtRol.getText().trim();
        String pass = new String(txtPass.getPassword());
        String confirm = new String(txtConfirmPass.getPassword());

        if (id.isEmpty() || nombre.isEmpty() || apellido.isEmpty() || user.isEmpty() || rol.isEmpty() || pass.isEmpty() || confirm.isEmpty()) { //Datos vacios
            JOptionPane.showMessageDialog(this, "Debe llenar todos los campos.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (!pass.equals(confirm)) {
            JOptionPane.showMessageDialog(this, "Las contraseñas no coinciden.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (DatosUsuario.existeId(id)) { //Llama a la clase DatosUsuario para corroborar si existe ID o no
            JOptionPane.showMessageDialog(this, "Ya existe un usuario con ese ID/DPI.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (DatosUsuario.totalUsuarios >= DatosUsuario.usuarios.length) {
            JOptionPane.showMessageDialog(this, "Capacidad máxima de usuarios alcanzada.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        DatosUsuario.usuarios[DatosUsuario.totalUsuarios] = new Usuario(id, nombre, apellido, user, rol, pass);
        DatosUsuario.totalUsuarios++;

        JOptionPane.showMessageDialog(this, "Usuario creado correctamente.");
        limpiarCampos();
    }

    //Metodo para buscar Usuario
    private void buscarUsuario() {

        String id = txtId.getText().trim();

        if (id.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingresa un ID para buscar.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int idx = DatosUsuario.buscarIndicePorId(id);
        if (idx == -1) {
            indiceEncontrado = -1;
            JOptionPane.showMessageDialog(this, "No se encontró un usuario con ese ID.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Usuario u = DatosUsuario.usuarios[idx];
        indiceEncontrado = idx;

        txtNombre.setText(u.nombre);
        txtApellido.setText(u.apellido);
        txtUser.setText(u.user);
        txtRol.setText(u.rol);
        txtPass.setText(u.pass);

        if ("EDITAR".equals(modo)) {
            txtId.setEnabled(false);
        }
    }

    //Metodo para editar Usuario
    private void editarUsuario() {
        if (indiceEncontrado == -1) {
            JOptionPane.showMessageDialog(this, "Primero busca un usuario por ID.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String nombre = txtNombre.getText().trim();
        String apellido = txtApellido.getText().trim();
        String user = txtUser.getText().trim();
        String rol = txtRol.getText().trim();
        String pass = new String(txtPass.getPassword());

        if (nombre.isEmpty() || apellido.isEmpty() || user.isEmpty() || rol.isEmpty() || pass.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Debe llenar todos los campos.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Usuario u = DatosUsuario.usuarios[indiceEncontrado];
        u.nombre = nombre;
        u.apellido = apellido;
        u.user = user;
        u.rol = rol;
        u.pass = pass;

        JOptionPane.showMessageDialog(this, "Usuario actualizado correctamente.");
        limpiarCampos();
    }

    //Metodo para eliminar Usuario
    private void eliminarUsuario() {
        if (indiceEncontrado == -1) {
            JOptionPane.showMessageDialog(this, "Primero busca un usuario por ID.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Usuario u = DatosUsuario.usuarios[indiceEncontrado];
        int confirmacion = JOptionPane.showConfirmDialog(
            this,
            "¿Eliminar al usuario " + u.nombre + " " + u.apellido + " (ID: " + u.id + ")?",
            "Confirmar eliminación",
            JOptionPane.YES_NO_OPTION
        );

        if (confirmacion == JOptionPane.YES_OPTION) {
            DatosUsuario.eliminarUsuarioPorIndice(indiceEncontrado);
            JOptionPane.showMessageDialog(this, "Usuario eliminado correctamente.");
            limpiarCampos();
        }
    }
    
    //Metodo par limpiar campos
    private void limpiarCampos() {
        txtId.setText("");
        txtNombre.setText("");
        txtApellido.setText("");
        txtUser.setText("");
        txtRol.setText("");
        txtPass.setText("");
        txtConfirmPass.setText("");
        indiceEncontrado = -1;

        if ("EDITAR".equals(modo)) {
        txtId.setEnabled(true);
        }
    }
}