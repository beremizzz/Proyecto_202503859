import java.awt.Color; 
import java.awt.Image;
import java.awt.event.*;
import java.awt.Font;
import javax.swing.*;

public class Interfaz extends JFrame implements ActionListener{
    //atributos
    JLabel lblNoticia, logoUsac, ftBiblioteca;
    JButton btnLogin, btnLogout, btnAbout;
    
    //Constructor
    public Interfaz(){
        ventana();
        
    //labels
            //Noticia
        lblNoticia = new JLabel("NOTICIAS");
        lblNoticia.setForeground(Color.white);
        lblNoticia.setFont(new Font ("Gill Sans MT", Font.BOLD,20));
        lblNoticia.setBounds(480, 275, 250, 20);
        add(lblNoticia);

            //Noticia a mostrar
        JLabel lblNoticia1 = new JLabel("Ven a nuestra 7ma feria de libros.");
        lblNoticia1.setForeground(Color.white);
        lblNoticia1.setFont(new Font ("Gill Sans MT", Font.PLAIN,20));
        lblNoticia1.setBounds(480, 325, 280, 20);
        add(lblNoticia1);

        JLabel lblNoticia2 = new JLabel("Lunes - Viernes:");
        lblNoticia2.setForeground(Color.white);
        lblNoticia2.setFont(new Font ("Gill Sans MT", Font.PLAIN,20));
        lblNoticia2.setBounds(480, 365, 280, 20);
        add(lblNoticia2);

        JLabel lblNoticia3 = new JLabel("8:00 a.m. - 5:00 p.m");
        lblNoticia3.setForeground(Color.white);
        lblNoticia3.setFont(new Font ("Gill Sans MT", Font.PLAIN,20));
        lblNoticia3.setBounds(480, 405, 280, 20);
        add(lblNoticia3);

        JLabel lblNoticia4 = new JLabel("¡NO TE QUEDES SIN TU LIBRO!");
        lblNoticia4.setForeground(Color.white);
        lblNoticia4.setFont(new Font ("Gill Sans MT", Font.PLAIN,20));
        lblNoticia4.setBounds(480, 520, 280, 20);
        add(lblNoticia4);

    //botones
            //login
        btnLogin = new JButton("Login");
        btnLogin.setFont(new Font("Consola", Font.BOLD, 16));
        btnLogin.setBounds(650, 10, 100, 30);
        btnLogin.addActionListener(this);
        add(btnLogin);

            //logout
        btnLogout = new JButton("Logout");
        btnLogout.setFont(new Font("Consola", Font.BOLD, 16));
        btnLogout.setBounds(770, 10, 100, 30);
        btnLogout.addActionListener(this);
        add(btnLogout);
        
            //about
        btnAbout = new JButton("About");
        btnAbout.setFont(new Font("Consola", Font.BOLD, 16));
        btnAbout.setBounds(20, 610, 100, 30);
        btnAbout.addActionListener(this);
        add(btnAbout);

    //Decoracion

            //logo USAC
        ImageIcon logoUsacImport = new ImageIcon("img//logo.png");
        logoUsac = new JLabel();
        logoUsac.setIcon(logoUsacImport);
        logoUsac.setBounds(20, 69, 354, 143);
        add(logoUsac);
        
            //ftBiblioteca
        ImageIcon ftBibliotecaImport = new ImageIcon("img//biblioteca.jpg");
        Image ftBibliotecaReescal = ftBibliotecaImport.getImage().getScaledInstance(440, 275, Image.SCALE_SMOOTH);
        ftBiblioteca = new JLabel();
        ftBiblioteca.setIcon(new ImageIcon(ftBibliotecaReescal));
        ftBiblioteca.setBounds(20, 275, 440, 275);
        add(ftBiblioteca);

            //Colores de fondo
            //franja superior
        JLabel franjaLogin = new JLabel();
        franjaLogin.setOpaque(true);
        franjaLogin.setBackground(new Color(48, 75, 142));
        franjaLogin.setBounds(0,0,900,50);
        add(franjaLogin);
    
            //franja central
        JLabel franjamid = new JLabel();
        franjamid.setOpaque(true);
        franjamid.setBackground(new Color(122, 170, 206));
        franjamid.setBounds(0,240,900,350);
        add(franjamid);

    }//fin del constructor

    //Metodo actionPerformed
    public void actionPerformed(ActionEvent e){

        if (e.getSource() == btnLogin){
            VentanaLogin login = new VentanaLogin(this);
            login.setVisible(true);
        } else if (e.getSource() == btnLogout) {
            dispose();
            System.exit(0);
        } else if (e.getSource() == btnAbout) {
            JOptionPane.showMessageDialog(
                this,
                "Proyecto Único de IPC1\nCarlos Cocón - 202503859",
                "Acerca de",
                JOptionPane.INFORMATION_MESSAGE
            );
        }


    }//fin del metoro actionPerformed

     //Metodo para mostrar la ventana
    public void ventana(){
        setTitle("Proyecto_202503859");
        getContentPane().setBackground(new Color(247, 248, 240));
        setSize(900, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        setLayout(null);


    }//fin del metodo mostrar ventana


}//fin de la clase Interfaz