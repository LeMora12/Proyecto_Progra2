package programLibraries;

import java.awt.Color;
import java.awt.Font;
import java.io.Serializable;

import javax.swing.JLabel;
import javax.swing.JTextArea;

/**
 * Corresponse con un objeto registro para ser serializado y guardarlo en un "data.clca"
 * @author clcarndeas@unah.hn
 * @version 0.1.1
 * @date 16/08/24
 * @since 12/08/24
 * */
public class SaveStateData implements Serializable {

	private static final long serialVersionUID = 1L;
	private JLabel lblfnCounterError;
	private JLabel lblfnCounterException;
	private JLabel lblcfCounterError;
	private JLabel lblcfCounterException;
	private JLabel lblpinCounterError;
	private JLabel lblpinCounterException;
	private JLabel lblnektoCounterError;
	private JLabel lblnektoCounterException;
	private JTextArea txtAreaFactorial;
	private JTextArea txtAreaFibonacci;
	private JTextArea txtOdd;
	private JTextArea textArea;
	private JLabel lblOpen;
	
	public SaveStateData(JLabel lblfnCounterError, JLabel lblfnCounterException, JLabel lblcfCounterError,
			JLabel lblcfCounterException, JLabel lblpinCounterError, JLabel lblpinCounterException,
			JLabel lblnektoCounterError, JLabel lblnektoCounterException, JTextArea txtAreaFactorial,
			JTextArea txtAreaFibonacci, JTextArea txtOdd, JTextArea textArea, JLabel lblOpen) {
		this.lblfnCounterError = lblfnCounterError;
		this.lblfnCounterException = lblfnCounterException;
		this.lblcfCounterError = lblcfCounterError;
		this.lblcfCounterException = lblcfCounterException;
		this.lblpinCounterError = lblpinCounterError;
		this.lblpinCounterException = lblpinCounterException;
		this.lblnektoCounterError = lblnektoCounterError;
		this.lblnektoCounterException = lblnektoCounterException;
		this.txtAreaFactorial = txtAreaFactorial;
		this.txtAreaFibonacci = txtAreaFibonacci;
		this.txtOdd = txtOdd;
		this.textArea = textArea;
		this.lblOpen = lblOpen;
	}
	/**
	 * Constructor por defecto
	 * @author clcarndeas@unah.hn
	 * @version 0.1.1
	 * @date 16/08/24
	 * @since 12/08/24
	 * */
	public SaveStateData() {
		this.lblfnCounterError = new JLabel("0");
		lblfnCounterError.setFont(new Font("Dialog", Font.PLAIN, 20));
		lblfnCounterError.setBounds(76, 270, 25, 25);
		
		this.lblfnCounterException = new JLabel("0");
		lblfnCounterException.setFont(new Font("Dialog", Font.PLAIN, 20));
		lblfnCounterException.setBounds(76, 325, 25, 25);
		
		this.lblcfCounterError = new JLabel("0");
		lblcfCounterError.setFont(new Font("Dialog", Font.PLAIN, 20));
		lblcfCounterError.setBounds(457, 270, 25, 25);
		
		this.lblcfCounterException = new JLabel("0");
		lblcfCounterException.setFont(new Font("Dialog", Font.PLAIN, 20));
		lblcfCounterException.setBounds(457, 325, 25, 25);
		
		this.lblpinCounterError = new JLabel("0");
		lblpinCounterError.setFont(new Font("Dialog", Font.PLAIN, 20));
		lblpinCounterError.setBounds(277, 270, 25, 25);
		
		this.lblpinCounterException = new JLabel("0");
		lblpinCounterException.setFont(new Font("Dialog", Font.PLAIN, 20));
		lblpinCounterException.setBounds(277, 325, 25, 25);
		
		this.lblnektoCounterError = new JLabel("0");
		lblnektoCounterError.setFont(new Font("Dialog", Font.PLAIN, 20));
		lblnektoCounterError.setBounds(665, 270, 25, 25);
		
		this.lblnektoCounterException = new JLabel("0");
		lblnektoCounterException.setFont(new Font("Dialog", Font.PLAIN, 20));
		lblnektoCounterException.setBounds(665, 325, 25, 25);
		
		this.txtAreaFactorial = new JTextArea();
		txtAreaFactorial.setBackground(new Color(215, 230, 245));
		txtAreaFactorial.setEditable(false);
		
		this.txtAreaFibonacci = new JTextArea();
		txtAreaFibonacci.setBackground(new Color(215, 230, 245));
		txtAreaFibonacci.setEditable(false);
		
		this.txtOdd = new JTextArea();
		txtOdd.setBackground(new Color(215, 230, 245));
		txtOdd.setEditable(false);
		
		this.textArea = new JTextArea();
		textArea.setFont(new Font("Dialog", Font.BOLD, 14));
		textArea.setBackground(new Color(215, 230, 245));
		textArea.setEditable(false);
		textArea.setBounds(12, 61, 738, 303);
		
		this.lblOpen = new JLabel("Use el boton \"Abrir\" para buscar en el disco duro");
		lblOpen.setBounds(12, 29, 418, 15);
	}

	public JLabel getLblfnCounterError() {
		return lblfnCounterError;
	}

	public void setLblfnCounterError(JLabel lblfnCounterError) {
		this.lblfnCounterError = lblfnCounterError;
	}

	public JLabel getLblfnCounterException() {
		return lblfnCounterException;
	}

	public void setLblfnCounterException(JLabel lblfnCounterException) {
		this.lblfnCounterException = lblfnCounterException;
	}

	public JLabel getLblcfCounterError() {
		return lblcfCounterError;
	}

	public JLabel getLblcfCounterException() {
		return lblcfCounterException;
	}

	public void setLblcfCounterError(JLabel lblcfCounterError) {
		this.lblcfCounterError = lblcfCounterError;
	}

	public void setLblcfCounterException(JLabel lblcfCounterException) {
		this.lblcfCounterException = lblcfCounterException;
	}

	public JLabel getLblpinCounterError() {
		return lblpinCounterError;
	}

	public void setLblpinCounterError(JLabel lblpinCounterError) {
		this.lblpinCounterError = lblpinCounterError;
	}

	public JLabel getLblpinCounterException() {
		return lblpinCounterException;
	}

	public void setLblpinCounterException(JLabel lblpinCounterException) {
		this.lblpinCounterException = lblpinCounterException;
	}

	public JLabel getLblnektoCounterError() {
		return lblnektoCounterError;
	}

	public void setLblnektoCounterError(JLabel lblnektoCounterError) {
		this.lblnektoCounterError = lblnektoCounterError;
	}

	public JLabel getLblnektoCounterException() {
		return lblnektoCounterException;
	}

	public void setLblnektoCounterException(JLabel lblnektoCounterException) {
		this.lblnektoCounterException = lblnektoCounterException;
	}

	public JTextArea getTxtAreaFactorial() {
		return txtAreaFactorial;
	}

	public void setTxtAreaFactorial(JTextArea txtAreaFactorial) {
		this.txtAreaFactorial = txtAreaFactorial;
	}

	public JTextArea getTxtAreaFibonacci() {
		return txtAreaFibonacci;
	}

	public void setTxtAreaFibonacci(JTextArea txtAreaFibonacci) {
		this.txtAreaFibonacci = txtAreaFibonacci;
	}

	public JTextArea getTxtOdd() {
		return txtOdd;
	}

	public void setTxtOdd(JTextArea txtOdd) {
		this.txtOdd = txtOdd;
	}
	public JTextArea getTextArea() {
		return textArea;
	}
	public void setTextArea(JTextArea textArea) {
		this.textArea = textArea;
	}
	public JLabel getLblOpen() {
		return lblOpen;
	}
	public void setLblOpen(JLabel lblOpen) {
		this.lblOpen = lblOpen;
	}

}
