import javax.swing.*;
import java.awt.*;
import java.io.File;

public class Main {

    public static void main(String[] args) {

        // ========================================
        // 1. CREAR LA VENTANA PRINCIPAL
        // ========================================
        JFrame frame = new JFrame();
        frame.setTitle("Explorador de Archivos");
        frame.setSize(700, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);


        // ========================================
        // 2. CREAR COMPONENTES
        // ========================================

        // --- CAMPO DE TEXTO para escribir la ruta ---
        JTextField campoRuta = new JTextField(30);
        campoRuta.setToolTipText("Ejemplo: C:\\Users\\TuUsuario\\Documents");

        // --- BOTÓN para listar archivos ---
        JButton botonListar = new JButton("Listar Archivos");

        // --- ETIQUETA para mostrar información ---
        JLabel etiquetaInfo = new JLabel("Introduce una ruta y pulsa 'Listar Archivos'");
        etiquetaInfo.setHorizontalAlignment(SwingConstants.CENTER);
        etiquetaInfo.setFont(new Font("Arial", Font.BOLD, 12));

        // --- LISTA para mostrar archivos ---
        DefaultListModel<String> modelo = new DefaultListModel<>();
        JList<String> listaArchivos = new JList<>(modelo);
        listaArchivos.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        // JScrollPane para la lista
        JScrollPane scrollPane = new JScrollPane(listaArchivos);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Archivos y Carpetas"));


        // ========================================
        // 3. CONFIGURAR EVENTOS
        // ========================================

        // --- BOTÓN LISTAR: Lee la ruta y muestra archivos ---
        botonListar.addActionListener(e -> {
            String ruta = campoRuta.getText().trim();

            // Verificar que se haya escrito algo
            if (ruta.isEmpty()) {
                JOptionPane.showMessageDialog(
                        frame,
                        "Por favor, introduce una ruta",
                        "Error",
                        JOptionPane.WARNING_MESSAGE
                );
                return;
            }

            // Crear objeto File con la ruta
            File directorio = new File(ruta);

            // Verificar que la ruta existe
            if (!directorio.exists()) {
                JOptionPane.showMessageDialog(
                        frame,
                        "La ruta no existe: " + ruta,
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );
                return;
            }

            // Verificar que es un directorio (carpeta)
            if (!directorio.isDirectory()) {
                JOptionPane.showMessageDialog(
                        frame,
                        "La ruta no es una carpeta: " + ruta,
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );
                return;
            }

            // Limpiar la lista antes de añadir nuevos elementos
            modelo.clear();

            // Obtener todos los archivos y carpetas
            File[] archivos = directorio.listFiles();

            // Verificar que hay archivos
            if (archivos == null || archivos.length == 0) {
                modelo.addElement("(Carpeta vacía)");
                etiquetaInfo.setText("La carpeta está vacía");
            } else {
                // Añadir cada archivo/carpeta a la lista
                for (File archivo : archivos) {
                    String icono = archivo.isDirectory() ? "📁 " : "📄 ";
                    modelo.addElement(icono + archivo.getName());
                }
                etiquetaInfo.setText("Se encontraron " + archivos.length + " elementos");
            }
        });

        // --- EVENTO DE LA LISTA: Mostrar info del archivo seleccionado ---
        listaArchivos.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                String seleccionado = listaArchivos.getSelectedValue();
                if (seleccionado != null && !seleccionado.equals("(Carpeta vacía)")) {
                    // Quitar el icono del nombre
                    String nombreArchivo = seleccionado.substring(2);

                    // Crear la ruta completa del archivo
                    File archivo = new File(campoRuta.getText(), nombreArchivo);

                    // Mostrar información
                    String tipo = archivo.isDirectory() ? "Carpeta" : "Archivo";
                    long tamaño = archivo.length();
                    String info = String.format(
                            "%s: %s\nTamaño: %d bytes",
                            tipo,
                            nombreArchivo,
                            tamaño
                    );

                    JOptionPane.showMessageDialog(frame, info, "Información", JOptionPane.INFORMATION_MESSAGE);
                }
            }
        });


        // ========================================
        // 4. ORGANIZAR LA VENTANA
        // ========================================
        frame.setLayout(new BorderLayout(10, 10));


        // ========================================
        // 5. COLOCAR COMPONENTES
        // ========================================

        // --- PANEL SUPERIOR (NORTH) ---
        JPanel panelSuperior = new JPanel();
        panelSuperior.setLayout(new FlowLayout(FlowLayout.LEFT, 10, 10));
        panelSuperior.add(new JLabel("Ruta:"));
        panelSuperior.add(campoRuta);
        panelSuperior.add(botonListar);

        frame.add(panelSuperior, BorderLayout.NORTH);

        // --- CENTRO (CENTER) ---
        frame.add(scrollPane, BorderLayout.CENTER);

        // --- PANEL INFERIOR (SOUTH) ---
        JPanel panelInferior = new JPanel();
        panelInferior.setLayout(new BorderLayout());
        panelInferior.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        panelInferior.add(etiquetaInfo, BorderLayout.CENTER);

        frame.add(panelInferior, BorderLayout.SOUTH);


        // ========================================
        // 6. MOSTRAR LA VENTANA
        // ========================================
        frame.setVisible(true);
    }
}