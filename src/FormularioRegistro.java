import javax.swing.*;
import java.awt.*;
import javax.swing.text.MaskFormatter;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;


// Clase personalizada para panel con fondo degradado
class GradientPanel extends JPanel {
    private final Color color1;
    private final Color color2;

    public GradientPanel(Color color1, Color color2) {
        this.color1 = color1;
        this.color2 = color2;
        setOpaque(false);
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        int w = getWidth();
        int h = getHeight();

        // Degradado vertical (arriba → abajo)
        GradientPaint gp = new GradientPaint(0, 0, color1, 0, h, color2);
        g2.setPaint(gp);
        g2.fillRect(0, 0, w, h);
        g2.dispose();

        super.paintComponent(g);
    }
}

public class FormularioRegistro extends JFrame {

    // Campos del formulario
    private JTextField tfNombre, tfCorreo, tfTelefono, tfDireccion, tfFechaNacimiento;
    private JRadioButton rbFemenino, rbMasculino;
    private JCheckBox cbCargador, cbMemorias, cbFundas, cbOtros;
    private JCheckBox cbMantenimiento, cbReparacion, cbLiberacion;
    private JComboBox<String> comboOrigen;
    private JTextArea taComentarios;
    private JCheckBox cbPromociones, cbTerminos;

    public FormularioRegistro() {
        setTitle("Formulario de Registro");
        setSize(600, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Panel principal con degradado
        JPanel mainPanel = new GradientPanel(new Color(200, 220, 240), new Color(240, 250, 255));
        mainPanel.setLayout(new GridBagLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.WEST;
        gbc.gridx = 0;
        gbc.gridy = 0;

        // Nombre
        mainPanel.add(new JLabel("Nombre completo:"), gbc);
        gbc.gridx = 1;
        tfNombre = new JTextField(20);
        mainPanel.add(tfNombre, gbc);

        // Correo
        gbc.gridx = 0; gbc.gridy++;
        mainPanel.add(new JLabel("Correo electrónico:"), gbc);
        gbc.gridx = 1;
        tfCorreo = new JTextField(20);
        mainPanel.add(tfCorreo, gbc);

        // Teléfono
        gbc.gridx = 0; gbc.gridy++;
        mainPanel.add(new JLabel("Teléfono:"), gbc);
        gbc.gridx = 1;
        tfTelefono = new JTextField(20);
        mainPanel.add(tfTelefono, gbc);

        // Dirección
        gbc.gridx = 0; gbc.gridy++;
        mainPanel.add(new JLabel("Dirección:"), gbc);
        gbc.gridx = 1;
        tfDireccion = new JTextField(20);
        mainPanel.add(tfDireccion, gbc);

        // Fecha de nacimiento
        gbc.gridx = 0; gbc.gridy++;
        mainPanel.add(new JLabel("Fecha de nacimiento (dd/MM/yyyy):"), gbc);
        gbc.gridx = 1;

        try {
            MaskFormatter mf = new MaskFormatter("##/##/####");
            mf.setPlaceholderCharacter('_');
            tfFechaNacimiento = new JFormattedTextField(mf);
            tfFechaNacimiento.setColumns(20);
        } catch (ParseException ex) {
            tfFechaNacimiento = new JFormattedTextField();
            tfFechaNacimiento.setColumns(20);
        }
        mainPanel.add(tfFechaNacimiento, gbc);


        // Género
        gbc.gridx = 0; gbc.gridy++;
        mainPanel.add(new JLabel("Género:"), gbc);
        gbc.gridx = 1;
        JPanel panelGenero = new JPanel(new FlowLayout(FlowLayout.LEFT));
        rbFemenino = new JRadioButton("Femenino");
        rbMasculino = new JRadioButton("Masculino");
        ButtonGroup bgGenero = new ButtonGroup();
        bgGenero.add(rbFemenino);
        bgGenero.add(rbMasculino);
        panelGenero.add(rbFemenino);
        panelGenero.add(rbMasculino);
        mainPanel.add(panelGenero, gbc);

        // Productos de interés
        gbc.gridx = 0; gbc.gridy++;
        mainPanel.add(new JLabel("Productos de interés:"), gbc);
        gbc.gridx = 1;
        JPanel panelProductos = new JPanel(new FlowLayout(FlowLayout.LEFT));
        cbCargador = new JCheckBox("Cargador");
        cbMemorias = new JCheckBox("Memorias");
        cbFundas = new JCheckBox("Fundas");
        cbOtros = new JCheckBox("Otros");
        panelProductos.add(cbCargador);
        panelProductos.add(cbMemorias);
        panelProductos.add(cbFundas);
        panelProductos.add(cbOtros);
        mainPanel.add(panelProductos, gbc);

        // Servicios de interés
        gbc.gridx = 0; gbc.gridy++;
        mainPanel.add(new JLabel("Servicios de interés:"), gbc);
        gbc.gridx = 1;
        JPanel panelServicios = new JPanel(new FlowLayout(FlowLayout.LEFT));
        cbMantenimiento = new JCheckBox("Mantenimiento");
        cbReparacion = new JCheckBox("Reparación");
        cbLiberacion = new JCheckBox("Liberación de equipos");
        panelServicios.add(cbMantenimiento);
        panelServicios.add(cbReparacion);
        panelServicios.add(cbLiberacion);
        mainPanel.add(panelServicios, gbc);

        // Por dónde nos conoció
        gbc.gridx = 0; gbc.gridy++;
        mainPanel.add(new JLabel("¿Por dónde nos conoció?"), gbc);
        gbc.gridx = 1;
        String[] opciones = {"Facebook", "Instagram", "Reseñas de personas"};
        comboOrigen = new JComboBox<>(opciones);
        mainPanel.add(comboOrigen, gbc);

        // Comentarios adicionales
        gbc.gridx = 0; gbc.gridy++;
        mainPanel.add(new JLabel("Comentarios adicionales:"), gbc);
        gbc.gridx = 1;
        taComentarios = new JTextArea(4, 20);
        JScrollPane spComentarios = new JScrollPane(taComentarios);
        mainPanel.add(spComentarios, gbc);

        // Checkboxes finales
        gbc.gridx = 0; gbc.gridy++;
        gbc.gridwidth = 2;
        cbPromociones = new JCheckBox("Aceptar recibir promociones o boletines");
        mainPanel.add(cbPromociones, gbc);

        gbc.gridy++;
        cbTerminos = new JCheckBox("Acepto términos y condiciones");
        mainPanel.add(cbTerminos, gbc);

        // Botón Enviar
        gbc.gridy++;
        JButton btnEnviar = new JButton("Enviar");
        btnEnviar.addActionListener(e -> validarFormulario());
        mainPanel.add(btnEnviar, gbc);
        // Botón Limpiar
        gbc.gridy++;
        JButton btnLimpiar = new JButton("Limpiar");
        btnLimpiar.addActionListener(e -> limpiarFormulario());
        mainPanel.add(btnLimpiar, gbc);

        // Scroll para manejar formularios largos
        JScrollPane scrollPane = new JScrollPane(mainPanel);
        add(scrollPane, BorderLayout.CENTER);
    }

    private void validarFormulario() {
        String nombre = tfNombre.getText().trim();
        String correo = tfCorreo.getText().trim();
        String telefono = tfTelefono.getText().trim();
        String fechaTexto = tfFechaNacimiento.getText().trim();

        // Validaciones básicas
        if (nombre.isEmpty() || correo.isEmpty() || telefono.isEmpty() || fechaTexto.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Por favor complete todos los campos obligatorios.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Validar correo
        if (!correo.matches("^[\\w-\\.]+@([\\w-]+\\.)+[\\w-]{2,4}$")) {
            JOptionPane.showMessageDialog(this, "Correo electrónico inválido.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Validar teléfono (solo números y al menos 9 dígitos)
        if (!telefono.matches("\\d{9}")) {
            JOptionPane.showMessageDialog(this, "El teléfono debe tener exactamente 9 dígitos numéricos.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }


        // Validación de fecha de nacimiento (dd/MM/yyyy)
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
            sdf.setLenient(false);
            sdf.parse(tfFechaNacimiento.getText());
        } catch (ParseException ex) {
            JOptionPane.showMessageDialog(this,
                    "La fecha de nacimiento debe tener el formato dd/MM/yyyy y ser válida.",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }


        // Validar términos
        if (!cbTerminos.isSelected()) {
            JOptionPane.showMessageDialog(this, "Debe aceptar los términos y condiciones.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }


        mostrarResumen();
    }

    private void mostrarResumen() {
        StringBuilder sb = new StringBuilder();
        sb.append("Nombre: ").append(tfNombre.getText()).append("\n");
        sb.append("Correo: ").append(tfCorreo.getText()).append("\n");
        sb.append("Teléfono: ").append(tfTelefono.getText()).append("\n");
        sb.append("Dirección: ").append(tfDireccion.getText()).append("\n");
        sb.append("Fecha de nacimiento: ").append(tfFechaNacimiento.getText()).append("\n");
        sb.append("Género: ").append(rbFemenino.isSelected() ? "Femenino" : rbMasculino.isSelected() ? "Masculino" : "No seleccionado").append("\n");

        sb.append("Productos de interés: ");
        if (cbCargador.isSelected()) sb.append("Cargador ");
        if (cbMemorias.isSelected()) sb.append("Memorias ");
        if (cbFundas.isSelected()) sb.append("Fundas ");
        if (cbOtros.isSelected()) sb.append("Otros ");
        sb.append("\n");

        sb.append("Servicios de interés: ");
        if (cbMantenimiento.isSelected()) sb.append("Mantenimiento ");
        if (cbReparacion.isSelected()) sb.append("Reparación ");
        if (cbLiberacion.isSelected()) sb.append("Liberación ");
        sb.append("\n");

        sb.append("Nos conoció por: ").append(comboOrigen.getSelectedItem()).append("\n");
        sb.append("Comentarios: ").append(taComentarios.getText()).append("\n");
        sb.append("Promociones: ").append(cbPromociones.isSelected() ? "Sí" : "No").append("\n");
        sb.append("Términos: ").append(cbTerminos.isSelected() ? "Aceptados" : "No aceptados").append("\n");
        JTextArea taResumen = new JTextArea(sb.toString());
        taResumen.setEditable(false);
        taResumen.setBackground(new Color(185, 206, 232)); // Fondo azul claro
        taResumen.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));

        JOptionPane.showMessageDialog(this, new JScrollPane(taResumen), "Resumen", JOptionPane.INFORMATION_MESSAGE);
    }

    private void limpiarFormulario() {
        tfNombre.setText("");
        tfCorreo.setText("");
        tfTelefono.setText("");
        tfDireccion.setText("");
        tfFechaNacimiento.setText("");
        rbFemenino.setSelected(false);
        rbMasculino.setSelected(false);
        cbCargador.setSelected(false);
        cbMemorias.setSelected(false);
        cbFundas.setSelected(false);
        cbOtros.setSelected(false);
        cbMantenimiento.setSelected(false);
        cbReparacion.setSelected(false);
        cbLiberacion.setSelected(false);
        comboOrigen.setSelectedIndex(0);
        taComentarios.setText("");
        cbPromociones.setSelected(false);
        cbTerminos.setSelected(false);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new FormularioRegistro().setVisible(true));
    }
}


