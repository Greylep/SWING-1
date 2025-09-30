import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import java.awt.*;

public class Swing {

    public static void main(String[] args) {


        // 1. CREAR LA VENTANA PRINCIPAL

        JFrame frame = new JFrame();
        frame.setTitle("Hello world");                            // Título de la ventana
        frame.setSize(600, 400);                    // Tamaño: 600px ancho x 400px alto
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);   // Cerrar programa al cerrar ventana
        frame.setLocationRelativeTo(null);                     // Centrar en la pantalla



        // 2. CREAR COMPONENTES (Botones, Texto, etc.)


        // --- BOTONES ---
        JButton botonSaludo = new JButton("Hello Pedro");
        JButton botonAñadir = new JButton("Añadir a lista");
        JButton botonBocadillos = new JButton("Bocadillos calientes por tu zona");

        // --- CAMPO DE TEXTO ---
        // JTextField: cuadro donde el usuario escribe
        JTextField campoTexto = new JTextField(20); // 20 = ancho en caracteres

        // --- ETIQUETA ---
        // JLabel: texto que se muestra pero no se puede editar
        JLabel etiqueta = new JLabel("Texto aquí");
        etiqueta.setHorizontalAlignment(SwingConstants.CENTER); // Centrar el texto

        // --- LISTA ---
        // DefaultListModel: almacena los elementos de la lista
        DefaultListModel<String> modelo = new DefaultListModel<>();

        // JList: muestra la lista visualmente
        JList<String> lista = new JList<>(modelo);
        lista.setSelectionMode(ListSelectionModel.SINGLE_SELECTION); // Solo 1 elemento seleccionable

        // JScrollPane: añade barras de desplazamiento a la lista
        JScrollPane scrollPane = new JScrollPane(lista);
        scrollPane.setPreferredSize(new Dimension(200, 150)); // Tamaño de la zona de lista


        // ========================================
        // 3. CONFIGURAR EVENTOS (Qué pasa al hacer clic)
        // ========================================

        // --- BOTÓN 1: Mostrar mensaje de saludo ---
        botonSaludo.addActionListener(e -> {
            JOptionPane.showMessageDialog(frame, "Hello Pedro");
        });

        // --- BOTÓN 2: Añadir texto a la lista ---
        botonAñadir.addActionListener(e -> {
            String texto = campoTexto.getText(); // Obtener lo escrito

            // Verificar que no esté vacío
            if (!texto.trim().isEmpty()) {
                etiqueta.setText(texto);        // Actualizar etiqueta
                modelo.addElement(texto);       // Añadir elemento a la lista
                campoTexto.setText("");         // Limpiar el campo para escribir de nuevo
                JOptionPane.showMessageDialog(frame, "Texto añadido: " + texto);
            } else {
                JOptionPane.showMessageDialog(frame, "Escribe algo primero");
            }
        });

        // --- BOTÓN 3: Mostrar mensaje sobre bocadillos ---
        botonBocadillos.addActionListener(e -> {
            JOptionPane.showMessageDialog(frame, "¡Bocadillos calientes disponibles!");
        });

        // --- EVENTO DE LA LISTA: Al seleccionar un elemento ---
        lista.addListSelectionListener(new ListSelectionListener() {
            @Override
            public void valueChanged(ListSelectionEvent e) {
                // Evitar que se ejecute dos veces (cuando seleccionas y deseleccionas)
                if (!e.getValueIsAdjusting()) {
                    String textoSeleccionado = lista.getSelectedValue();
                    if (textoSeleccionado != null) {
                        JOptionPane.showMessageDialog(frame, "Seleccionaste: " + textoSeleccionado);
                    }
                }
            }
        });


        // ========================================
        // 4. ORGANIZAR LA VENTANA (Layout)
        // ========================================
        // BorderLayout divide la ventana en 5 zonas: NORTH, SOUTH, EAST, WEST, CENTER
        frame.setLayout(new BorderLayout(10, 10)); // 10px de separación entre zonas


        // ========================================
        // 5. COLOCAR COMPONENTES EN LA VENTANA
        // ========================================

        // --- ZONA SUPERIOR (NORTH) ---
        frame.add(botonSaludo, BorderLayout.NORTH);

        // --- ZONA CENTRAL (CENTER) ---
        frame.add(etiqueta, BorderLayout.CENTER);

        // --- ZONA DERECHA (EAST) ---
        frame.add(scrollPane, BorderLayout.EAST);

        // --- ZONA INFERIOR (SOUTH) ---
        // Crear un panel para agrupar varios componentes
        JPanel panelInferior = new JPanel();
        panelInferior.setLayout(new FlowLayout()); // FlowLayout: coloca componentes en fila
        panelInferior.add(new JLabel("Escribe:"));
        panelInferior.add(campoTexto);
        panelInferior.add(botonAñadir);
        panelInferior.add(botonBocadillos);

        frame.add(panelInferior, BorderLayout.SOUTH);


        // ========================================
        // 6. MOSTRAR LA VENTANA
        // ========================================
        frame.setVisible(true); // Hacer visible la ventana (SIEMPRE AL FINAL)
    }
}