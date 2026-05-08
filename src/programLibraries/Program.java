package programLibraries;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.JMenuBar;
import javax.swing.JMenu;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JTabbedPane;
import java.awt.Panel;
import java.awt.Rectangle;
import java.awt.Color;
import java.awt.Component;

import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFileChooser;
import javax.swing.UIManager;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.JTextField;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.awt.event.ActionEvent;
import javax.swing.JList;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.ScrollPaneConstants;
import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeEvent;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;

@SuppressWarnings("unused")
/**
 * El objeto principal del sistema que corresponde con la ventana inicial
 * @author clcardenas@unah.hn
 * @version 0.1.3
 * @date 11/08/24
 * @since 31/07/24
 * */
public class Program extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JPanel contentPaneAboutIt;
	private JPanel contentPaneInstruction;
	private JFrame aboutIt;
	private JFrame instruction;
	private JMenu mnArchive;
	private JMenu mnHelp;
	private JMenuBar menuBar;
	private JMenuItem mntmEliminatedSerialized;
	private JMenuItem mntmExit;
	private JMenuItem mntmAboutIt;
	private JMenuItem mntmInstruction;
	private JTabbedPane tabbedPane;
	private Panel exceptionPanel;
	private CounterButton btnFormatNumber;
	private CounterButton btnCantFly;
	private CounterButton btnPlayerInWater;
	private CounterButton btnNeedsAKeyToOpen;
	private JCheckBox chckbxError;
	private JLabel lblErrorFormatNumber;
	private JLabel lblExcepcinFormatnumber;
	private JLabel lblErrorPlayerinwater;
	private JLabel lblErrorCantfly;
	private JLabel lblExcepcinPlayerinwater;
	private JLabel lblExcepcinCantfly;
	private JLabel lblfnCounterError;
	private JLabel lblpinCounterError;
	private JLabel lblcfCounterError;
	private JLabel lblcfCounterException;
	private JLabel lblpinCounterException;
	private JLabel lblfnCounterException;
	private JLabel lblErrorNeedsAKeyToOpen;
	private JLabel lblnektoCounterError;
	private JLabel lblExcepcinNeedsAKeyToOpen;
	private JLabel lblnektoCounterException;
	private Panel externPanel;
	private JButton btnMousePad;
	private JButton btnConsole;
	private JButton btnHTOP;
	private JButton btnGoogle;
	private Panel threadPanel;
	private JButton btnProcess;
	private JLabel lblFactorial;
	private JLabel lblFibonacci;
	private JLabel lblImpares;
	private Panel archivePanel;
	private JButton btnOpen;
	private JLabel lblOpen;
	private JScrollPane spFactorial;
	private JTextArea txtAreaFactorial;
	private JScrollPane spFibonacci;
	private JTextArea txtAreaFibonacci;
	private JScrollPane spOdd;
	private JTextArea txtOdd;
	private SaveStateData ssd;
	private JTextArea textArea;

	/**
	 * Metodo principal del sistema, que inicia el hilo que dibuja la ventana, junto con los hilos 
	 * secundarios que ejecuta el programa.
	 * @author clcardenas@unah.hn
	 * @version 0.1.3
	 * @date 11/08/24
	 * @since 31/07/24
	 * 
	 * @param args Son los argumentos iniciales con los que se inicia de forma natural la ventana
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Program frame = new Program();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Constructor de la ventana principal, donde se dibujan los controles necesarios para interactuar con el usuario
	 * @author clcardenas@unah.hn
	 * @version 0.1.3
	 * @date 11/08/24
	 * @since 31/07/24
	 */
	public Program() {
		setTitle("PROYECTO PII - IS-210");
		setResizable(false);
		this.ssd = Serialization.read();
		
		setAutoRequestFocus(false);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(0, 0, 793, 466);
		this.setLocationRelativeTo(null);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		menuBar = new JMenuBar();
		menuBar.setBounds(0, 0, 791, 21);
		contentPane.add(menuBar);
		
		mnArchive = new JMenu("Archivo");
		mnArchive.setFont(new Font("Dialog", Font.BOLD | Font.ITALIC, 12));
		menuBar.add(mnArchive);
		
		mntmEliminatedSerialized = new JMenuItem("Borrar modelo de datos");
		mntmEliminatedSerialized.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Serialization.delete();
			}
		});
		mnArchive.add(mntmEliminatedSerialized);
		
		mntmExit = new JMenuItem("Salir");
		mntmExit.addActionListener(new ActionListener() {
			/**
			 * Accion que inicia una ventana emergente para cerrar el programa preguntando si desea cerrarlo o no.
			 * @author clcardenas@unah.hn
			 * @version 0.1.0
			 * @date 01/08/24
			 * 
			 * @params e Parametro para que el sistema detecte cuando se hace un click a cierto icono.
			 * */
			public void actionPerformed(ActionEvent e) {
				JFrame exit = new JFrame("Salir");
				if(JOptionPane.showConfirmDialog(exit, "¿Deseas cerrar el programa?", "Salir", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_NO_OPTION) {
					System.exit(0);
				}
			}
		});
		mnArchive.add(mntmExit);
		
		mnHelp = new JMenu("Ayuda");
		mnHelp.setFont(new Font("Dialog", Font.BOLD | Font.ITALIC, 12));
		menuBar.add(mnHelp);
		
		mntmAboutIt = new JMenuItem("Acerca de");
		mnHelp.add(mntmAboutIt);
		contentPaneAboutIt = new JPanel();
		contentPaneAboutIt.setBorder(new EmptyBorder(5, 5, 5, 5));
		aboutIt = new JFrame();
		mntmAboutIt.addActionListener(new ActionListener() {
			/**
			 * Metodo para dibujar una nueva ventana llamada "Acerca de"
			 * @author clcarndeas@unah.hn
			 * @version 0.1.0
			 * @date 01/08/24
			 * 
			 *  @params e Parametro para que el sistema detecte cuando se hace un click a cierto icono.
			 * */
			public void actionPerformed(ActionEvent e) {
				if(!aboutIt.isVisible()) {
					aboutIt.setResizable(false);
					aboutIt.setTitle("Acerca De");
					setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
					aboutIt.setBounds(0, 0, 500, 400);
					aboutIt.setLocationRelativeTo(contentPane);
					
					contentPaneAboutIt = new JPanel();
					contentPaneAboutIt.setLayout(new BoxLayout(contentPaneAboutIt, BoxLayout.Y_AXIS));
					contentPaneAboutIt.setBorder(new EmptyBorder(5,5,5,5));
					
					JLabel lblAboutIt = new JLabel("<html><u> P-II-PROYECT  </u></html>");
					lblAboutIt.setFont(new Font("Dialog", Font.BOLD, 30));
					lblAboutIt.setFont(new Font("Dialog", 1, 30));
					lblAboutIt.setBounds(10, 10, 10, 10);
					
					JLabel lblAboutIt_2 = new JLabel("<html><br><u> Hecho por Cristhian Leandro Cárdenas Aguilar </u></br></html>");
					lblAboutIt_2.setFont(new Font("Dialog", 3, 14));
					lblAboutIt_2.setForeground(new Color(0, 128, 128));
					lblAboutIt_2.setBounds(5, 5, 5, 5);
					JLabel lblAbouIt_3 = new JLabel("Numero de Cuenta: 20231002983");
					lblAbouIt_3.setFont(new Font("Dialog", 3, 14));
					lblAbouIt_3.setForeground(new Color(0, 128, 128));
					lblAbouIt_3.setBounds(5, 5, 5, 5);
					JLabel lblAbouIt_4 = new JLabel("Correo Institucional: clcardenas@unah.hn");
					lblAbouIt_4.setFont(new Font("Dialog", 3, 14));
					lblAbouIt_4.setForeground(new Color(0, 128, 128));
					lblAbouIt_4.setBounds(5, 5, 5, 5);
					JLabel lblAbouIt_5 = new JLabel("Asignatura: Programacion II (IS-210)");
					lblAbouIt_5.setFont(new Font("Dialog", 3, 14));
					lblAbouIt_5.setForeground(new Color(0, 128, 128));
					lblAbouIt_5.setBounds(5, 5, 5, 5);
					JLabel lblAbouIt_6 = new JLabel("Fecha: 17 de Agosto del 2024");
					lblAbouIt_6.setFont(new Font("Dialog", 3, 14));
					lblAbouIt_6.setForeground(new Color(0, 128, 128));
					lblAbouIt_6.setBounds(5, 5, 5, 5);
					JLabel lblAbouIt_7 = new JLabel("Docente: Ingenierio José Manuel Inestroza Murillo");
					lblAbouIt_7.setFont(new Font("Dialog", 3, 14));
					lblAbouIt_7.setForeground(new Color(0, 128, 128));
					lblAbouIt_7.setBounds(5, 5, 5, 5);
					JLabel lblAbouIt_8 = new JLabel("<html><br> Este programa hace varias funcionalidades al mismo tiempo como contar cuantas veces se presiona un boton, abrir programas externos del programa, calcular procesos matematicos y abrir archivos del disco duro. </br></html>");
					lblAbouIt_8.setFont(new Font("Dialog", 3, 12));
					lblAbouIt_8.setBounds(5, 5, 5, 5);
					JLabel lblAbouIt_9 = new JLabel("<html><br> La funcionalidad principal del programa esta en el clase Program donde en otras clases vamos a estar manejando flujos de datos como el serializable donde estara guardando cada acción que se realiza en el programa y la clase SaveStateData ya que dentro de la clase tenemos todo lo que queremos que se vaya a serializar.  </b></html>");
					lblAbouIt_9.setFont(new Font("Dialog", 3, 12));
					lblAbouIt_9.setBounds(5, 5, 5, 5);
					
					contentPaneAboutIt.setBackground(Color.LIGHT_GRAY);
					aboutIt.setContentPane(contentPaneAboutIt);
					contentPaneAboutIt.add(lblAboutIt);
					contentPaneAboutIt.add(lblAboutIt_2);
					contentPaneAboutIt.add(lblAbouIt_3);
					contentPaneAboutIt.add(lblAbouIt_4);
					contentPaneAboutIt.add(lblAbouIt_5);
					contentPaneAboutIt.add(lblAbouIt_6);
					contentPaneAboutIt.add(lblAbouIt_7);
					contentPaneAboutIt.add(lblAbouIt_8);
					contentPaneAboutIt.add(lblAbouIt_9);
					aboutIt.setAlwaysOnTop(true);
					aboutIt.setVisible(true);
				}
			}
		});
		
		mntmInstruction = new JMenuItem("Instrucciónes");
		mnHelp.add(mntmInstruction);
		contentPaneInstruction = new JPanel();
		contentPaneInstruction.setBorder(new EmptyBorder(5, 5, 5, 5));
		instruction = new JFrame();
		mntmInstruction.addActionListener(new ActionListener() {
			/**
			 * Metodo para dibujar una nueva ventana llamada "Instrucciones"
			 * @author clcarndeas@unah.hn
			 * @version 0.1.0
			 * @date 01/08/24
			 * 
			 *  @params e Parametro para que el sistema detecte cuando se hace un click a cierto icono.
			 * */
			public void actionPerformed(ActionEvent e) {
				if(!instruction.isVisible()) {
					instruction.setResizable(false);
					instruction.setTitle("Instrucciones");
					setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
					instruction.setBounds(0, 0, 500, 450);
					instruction.setLocationRelativeTo(contentPane);
					
					contentPaneInstruction = new JPanel();
					contentPaneInstruction.setLayout(new BoxLayout(contentPaneInstruction, BoxLayout.Y_AXIS));
					contentPaneInstruction.setBorder(new EmptyBorder(5,5,5,5));
					
					JLabel lblInstruction = new JLabel("<html><u> INSTRUCCIONES  </u></html>");
					lblInstruction.setFont(new Font("Dialog", Font.BOLD, 30));
					lblInstruction.setFont(new Font("Dialog", 1, 30));
					lblInstruction.setBounds(10, 10, 10, 10);
					
					JLabel lblInstruction_1 = new JLabel("<html> Tenemos 4 pestañas donde cada una hace diferentes funciones: <br> -Excepciónes: Se preiosna cualquier boton que este en la ventana y cada vez que se presione se estara contando las veces que haya presionado la excepción o el error seleccionado.  </br> <br> -Programas Externos: Al presionar cualquiera de los bontones se abrira una aplicación de linux mediante consola o un programa basico del sistema operativo. </br> <br> -Multi Hilo:Al presionar el boton *Procesar* comenzara a ejecutar al mismo tiempo 3 funciónes matematicas tal como *Fibonacci*, *Factorial* y *Numeros Impares*. </br> <br> Archivos: AL presionar abrir se abrira un seleccionador de archivos ayudandolo a seleccionar el archivo que aparezca en la casilla en azul claro que esta en la ventana tambien moestrando en el texto de arriba la ubicación del archivo actual. </br> <br> Ya que todo consta de botones tenemos en la parte superior del menu sobre borrar los datos guardados en la casilla que dice *Borrar Modelo de Datos* asi teniendo un programa en fabrica asi para que pueda comenzar a hacer todo lo explicado devuelta. </br> </html>");
					lblInstruction_1.setFont(new Font("Dialog", 1, 14));
					lblInstruction_1.setForeground(new Color(0, 128, 128));
					lblInstruction_1.setBounds(10, 10, 10, 10);
					
					contentPaneInstruction.setBackground(Color.LIGHT_GRAY);
					instruction.setContentPane(contentPaneInstruction);
					contentPaneInstruction.add(lblInstruction);
					contentPaneInstruction.add(lblInstruction_1);
					instruction.setAlwaysOnTop(true);
					instruction.setVisible(true);
				}
			}
		});
		
		
		tabbedPane = new JTabbedPane(JTabbedPane.TOP);
		tabbedPane.setBounds(12, 26, 767, 403);
		contentPane.add(tabbedPane);
		
		exceptionPanel = new Panel();
		exceptionPanel.setBackground(new Color(184, 207, 229));
		tabbedPane.addTab("Excepciones", null, exceptionPanel, null);
		exceptionPanel.setLayout(null);
		
		chckbxError = new JCheckBox("Es error");
		chckbxError.addActionListener(new ActionListener() {
			/**
			 * Metodo para cambiar los nombres de los botones de la primera ventana del programa.
			 * @author clcarndeas@unah.hn
			 * @version 0.1.0
			 * @date 01/08/24
			 * 
			 * @params e Parametro para que el sistema detecte cuando haya marcado con un check el boton.
			 * */
			public void actionPerformed(ActionEvent e) {
				if(chckbxError.isSelected()) {
					btnFormatNumber.setText("Producir Error FormatNumber");
					btnCantFly.setText("Producir Error Can´tFly");
					btnPlayerInWater.setText("Producir Error PLayerInWater");
					btnNeedsAKeyToOpen.setText("Producir Error NeedsAKeyToOpen");
				}else {
					btnFormatNumber.setText("Producir Excepción FormatNumber");
					btnCantFly.setText("Producir Excepción Can´tFly");
					btnPlayerInWater.setText("Producir Excepción PLayerInWater");
					btnNeedsAKeyToOpen.setText("Producir Excepción NeedsAKeyToOpen");
				}
			}
		});
		chckbxError.setBackground(UIManager.getColor("Button.shadow"));
		chckbxError.setBounds(340, 181, 81, 23);
		exceptionPanel.add(chckbxError);
		
		lblErrorFormatNumber = new JLabel("Error FormatNumber");
		lblErrorFormatNumber.setBounds(12, 254, 178, 15);
		exceptionPanel.add(lblErrorFormatNumber);
		
		lblExcepcinFormatnumber = new JLabel("Excepción FormatNumber");
		lblExcepcinFormatnumber.setBounds(12, 303, 178, 15);
		exceptionPanel.add(lblExcepcinFormatnumber);
		
		lblErrorPlayerinwater = new JLabel("Error PlayerInWater");
		lblErrorPlayerinwater.setBounds(217, 254, 144, 15);
		exceptionPanel.add(lblErrorPlayerinwater);
		
		lblErrorCantfly = new JLabel("Error CantFly");
		lblErrorCantfly.setBounds(413, 254, 111, 15);
		exceptionPanel.add(lblErrorCantfly);
		
		lblExcepcinPlayerinwater = new JLabel("Excepción PlayerInWater");
		lblExcepcinPlayerinwater.setBounds(202, 303, 175, 15);
		exceptionPanel.add(lblExcepcinPlayerinwater);
		
		lblExcepcinCantfly = new JLabel("Excepción CantFly");
		lblExcepcinCantfly.setBounds(401, 303, 135, 15);
		exceptionPanel.add(lblExcepcinCantfly);
		
		lblfnCounterError = ssd.getLblfnCounterError();
		exceptionPanel.add(lblfnCounterError);
		
		lblpinCounterError = ssd.getLblpinCounterError();
		exceptionPanel.add(lblpinCounterError);
		
		lblpinCounterException = ssd.getLblpinCounterException();
		exceptionPanel.add(lblpinCounterException);
		
		lblcfCounterError = ssd.getLblcfCounterError();
		exceptionPanel.add(lblcfCounterError);
		
		lblcfCounterException = ssd.getLblcfCounterException();
		exceptionPanel.add(lblcfCounterException);
		
		lblfnCounterException = ssd.getLblfnCounterException();
		exceptionPanel.add(lblfnCounterException);
		
		lblErrorNeedsAKeyToOpen = new JLabel("Error NeedsAKeyToOpen");
		lblErrorNeedsAKeyToOpen.setBounds(584, 254, 178, 15);
		exceptionPanel.add(lblErrorNeedsAKeyToOpen);
		
		lblnektoCounterError = ssd.getLblnektoCounterError();
		exceptionPanel.add(lblnektoCounterError);
		
		lblExcepcinNeedsAKeyToOpen = new JLabel("Excepción NeedsAKeyToOpen");
		lblExcepcinNeedsAKeyToOpen.setBounds(548, 303, 208, 15);
		exceptionPanel.add(lblExcepcinNeedsAKeyToOpen);
		
		lblnektoCounterException = ssd.getLblnektoCounterException();
		exceptionPanel.add(lblnektoCounterException);
		
		externPanel = new Panel();
		tabbedPane.addTab("Programas Externos", null, externPanel, null);
		externPanel.setLayout(null);
		
		btnMousePad = new JButton("Llamar a MousePad");
		btnMousePad.addActionListener(new ActionListener() {
			/**
			 * Metodo para ejecutar el programa
			 * @author clcarndeas@unah.hn
			 * @version 0.1.0
			 * @date 11/08/24
			 * 
			 *  @params e Parametro para que el sistema detecte cuando se hace un click a cierto icono.
			 * */
			public void actionPerformed(ActionEvent e) {
				SubProcess mousePad = new SubProcess();
				mousePad.openMousepad();
			}
		});
		btnMousePad.setBounds(227, 104, 307, 35);
		externPanel.add(btnMousePad);
		
		btnConsole = new JButton("Llamar a Consola");
		btnConsole.addActionListener(new ActionListener() {
			/**
			 * Metodo para ejecutar el programa
			 * @author clcarndeas@unah.hn
			 * @version 0.1.0
			 * @date 11/08/24
			 * 
			 *  @params e Parametro para que el sistema detecte cuando se hace un click a cierto icono.
			 * */
			public void actionPerformed(ActionEvent e) {
				SubProcess console = new SubProcess();
				console.openConsole();
			}
		});
		btnConsole.setBounds(227, 150, 307, 35);
		externPanel.add(btnConsole);
		
		btnHTOP = new JButton("Llamar HTOP en Consola");
		btnHTOP.addActionListener(new ActionListener() {
			/**
			 * Metodo para ejecutar el programa
			 * @author clcarndeas@unah.hn
			 * @version 0.1.0
			 * @date 11/08/24
			 * 
			 *  @params e Parametro para que el sistema detecte cuando se hace un click a cierto icono.
			 * */
			public void actionPerformed(ActionEvent e) {
				SubProcess htop = new SubProcess();
				htop.openHTOP();
			}
		});
		btnHTOP.setBounds(227, 197, 307, 35);
		externPanel.add(btnHTOP);
		
		btnGoogle = new JButton("Llamar a PING Google.com en Consola");
		btnGoogle.addActionListener(new ActionListener() {
			/**
			 * Metodo para ejecutar el programa
			 * @author clcarndeas@unah.hn
			 * @version 0.1.0
			 * @date 11/08/24
			 * 
			 *  @params e Parametro para que el sistema detecte cuando se hace un click a cierto icono.
			 * */
			public void actionPerformed(ActionEvent e) {
				SubProcess ping = new SubProcess();
				ping.openPing();
			}
		});
		btnGoogle.setBounds(227, 244, 307, 35);
		externPanel.add(btnGoogle);
		
		threadPanel = new Panel();
		threadPanel.setBackground(UIManager.getColor("Button.shadow"));
		tabbedPane.addTab("Multi Hilo", null, threadPanel, null);
		threadPanel.setLayout(null);
		
		btnProcess = new JButton("Procesar");
		btnProcess.addActionListener(new ActionListener() {
			/**
			 * Metodo que inicializa los hilos de factorial, fibonacci y numeros impares
			 * @author clcarndeas@unah.hn
			 * @version 0.1.0
			 * @date 01/08/24
			 * 
			 * */
			public void actionPerformed(ActionEvent e) {

					JOptionPane.showMessageDialog(null, "Procediendo a ejecutar los hilos", "Mensaje", JOptionPane.PLAIN_MESSAGE);
					Thread factorial = new Thread(new Factorial(txtAreaFactorial));
					Thread fibonacci = new Thread(new Fibonacci(txtAreaFibonacci));
					Thread odd = new Thread(new Odd(txtOdd));
					
					factorial.start();
					fibonacci.start();
					odd.start();	
				
					btnProcess.setEnabled(false);
			}
		});
		btnProcess.setBounds(322, 28, 117, 25);
		threadPanel.add(btnProcess);
		
		lblFactorial = new JLabel("Factorial N<=40");
		lblFactorial.setBounds(12, 70, 127, 15);
		threadPanel.add(lblFactorial);
		
		lblFibonacci = new JLabel("Fibonacci N<=50");
		lblFibonacci.setBounds(322, 70, 117, 15);
		threadPanel.add(lblFibonacci);
		
		lblImpares = new JLabel("Impares N<=2,000,000");
		lblImpares.setBounds(583, 70, 167, 15);
		threadPanel.add(lblImpares);
		
		spFactorial = new JScrollPane();
		spFactorial.setBounds(22, 97, 200, 267);
		threadPanel.add(spFactorial);
		
		txtAreaFactorial = ssd.getTxtAreaFactorial();
		spFactorial.setViewportView(txtAreaFactorial);
		
		spFibonacci = new JScrollPane();
		spFibonacci.setBounds(284, 97, 200, 267);
		threadPanel.add(spFibonacci);
		
		txtAreaFibonacci = ssd.getTxtAreaFibonacci();
		spFibonacci.setViewportView(txtAreaFibonacci);
		
		spOdd = new JScrollPane();
		spOdd.setBounds(550, 97, 200, 267);
		threadPanel.add(spOdd);
		
		txtOdd = ssd.getTxtOdd();
		spOdd.setViewportView(txtOdd);
		
		archivePanel = new Panel();
		tabbedPane.addTab("Archivos", null, archivePanel, null);
		archivePanel.setLayout(null);
		
		textArea = ssd.getTextArea();
		archivePanel.add(textArea);
		
		lblOpen = ssd.getLblOpen();
		archivePanel.add(lblOpen);
		
		btnOpen = new JButton("Abrir");
		btnOpen.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				JFileChooser fileDialog = new JFileChooser();
				int value = fileDialog.showOpenDialog(null);
				
				if(value == JFileChooser.APPROVE_OPTION) {
					File file = fileDialog.getSelectedFile();
					lblOpen.setText(file.getAbsolutePath());
					fileReader(file);
					Serialization.Save(ssd);
				}
				
			}
		});
		btnOpen.setBounds(633, 24, 117, 25);
		archivePanel.add(btnOpen);
		
		
		/**
		 * Se cambia de un JButton a la nueva clase que creamos "CounterButton" para tener todas las funciones que deberia de tener el boton.
		 * @author clcarndeas@unah.hn
		 * @version 0.1.0
		 * @date 01/08/24
		 * */
		btnFormatNumber = new CounterButton(chckbxError, lblfnCounterError, lblfnCounterException, "java.lang.FormatNumberError", "java.lang.FormatNumberException","Producir Excepción FormatNumber", ssd);
		btnFormatNumber.setBounds(223, 45, 315, 25);
		exceptionPanel.add(btnFormatNumber);
		
		/**
		 * Se cambia de un JButton a la nueva clase que creamos "CounterButton" para tener todas las funciones que deberia de tener el boton.
		 * @author clcarndeas@unah.hn
		 * @version 0.1.0
		 * @date 01/08/24
		 * */
		btnCantFly = new CounterButton(chckbxError, lblcfCounterError, lblcfCounterException, "java.lang.CantFlyError", "java.lang.CantFlyException","Producir Excepción Can´tFly", ssd);
		btnCantFly.setBounds(223, 114, 315, 25);
		exceptionPanel.add(btnCantFly);
		
		/**
		 * Se cambia de un JButton a la nueva clase que creamos "CounterButton" para tener todas las funciones que deberia de tener el boton.
		 * @author clcarndeas@unah.hn
		 * @version 0.1.0
		 * @date 01/08/24
		 * */
		btnPlayerInWater = new CounterButton(chckbxError,lblpinCounterError, lblpinCounterException, "java.lang.PlayerInWaterError", "java.lang.PlayerInWaterException","Producir Excepción PlayerInWater", ssd);
		btnPlayerInWater.setBounds(223, 79, 315, 25);
		exceptionPanel.add(btnPlayerInWater);
		
		/**
		 * Se cambia de un JButton a la nueva clase que creamos "CounterButton" para tener todas las funciones que deberia de tener el boton.
		 * @author clcarndeas@unah.hn
		 * @version 0.1.0
		 * @date 01/08/24
		 * */
		btnNeedsAKeyToOpen = new CounterButton(chckbxError, lblnektoCounterError, lblnektoCounterException, "java.lang.NeedsAKeyToOpenError","java.lang.NeedsAKeyToOpenException" ,"Producir Excepción NeedsAKeyToOpen", ssd);
		btnNeedsAKeyToOpen.setBounds(223, 151, 315, 25);
		exceptionPanel.add(btnNeedsAKeyToOpen);
	}
	
	/**
	 * Lee el archivo que seleccionamos con el JFileChooser.
	 * @author clcarndeas@unah.hn
	 * @version 0.1.0
	 * @date 16/08/24
	 * 
	 * @param file lectura de archivo.
	 * */
	private void fileReader(File file) {
		try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            textArea.setText("");
            String line;
            while ((line = reader.readLine()) != null) {
                textArea.append(line + "\n");
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error al leer el archivo", "Error", JOptionPane.ERROR_MESSAGE);
        }
	}
}
