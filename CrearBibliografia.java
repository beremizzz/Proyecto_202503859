import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class CrearBibliografia extends JFrame implements ActionListener {

    private JButton btnCargaMasiva;
    private JButton btnCargaIndividual;

    //Constructor
    public CrearBibliografia() {
        setTitle("Crear Bibliografía");
        setSize(520, 220);
        setLayout(null);
        setResizable(false);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        getContentPane().setBackground(Color.WHITE);

        JLabel lblTitulo = new JLabel("Crear Bibliografía");
        lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 20));
        lblTitulo.setBounds(30, 20, 260, 30);
        add(lblTitulo);

        btnCargaMasiva = new JButton("Carga Masiva");
        btnCargaMasiva.setFont(new Font("SansSerif", Font.BOLD, 14));
        btnCargaMasiva.setBounds(45, 85, 195, 55);
        btnCargaMasiva.setFocusPainted(false);
        btnCargaMasiva.addActionListener(this);
        add(btnCargaMasiva);

        btnCargaIndividual = new JButton("Carga Individual");
        btnCargaIndividual.setFont(new Font("SansSerif", Font.BOLD, 14));
        btnCargaIndividual.setBounds(275, 85, 195, 55);
        btnCargaIndividual.setFocusPainted(false);
        btnCargaIndividual.addActionListener(this);
        add(btnCargaIndividual);
    }

    @Override
    //actionPerformed
    public void actionPerformed(ActionEvent e) {
        Object src = e.getSource();

        if (src == btnCargaMasiva) {
            new CargaMasivaBibliografia().setVisible(true);
            dispose();
        } else if (src == btnCargaIndividual) {
            new CargaIndividualBibliografia().setVisible(true);
            dispose();
        }
    }
}