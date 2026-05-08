package programLibraries;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
/**
 * Objeto que permite contar las veces que se haya presionado los botones y acumulandolo en los labels.
 * @author clcarndeas@unah.hn
 * @version 0.1.0
 * @date 01/08/24
 * 
 * */
public class CounterButton extends JButton {

	private static final long serialVersionUID = 1L;
	@SuppressWarnings("unused")
	private JCheckBox chckboxError;
	@SuppressWarnings("unused")
	private JLabel lblCounterError;
	@SuppressWarnings("unused")
	private JLabel lblCounterExcept;
	@SuppressWarnings("unused")
	private String messageError;
	@SuppressWarnings("unused")
	private String messageExcept; 
	private int counterExcept = 0;
	private int counterError = 0;
	@SuppressWarnings("unused")
	private SaveStateData ssd;
	
	/**
	 * Cuenta las veces que se haya presionado el boton y lo va contando guardandolo en un label.
	 * @author clcarndeas@unah.hn
	 * @version 0.1.0
	 * @date 01/08/24
	 * 
	 *  @param chckboxError Para que reconozca que estamos utilizando un JCheckBox
	 *  @param lblCounterError Para que reconozca que estamos utilizando un JLabel para guardar las veces que se da click 
	 *  @param lblCounterExcept Para que reconozca que estamos utilizando un JLabel para guardar las veces que se da click
	 *  @param messageError Muestra el texto cuando se presiona el boton "Prodcur Error" 
	 *  @param messageExcept Muestra el texto cuando se presiona el boton "Prodcur Excepción" 
	 *  @param defaultText Muestra el texto que esta en los botones 
	 * */
	public CounterButton(JCheckBox chckboxError, JLabel lblCounterError, 
			JLabel lblCounterExcept, String messageError, String messageExcept, String defaultText, SaveStateData ssd) 
			{
		
		this.chckboxError = chckboxError;
		this.lblCounterError = lblCounterError;
		this.lblCounterExcept = lblCounterExcept;
		this.messageError = messageError;
		this.messageExcept = messageExcept;
		this.ssd = ssd;
		this.setText(defaultText);
		this.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(chckboxError.isSelected()) {
				JOptionPane.showMessageDialog(null, messageError, "Error", JOptionPane.ERROR_MESSAGE);
				counterError++;
				lblCounterError.setText(String.format("%s", counterError));
				}else {
					JOptionPane.showMessageDialog(null, messageExcept, "Exception", JOptionPane.WARNING_MESSAGE);
					counterExcept++;
					lblCounterExcept.setText(String.format("%s", counterExcept));
				}
				Serialization.Save(ssd);
			}
		});
	
	}
	
	

}
