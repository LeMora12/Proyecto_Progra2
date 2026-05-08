package programLibraries;

import javax.swing.JTextArea;

/**
 * Objeto que permite calcular numero dado de numeros impares
 * @author clcarndeas@unah.hn
 * @version 0.1.0
 * @date 01/08/24
 * 
 * */
public class Odd implements Runnable {

private JTextArea txtOdd;
	
	public Odd(JTextArea txtOdd) {
		this.txtOdd = txtOdd;
	}
	
	@Override
	/**
	 * Metodo sobrecargado del programa ejecutable, que permite calcular los numeros impares e imprimirlo en el area de texto designada
	 * @author clcarndeas@unah.hn
	 * @version 0.1.0
	 * @date 01/08/24
	 * 
	 * */
	public void run() {
		txtOdd.append(String.format("1"));
		for(int i = 3; i<=Configuration.MAX_ODD; i+=2) {
			txtOdd.append(String.format("%n%s", i));
			try {
				Thread.sleep(300);
			}catch(InterruptedException e) {
				e.printStackTrace();
			}
		}
		
	}

}
