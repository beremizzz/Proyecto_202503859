import java.awt.*;
import java.awt.event.*;
import java.io.*;
import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.table.DefaultTableModel;

public class CargaMasivaBibliografia extends JFrame implements ActionListener {

    private JButton btnCargarInfo;
    private JButton btnSubirSistema;
    private JButton btnLimpiar;
    private JTable tablaBibliografias;
    private DefaultTableModel modeloTabla;

    // Arreglo primitivo temporal para los registros leidos del .csv antes de confirmar
    private Bibliografia[] lotePendiente = new Bibliografia[200];
    private int totalPendiente = 0;

    //consttructor
    public CargaMasivaBibliografia() {
        setTitle("Carga Masiva");
        setSize(980, 500);
        setLayout(null);
        setResizable(false);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        getContentPane().setBackground(Color.WHITE);

    //labels
        JLabel lblTitulo = new JLabel("Carga Masiva");
        lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 24));
        lblTitulo.setBounds(25, 18, 280, 34);
        add(lblTitulo);

    //botones
        btnCargarInfo = new JButton("Cargar Informacion");
        btnCargarInfo.setFont(new Font("SansSerif", Font.BOLD, 14));
        btnCargarInfo.setBounds(25, 68, 210, 40);
        btnCargarInfo.setFocusPainted(false);
        btnCargarInfo.addActionListener(this);
        add(btnCargarInfo);

        btnSubirSistema = new JButton("Subir al sistema");
        btnSubirSistema.setFont(new Font("SansSerif", Font.BOLD, 14));
        btnSubirSistema.setBounds(250, 68, 190, 40);
        btnSubirSistema.setFocusPainted(false);
        btnSubirSistema.setEnabled(false);
        btnSubirSistema.addActionListener(this);
        add(btnSubirSistema);

        btnLimpiar = new JButton("Limpiar");
        btnLimpiar.setFont(new Font("SansSerif", Font.BOLD, 14));
        btnLimpiar.setBounds(455, 68, 120, 40);
        btnLimpiar.setFocusPainted(false);
        btnLimpiar.addActionListener(this);
        add(btnLimpiar);

        String[] columnas = {
            "No.", "Tipo", "Autor", "Titulo", "Descripcion",
            "Palabras Clave", "Edicion", "Temas", "Frecuencia Actual",
            "Ejemplares", "Area", "Copias", "Disponibles"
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

        int[] anchos = {55, 80, 120, 130, 180, 160, 75, 150, 125, 90, 125, 75, 95};
        for (int i = 0; i < anchos.length && i < tablaBibliografias.getColumnCount(); i++) {
            tablaBibliografias.getColumnModel().getColumn(i).setPreferredWidth(anchos[i]);
        }

        JScrollPane scroll = new JScrollPane(
            tablaBibliografias,
            JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED,
            JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED
        );
        scroll.setBounds(25, 125, 930, 310);
        add(scroll);
    }

    @Override
    //ationPerformed
    public void actionPerformed(ActionEvent e) {
        Object src = e.getSource();

        if (src == btnCargarInfo) {
            seleccionarYLeerCsv();
        } else if (src == btnSubirSistema) {
            confirmarSubidaAlSistema();
        } else if (src == btnLimpiar) {
            limpiarVistaPrevia();
        }
    }

    //seleccion del csv
    private void seleccionarYLeerCsv() {
        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Seleccionar archivo CSV de bibliografia");
        chooser.setFileFilter(new FileNameExtensionFilter("Archivos CSV (*.csv)", "csv"));

        int opcion = chooser.showOpenDialog(this);
        if (opcion != JFileChooser.APPROVE_OPTION) {
            return;
        }

        File archivo = chooser.getSelectedFile();
        limpiarVistaPrevia();

        int filasInvalidas = 0;

        try (BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream(archivo), "UTF-8"))) {
            String linea;
            boolean primeraLinea = true;

            while ((linea = br.readLine()) != null) {
                linea = linea.replace("\uFEFF", "").trim();
                if (linea.isEmpty()) {
                    continue;
                }

                if (primeraLinea && linea.toLowerCase().startsWith("tipo;")) {
                    primeraLinea = false;
                    continue;
                }
                primeraLinea = false;

                String[] p = linea.split(";", -1);
                if (p.length < 12) {
                    filasInvalidas++;
                    continue;
                }

                int tipo;
                try {
                    tipo = Integer.parseInt(p[0].trim());
                } catch (NumberFormatException ex) {
                    filasInvalidas++;
                    continue;
                }

                if (tipo != 0 && tipo != 1 && tipo != 2) {
                    filasInvalidas++;
                    continue;
                }

                if (totalPendiente >= lotePendiente.length) {
                    JOptionPane.showMessageDialog(
                        this,
                        "Se alcanzo el limite temporal de " + lotePendiente.length + " filas por carga.",
                        "Aviso",
                        JOptionPane.WARNING_MESSAGE
                    );
                    break;
                }

                String autor = p[1].trim();
                String titulo = p[2].trim();
                String descripcion = p[3].trim();
                String palabrasClave = p[4].trim();
                String edicion = p[5].trim();
                String temas = p[6].trim();
                String frecuencia = (tipo == 1) ? p[7].trim() : "";
                String ejemplares = (tipo == 1) ? p[8].trim() : "";
                String area = (tipo == 2) ? p[9].trim() : "";
                String copias = p[10].trim();
                String disponibles = p[11].trim();

                Bibliografia b = new Bibliografia(
                    tipo, autor, titulo, descripcion, palabrasClave, edicion,
                    temas, frecuencia, ejemplares, area, copias, disponibles
                );

                lotePendiente[totalPendiente] = b;
                modeloTabla.addRow(new Object[]{
                    totalPendiente + 1,
                    b.getTipoTexto(),
                    b.autor,
                    b.titulo,
                    b.descripcion,
                    b.palabrasClave,
                    b.edicion,
                    b.temas,
                    b.frecuenciaActual,
                    b.ejemplares,
                    b.area,
                    b.copias,
                    b.disponibles
                });
                totalPendiente++;
            }

            btnSubirSistema.setEnabled(totalPendiente > 0);

            String mensaje = "Filas cargadas en vista previa: " + totalPendiente;
            if (filasInvalidas > 0) {
                mensaje += " (omitidas por formato/tipo invalido: " + filasInvalidas + ")";
            }
            mensaje += "\nPresiona 'Subir al sistema' para guardarlas.";
            JOptionPane.showMessageDialog(this, mensaje);

        } catch (IOException ex) {
            JOptionPane.showMessageDialog(
                this,
                "No se pudo leer el archivo .csv: " + ex.getMessage(),
                "Error",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }

    //confirmar archivo para subir al sistema
    private void confirmarSubidaAlSistema() {
        if (totalPendiente == 0) {
            JOptionPane.showMessageDialog(
                this,
                "Primero carga un archivo .csv con 'Cargar Informacion'.",
                "Aviso",
                JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        int confirmacion = JOptionPane.showConfirmDialog(
            this,
            "¿Guardar " + totalPendiente + " bibliografias en el sistema?",
            "Confirmar carga masiva",
            JOptionPane.YES_NO_OPTION
        );

        if (confirmacion != JOptionPane.YES_OPTION) {
            return;
        }

        int guardados = 0;
        for (int i = 0; i < totalPendiente; i++) {
            if (DatosBibliografia.agregar(lotePendiente[i])) {
                guardados++;
            } else {
                JOptionPane.showMessageDialog(
                    this,
                    "Se alcanzo la capacidad maxima de DatosBibliografia. Guardados: " + guardados,
                    "Aviso",
                    JOptionPane.WARNING_MESSAGE
                );
                break;
            }
        }

        limpiarVistaPrevia();
        JOptionPane.showMessageDialog(
            this,
            "Se guardaron " + guardados + " bibliografias en el sistema."
        );
    }

    private void limpiarVistaPrevia() {
        for (int i = 0; i < totalPendiente; i++) {
            lotePendiente[i] = null;
        }
        totalPendiente = 0;
        modeloTabla.setRowCount(0);
        btnSubirSistema.setEnabled(false);
    }
}