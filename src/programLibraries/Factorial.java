package programLibraries;

import javax.swing.JTextArea;

/**
 * Objeto que permite calcular numero dado de factoriales
 * @author clcarndeas@unah.hn
 * @version 0.1.0
 * @date 01/08/24
 * 
 * */

public class Factorial implements Runnable {
	
	private JTextArea txtFactorial;

	public Factorial(JTextArea txtFactorial) {
		this.txtFactorial = txtFactorial;
	}
	
	
	/**
	 * Metodo que hace el calculo del factorial con el numero implementado desde 1 hasta el numero implementado
	 * @author clcarndeas@unah.hn
	 * @version 0.1.0
	 * @date 01/08/24
	 * 
	 * @param factorial Parametro que nos permite hacer el calculo del factorial
	 * @return aux Devuelve los datos ya calculados
	 * */
	public static double fact(int factorial) {
		double aux = 1;
		for(int i = 1; i <= factorial; i++) {
			aux *= i;
		}
		return aux;
	}


	@Override
	/**
	 * Metodo sobrecargado del programa ejecutable, que permite calcular el factorial e imprimirlo en el area de texto designada
	 * @author clcarndeas@unah.hn
	 * @version 0.1.0
	 * @date 01/08/24
	 * 
	 * */
	public void run() {
		txtFactorial.append(String.format("1.0"));
		for(int i = 1; i <= Configuration.MAX_FACTORIAL; i++) {
			txtFactorial.append(String.format("%n%s", fact(i)));
			try {
				Thread.sleep(300);
			}catch(InterruptedException e) {
				e.printStackTrace();
			}
		}
	}
}
