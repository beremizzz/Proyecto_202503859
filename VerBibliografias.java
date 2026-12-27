import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class VerBibliografias extends JFrame {

    private JTable tabla;
    private DefaultTableModel modelo;

    //Constructor
    public VerBibliografias() {
        setTitle("Listado de Bibliografías");
        setSize(980, 440);
        setLayout(null);
        setResizable(false);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        getContentPane().setBackground(Color.WHITE);

        JLabel lblTitulo = new JLabel("Listado de Bibliografías");
        lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 22));
        lblTitulo.setBounds(25, 18, 360, 32);
        add(lblTitulo);

        String[] columnas = {
            "No.", "Tipo", "Autor", "Titulo", "Descripcion", "Edicion",
            "Palabras Clave", "Temas", "Frecuencia", "Ejemplares", "Area", "Copias", "Disponibles"
        };

        modelo = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tabla = new JTable(modelo);
        tabla.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        int[] anchos = {55, 80, 120, 130, 180, 75, 160, 150, 105, 90, 125, 75, 95};
        for (int i = 0; i < anchos.length && i < tabla.getColumnCount(); i++) {
            tabla.getColumnModel().getColumn(i).setPreferredWidth(anchos[i]);
        }

        JScrollPane scroll = new JScrollPane(
            tabla,
            JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED,
            JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED
        );
        scroll.setBounds(25, 65, 930, 320);
        add(scroll);

        cargarBibliografias();
    }

    public void cargarBibliografias() {
        modelo.setRowCount(0);
        for (int i = 0; i < DatosBibliografia.totalBibliografias; i++) {
            Bibliografia b = DatosBibliografia.bibliografias[i];
            if (b != null) {
                modelo.addRow(new Object[]{
                    i + 1,
                    b.getTipoTexto(),
                    b.autor,
                    b.titulo,
                    b.descripcion,
                    b.edicion,
                    b.palabrasClave,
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