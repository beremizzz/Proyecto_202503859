import java.awt.*;
import javax.swing.*;

public class BibliotecaVirtual extends JFrame {

    private final Bibliografia[] librosAsociados;

    public BibliotecaVirtual(Usuario usuarioActual) {
        this.librosAsociados = AsociarBibliografia.obtenerAsociadas(usuarioActual);

        //ventana
        setTitle("BibliotecaVirtual");
        setSize(1060, 650);
        setLayout(null);
        setResizable(false);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        PanelEstante panelEstante = new PanelEstante(usuarioActual, librosAsociados);

        int filas = (librosAsociados.length + 7) / 8;
        int altoCalculado = Math.max(590, 130 + Math.max(2, filas) * 235);
        panelEstante.setPreferredSize(new Dimension(1020, altoCalculado));

        JScrollPane scroll = new JScrollPane(
            panelEstante,
            JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED,
            JScrollPane.HORIZONTAL_SCROLLBAR_NEVER
        );
        scroll.setBounds(10, 10, 1025, 590);
        scroll.getVerticalScrollBar().setUnitIncrement(18);
        add(scroll);
    }

    private static class PanelEstante extends JPanel {

        private final Usuario usuarioActual;
        private final Bibliografia[] libros;

        private static final Color[] PALETA_RENDER = {
            new Color(62, 130, 196),
            new Color(245, 105, 105),
            new Color(250, 248, 196),
            new Color(102, 104, 196),
            new Color(244, 184, 246),
            new Color(72, 242, 248),
            new Color(252, 198, 10),
            new Color(185, 185, 185),
            new Color(242, 138, 10),
            new Color(20, 48, 232),
            new Color(235, 18, 18),
            new Color(248, 248, 15),
            new Color(45, 235, 35),
            new Color(188, 38, 192),
            new Color(242, 132, 232),
            new Color(232, 232, 12)
        };

        PanelEstante(Usuario usuarioActual, Bibliografia[] libros) {
            this.usuarioActual = usuarioActual;
            this.libros = (libros == null) ? new Bibliografia[0] : libros;
            setLayout(null);
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            // Fondo estilo enunciado
            g2.setColor(new Color(204, 118, 0));
            g2.fillRect(0, 0, getWidth(), getHeight());
            g2.setColor(new Color(15, 45, 140));
            g2.setStroke(new BasicStroke(3f));
            g2.drawRect(1, 1, getWidth() - 3, getHeight() - 3);

            // Tarjeta superior derecha con el usuario activo
            int boxW = 300;
            int boxH = 74;
            int boxX = getWidth() - boxW - 45;
            int boxY = 22;

            g2.setColor(Color.WHITE);
            g2.fillRect(boxX, boxY, boxW, boxH);
            g2.setColor(new Color(15, 45, 140));
            g2.setStroke(new BasicStroke(2.5f));
            g2.drawRect(boxX, boxY, boxW, boxH);

            g2.setColor(new Color(70, 70, 70));
            g2.setFont(new Font("SansSerif", Font.PLAIN, 18));
            g2.drawString("Biblioteca Virtual", boxX + 16, boxY + 30);

            String nombreUsuario = (usuarioActual != null)
                ? (usuarioActual.nombre + " " + usuarioActual.apellido).trim()
                : "Sin usuario";
            g2.setFont(new Font("SansSerif", Font.PLAIN, 18));
            g2.drawString("Usuario: " + nombreUsuario, boxX + 16, boxY + 57);

            // Repisas (8 elementos por fila, igual que el boceto)
            int cols = 8;
            int total = libros.length;
            int filas = Math.max(2, (total + cols - 1) / cols);

            int repisaX = 35;
            int repisaW = getWidth() - 70;
            int repisaH = 205;
            int repisaGap = 28;
            int inicioY = 122;

            int lomoW = 74;
            int lomoH = 148;
            int huecoX = (repisaW - (cols * lomoW)) / (cols + 1);

            for (int f = 0; f < filas; f++) {
                int y = inicioY + f * (repisaH + repisaGap);

                g2.setColor(new Color(204, 162, 42));
                g2.fillRect(repisaX, y, repisaW, repisaH);
                g2.setColor(new Color(35, 25, 10));
                g2.setStroke(new BasicStroke(2.5f));
                g2.drawRect(repisaX, y, repisaW, repisaH);

                for (int c = 0; c < cols; c++) {
                    int idx = f * cols + c;
                    if (idx >= total) break;

                    Bibliografia b = libros[idx];
                    int x = repisaX + huecoX + c * (lomoW + huecoX);
                    int lomoY = y + 16;

                    Color colorLomo = PALETA_RENDER[Math.abs(colorIndex(b, idx)) % PALETA_RENDER.length];
                    g2.setColor(colorLomo);
                    g2.fillRect(x, lomoY, lomoW, lomoH);

                    // Detalle de lomo dibujado a mano
                    g2.setColor(new Color(255, 255, 255, 70));
                    g2.fillRect(x + 8, lomoY, 6, lomoH);

                    g2.setColor(new Color(15, 45, 140));
                    g2.setStroke(new BasicStroke(2f));
                    g2.drawRect(x, lomoY, lomoW, lomoH);

                    String titulo = (b != null && b.titulo != null) ? b.titulo.trim() : "Sin titulo";
                    String etiqueta = recortarTexto(g2.getFontMetrics(new Font("Serif", Font.PLAIN, 12)), titulo, huecoX + lomoW - 6);
                    g2.setColor(Color.BLACK);
                    g2.setFont(new Font("Serif", Font.PLAIN, 12));
                    int textW = g2.getFontMetrics().stringWidth(etiqueta);
                    g2.drawString(etiqueta, x + (lomoW - textW) / 2, y + repisaH - 14);
                }
            }

            if (total == 0) {
                g2.setColor(Color.WHITE);
                g2.setFont(new Font("SansSerif", Font.BOLD, 18));
                g2.drawString("Aún no tienes bibliografías asociadas en tu cuenta.", repisaX + 20, inicioY + 95);
            }

            g2.dispose();
        }

        private int colorIndex(Bibliografia b, int fallback) {
            if (b == null || b.titulo == null) return fallback;
            return b.titulo.trim().toLowerCase().hashCode();
        }

        private String recortarTexto(FontMetrics fm, String texto, int maxAncho) {
            if (fm.stringWidth(texto) <= maxAncho) return texto;
            String puntos = "...";
            int limite = texto.length();
            while (limite > 0 && fm.stringWidth(texto.substring(0, limite) + puntos) > maxAncho) {
                limite--;
            }
            return (limite > 0) ? texto.substring(0, limite) + puntos : puntos;
        }
    }
}