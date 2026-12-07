package vista;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.Font;
import java.awt.event.ActionListener;
import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

/**
 * Ventana del sistema. ENTREGADA POR EL DOCENTE: no necesita modificarla.
 * Solo captura datos (getters) y muestra resultados (mostrar).
 */
public class VentanaMediCitas extends JFrame {

    private JTextField txtCodigo;
    private JTextField txtNombre;
    private JComboBox<String> cmbEspecialidad;
    private JComboBox<String> cmbJornada;
    private JTextField txtCupos;
    private JButton btnRegistrarMedico;
    private JButton btnVerEstado;
    private JTextField txtDocumento;
    private JTextField txtPaciente;
    private JTextField txtEdad;
    private JComboBox<String> cmbEspCita;
    private JComboBox<String> cmbJorCita;
    private JButton btnAgendar;
    private JTextField txtCodigoIncapacidad;
    private JButton btnIncapacitar;
    private JTextArea areaResultados;

    public VentanaMediCitas() {
        setTitle("MEDICITAS - Agenda de citas medicas (Examen A)");
        setSize(980, 640);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        txtCodigo = new JTextField();
        txtCodigo.setName("txtCodigo");
        txtNombre = new JTextField();
        txtNombre.setName("txtNombre");
        cmbEspecialidad = new JComboBox<>(new String[]{"GENERAL", "PEDIATRIA", "ODONTOLOGIA"});
        cmbEspecialidad.setName("cmbEspecialidad");
        cmbJornada = new JComboBox<>(new String[]{"MANANA", "TARDE"});
        cmbJornada.setName("cmbJornada");
        txtCupos = new JTextField();
        txtCupos.setName("txtCupos");
        btnRegistrarMedico = new JButton("Registrar medico");
        btnRegistrarMedico.setActionCommand("REGISTRAR_MEDICO");
        btnVerEstado = new JButton("Ver estado");
        btnVerEstado.setActionCommand("VER_ESTADO");
        txtDocumento = new JTextField();
        txtDocumento.setName("txtDocumento");
        txtPaciente = new JTextField();
        txtPaciente.setName("txtPaciente");
        txtEdad = new JTextField();
        txtEdad.setName("txtEdad");
        cmbEspCita = new JComboBox<>(new String[]{"GENERAL", "PEDIATRIA", "ODONTOLOGIA"});
        cmbEspCita.setName("cmbEspCita");
        cmbJorCita = new JComboBox<>(new String[]{"MANANA", "TARDE"});
        cmbJorCita.setName("cmbJorCita");
        btnAgendar = new JButton("Agendar cita");
        btnAgendar.setActionCommand("AGENDAR");
        txtCodigoIncapacidad = new JTextField();
        txtCodigoIncapacidad.setName("txtCodigoIncapacidad");
        btnIncapacitar = new JButton("Registrar incapacidad");
        btnIncapacitar.setActionCommand("INCAPACITAR");
        areaResultados = new JTextArea();
        areaResultados.setEditable(false);
        areaResultados.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));

        JPanel columna = new JPanel();
        columna.setLayout(new BoxLayout(columna, BoxLayout.Y_AXIS));
        JPanel p1 = new JPanel(new GridLayout(6, 2, 5, 5));
        p1.setBorder(BorderFactory.createTitledBorder("RF1. Medicos"));
        p1.add(new JLabel("Codigo:"));
        p1.add(txtCodigo);
        p1.add(new JLabel("Nombre:"));
        p1.add(txtNombre);
        p1.add(new JLabel("Especialidad:"));
        p1.add(cmbEspecialidad);
        p1.add(new JLabel("Jornada:"));
        p1.add(cmbJornada);
        p1.add(new JLabel("Cupos de citas:"));
        p1.add(txtCupos);
        p1.add(btnRegistrarMedico);
        p1.add(btnVerEstado);
        columna.add(p1);
        JPanel p2 = new JPanel(new GridLayout(6, 2, 5, 5));
        p2.setBorder(BorderFactory.createTitledBorder("RF2. Agendar cita"));
        p2.add(new JLabel("Documento paciente:"));
        p2.add(txtDocumento);
        p2.add(new JLabel("Nombre paciente:"));
        p2.add(txtPaciente);
        p2.add(new JLabel("Edad:"));
        p2.add(txtEdad);
        p2.add(new JLabel("Especialidad:"));
        p2.add(cmbEspCita);
        p2.add(new JLabel("Jornada:"));
        p2.add(cmbJorCita);
        p2.add(new JLabel(""));
        p2.add(btnAgendar);
        columna.add(p2);
        JPanel p3 = new JPanel(new GridLayout(2, 2, 5, 5));
        p3.setBorder(BorderFactory.createTitledBorder("RF3. Incapacidad de medico"));
        p3.add(new JLabel("Codigo medico:"));
        p3.add(txtCodigoIncapacidad);
        p3.add(new JLabel(""));
        p3.add(btnIncapacitar);
        columna.add(p3);

        JPanel izquierda = new JPanel(new BorderLayout());
        izquierda.add(columna, BorderLayout.NORTH);

        JScrollPane scroll = new JScrollPane(areaResultados);
        scroll.setBorder(BorderFactory.createTitledBorder("Resultados"));

        setLayout(new BorderLayout(8, 8));
        add(izquierda, BorderLayout.WEST);
        add(scroll, BorderLayout.CENTER);
    }

    public void agregarOyente(ActionListener oyente) {
        btnRegistrarMedico.addActionListener(oyente);
        btnVerEstado.addActionListener(oyente);
        btnAgendar.addActionListener(oyente);
        btnIncapacitar.addActionListener(oyente);
    }

    public String getCodigo() {
        return txtCodigo.getText().trim();
    }
    public String getNombre() {
        return txtNombre.getText().trim();
    }
    public String getEspecialidad() {
        return (String) cmbEspecialidad.getSelectedItem();
    }
    public String getJornada() {
        return (String) cmbJornada.getSelectedItem();
    }
    public String getCupos() {
        return txtCupos.getText().trim();
    }
    public String getDocumento() {
        return txtDocumento.getText().trim();
    }
    public String getPaciente() {
        return txtPaciente.getText().trim();
    }
    public String getEdad() {
        return txtEdad.getText().trim();
    }
    public String getEspCita() {
        return (String) cmbEspCita.getSelectedItem();
    }
    public String getJorCita() {
        return (String) cmbJorCita.getSelectedItem();
    }
    public String getCodigoIncapacidad() {
        return txtCodigoIncapacidad.getText().trim();
    }

    public void mostrar(String texto) {
        areaResultados.append(texto + "\n\n");
        areaResultados.setCaretPosition(areaResultados.getDocument().getLength());
    }
}
