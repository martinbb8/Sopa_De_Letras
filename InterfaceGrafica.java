package SopaDeLetras;

import javax.swing.*;
import java.awt.*;
import java.awt.GraphicsEnvironment;
import java.awt.GraphicsDevice;
import java.awt.Rectangle;
import java.util.ArrayList;
import java.util.List;

public class InterfaceGrafica extends JFrame {
    private static final long serialVersionUID = 1L;
    JPanel panelSuperior;
    JPanel panelOeste;
    JPanel panelEste;
    JPanel panelCentro;
    JPanel panelInferior;
    private JButton btnIniciarJuego;
    private JButton[][] botonesTablero;
    private JTextArea palabrasTextArea;
    private JTextArea palabrasEncontradasTextArea;
    private JRadioButton informaticaRadioButton;
    private JRadioButton inglesRadioButton;
    private JRadioButton personalizadoRadioButton;
    private JRadioButton siRadioButton;
    private JRadioButton noRadioButton;
    private List<String> palabrasParaEncontrar;
    private List<String> palabrasEncontradas;
    private String[] opciones1;
    private String[] opciones2;
    private JComboBox<String> comboBox1;
    private JComboBox<String> comboBox2;
    private ManejadorSeleccion manejador;

    public InterfaceGrafica() {
        setTitle("Sopa de Letras");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        ajustarPantalla();

        palabrasParaEncontrar = new ArrayList<>();
        palabrasEncontradas = new ArrayList<>();

        zonaNorte();
        zonaOeste();
        zonaEste();
        zonaCentro();
        zonaSur();

        manejador = new ManejadorSeleccion(botonesTablero, palabrasParaEncontrar, palabrasEncontradas, palabrasEncontradasTextArea);
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                botonesTablero[i][j].addActionListener(manejador);
            }
        }
        ajustarPantalla();

        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setResizable(false);
    }

    private void ajustarPantalla() {
        GraphicsEnvironment env = GraphicsEnvironment.getLocalGraphicsEnvironment();
        GraphicsDevice device = env.getDefaultScreenDevice();
        Rectangle bounds = device.getDefaultConfiguration().getBounds();
        setBounds(bounds);

        int anchoPantalla = getWidth();
        int alturaNorte = (panelSuperior != null) ? panelSuperior.getPreferredSize().height : 0;
        int alturaSur = (panelInferior != null) ? panelInferior.getPreferredSize().height : 0;
        int espacioVerticalOcupado = alturaNorte + alturaSur;
        int ladoCuadradoEstimado = getHeight() - espacioVerticalOcupado;
        int anchoTotalEsteOeste = anchoPantalla - ladoCuadradoEstimado;
        int anchoEste = anchoTotalEsteOeste / 2;
        int anchoOeste = anchoTotalEsteOeste - anchoEste;

        if (panelEste != null) {
            panelEste.setPreferredSize(new Dimension(anchoEste, panelEste.getPreferredSize().height));
        }
        if (panelOeste != null) {
            panelOeste.setPreferredSize(new Dimension(anchoOeste, panelOeste.getPreferredSize().height));
        }

        revalidate();
    }

    private void zonaNorte() {
        panelSuperior = new JPanel(new GridLayout(5, 1));
        JLabel tituloLabel = new JLabel("***** Bienvenido a la sopa de letras *****");
        tituloLabel.setHorizontalAlignment(SwingConstants.CENTER);
        tituloLabel.setFont(new Font("Arial", Font.BOLD | Font.ITALIC | Font.BOLD, 16));
        panelSuperior.add(tituloLabel);

        JPanel panelOpciones = new JPanel(new GridLayout(1, 7));
        personalizadoRadioButton = new JRadioButton("Personalizado");
        informaticaRadioButton = new JRadioButton("DAM/DAW");
        inglesRadioButton = new JRadioButton("INGLÉS");
        personalizadoRadioButton.setSelected(true);
        ButtonGroup opcionesGroup = new ButtonGroup();
        opcionesGroup.add(personalizadoRadioButton);
        opcionesGroup.add(informaticaRadioButton);
        opcionesGroup.add(inglesRadioButton);
        panelOpciones.add(new JLabel("  Elige una opción : ==>"));
        panelOpciones.add(new JLabel(""));
        panelOpciones.add(informaticaRadioButton);
        panelOpciones.add(new JLabel(""));
        panelOpciones.add(personalizadoRadioButton);
        panelOpciones.add(new JLabel(""));
        panelOpciones.add(inglesRadioButton);
        panelSuperior.add(panelOpciones);

        JPanel panelOpciones2 = new JPanel(new GridLayout(1, 7));
        opciones1 = new String[]{"Lenguaje de Marcas", "Base de Datos", "Entorno de Desarrollo", "Programación"};
        opciones2 = new String[]{"Cuerpo humano", "Cosas de casa", "Partes de una ciudad", "Informática"};
        comboBox1 = new JComboBox<>(opciones1);
        comboBox2 = new JComboBox<>(opciones2);
        panelOpciones2.add(new JLabel("  Elige un tema (desplegable): ==>"));
        panelOpciones2.add(comboBox1);
        panelOpciones2.add(new JLabel(""));
        panelOpciones.add(new JLabel(""));
        panelOpciones.add(new JLabel(""));
        panelOpciones2.add(comboBox2);
        panelOpciones2.add(new JLabel(""));
        panelSuperior.add(panelOpciones2);

        panelSuperior.add(new JLabel(""));
        add(panelSuperior, BorderLayout.NORTH);
    }

    private void zonaOeste() {
        panelOeste = new JPanel();
        panelOeste.setLayout(new BoxLayout(panelOeste, BoxLayout.Y_AXIS));
        panelOeste.setBorder(BorderFactory.createEmptyBorder(0, 20, 0, 20));

        panelOeste.add(new JLabel("Mostrar palabras"));
        siRadioButton = new JRadioButton("Sí");
        noRadioButton = new JRadioButton("No");
        noRadioButton.setSelected(true);
        ButtonGroup mostrarPalabrasGroup = new ButtonGroup();
        mostrarPalabrasGroup.add(siRadioButton);
        mostrarPalabrasGroup.add(noRadioButton);
        JPanel radioPanel = new JPanel();
        radioPanel.add(siRadioButton);
        radioPanel.add(noRadioButton);
        panelOeste.add(radioPanel);
        palabrasTextArea = new JTextArea(5, 20);
        panelOeste.add(palabrasTextArea);
        panelOeste.add(new JLabel("Palabras encontradas"));
        palabrasEncontradasTextArea = new JTextArea(5, 20);
        panelOeste.add(palabrasEncontradasTextArea);
        add(panelOeste, BorderLayout.WEST);
    }

    private void zonaEste() {
        panelEste = new JPanel();
        panelEste.setLayout(new BoxLayout(panelEste, BoxLayout.Y_AXIS));
        panelEste.setBorder(BorderFactory.createEmptyBorder(0, 20, 0, 20));
        JTextArea reglasTextArea = new JTextArea("\n" +
                "                                        Reglas del juego\n\n" +
                "    Puedes jugar de forma Personalizada donde escribirás tu\n    mismo las palabras que quieres buscar.\n\n" +
                "    Tambien puedes elegir  \"DAM/DAW\" o \"INGLÉS\" y un tema \n    para buscar palabras relacionadas con la opción elegida.\n\n" +
                "    Además puedes optar por mostrar las palabras que tienes\n    que buscar marcando la opción \"si\" situado en la parte\n    izquierda.\n\n" +
                "    Para seleccionar la palabra que hayas encontrado,\n" +
                "    Haz un primer clic en la letra de inicio de palabra, y\n" +
                "    Un segundo clic en la letra de final de palabra.\n\n    Las palabras podrán aparecer en:\n    Horizontal Vertical, Diagonal o Invertida.\n\n" +
                "    Una misma letra puede coincidir con varias palabras.");
        reglasTextArea.setFont(new Font("Arial", Font.PLAIN, 12));
        reglasTextArea.setEditable(false);
        reglasTextArea.setLineWrap(true);
        reglasTextArea.setWrapStyleWord(true);
        panelEste.add(reglasTextArea);
        add(panelEste, BorderLayout.EAST);
    }

    private void zonaCentro() {
        panelCentro = new JPanel(new GridLayout(10, 10));
        botonesTablero = new JButton[10][10];
        Font fuenteBotones = new Font("Arial", Font.BOLD, 18);
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                botonesTablero[i][j] = new JButton();
                botonesTablero[i][j].setText("");
                botonesTablero[i][j].setFont(fuenteBotones);
                panelCentro.add(botonesTablero[i][j]);
            }
        }
        add(panelCentro, BorderLayout.CENTER);
    }

    private void zonaSur() {
        panelInferior = new JPanel(new GridLayout(3, 1));
        panelInferior.add(new JLabel(""));
        JPanel panelBotones = new JPanel(new GridLayout(1, 7));
        btnIniciarJuego = new JButton("NUEVO JUEGO");
        panelBotones.add(new JLabel(""));
        panelBotones.add(new JLabel(""));
        panelBotones.add(btnIniciarJuego);
        panelBotones.add(new JLabel(""));
        panelBotones.add(new JLabel(""));
        panelBotones.add(new JLabel(""));
        panelInferior.add(panelBotones);
        panelInferior.add(new JLabel(""));
        add(panelInferior, BorderLayout.SOUTH);
    }
    public void setPalabrasParaEncontrar(List<String> palabras) {
        this.palabrasParaEncontrar = palabras;
        ManejadorSeleccion nuevoManejador = new ManejadorSeleccion(botonesTablero, palabrasParaEncontrar, palabrasEncontradas, palabrasEncontradasTextArea);
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                botonesTablero[i][j].removeActionListener(manejador);
                botonesTablero[i][j].addActionListener(nuevoManejador);
            }
        }
        manejador = nuevoManejador;
    }
    public List<String> getPalabrasEncontradas() {return palabrasEncontradas; }
    public List<String> getPalabrasParaEncontrar() {  return palabrasParaEncontrar; }
    public JComboBox<String> getcomboBox1() { return comboBox1; }
    public JComboBox<String> getcomboBox2() { return comboBox2; }
    public JButton getBtnIniciarJuego() { return btnIniciarJuego; }
    public JButton[][] getBotonesTablero() { return botonesTablero; }
    public JTextArea getPalabrasTextArea() { return palabrasTextArea; }
    public JTextArea getPalabrasEncontradasTextArea() { return palabrasEncontradasTextArea; }
    public JRadioButton getInformaticaRadioButton() { return informaticaRadioButton; }
    public JRadioButton getInglesRadioButton() { return inglesRadioButton; }
    public JRadioButton getPersonalizadoRadioButton() { return personalizadoRadioButton; }
    public JRadioButton getSiRadioButton() { return siRadioButton; }
    public JRadioButton getNoRadioButton() { return noRadioButton; }
}