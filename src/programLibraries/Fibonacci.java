package programLibraries;

import javax.swing.JTextArea;

/**
 * Objeto que permite calcular numero dado de fibonacci
 * @author clcarndeas@unah.hn
 * @version 0.1.0
 * @date 01/08/24
 * 
 * */
public class Fibonacci implements Runnable {

	private JTextArea txtFibonacci;
	
	public Fibonacci(JTextArea txtFibonacci) {
		this.txtFibonacci = txtFibonacci;
	}
	
	/**
	 * Metodo que hace el calculo de fibonacci con el numero implementado desde 1 hasta el numero implementado
	 * @author clcarndeas@unah.hn
	 * @version 0.1.0
	 * @date 01/08/24
	 * 
	 * @param fibonacci Parametro que nos permite hacer el calculo del fibonacci
	 * @return aux Devuelve los datos ya calculados
	 * */
	public static long fibonacci(int fibonacci) {
		long aux_1 = 0;
		long aux_2 = 1;
		
		for(int i = 1; i<= fibonacci; i++) {
			long sum = aux_1 + aux_2;
			aux_1 = aux_2;
			aux_2 = sum;
			
		}
		return aux_2;	
	}

	@Override
	/**
	 * Metodo sobrecargado del programa ejecutable, que permite calcular el fibonacci e imprimirlo en el area de texto designada
	 * @author clcarndeas@unah.hn
	 * @version 0.1.0
	 * @date 01/08/24
	 * 
	 * */
	public void run() {
		txtFibonacci.append(String.format("1"));
		for(int i = 1; i<=Configuration.MAX_FIBONACCI; i++) {
			txtFibonacci.append(String.format("%n%s", fibonacci(i)));
			try {
				Thread.sleep(300);
			}catch(InterruptedException e) {
				e.printStackTrace();
			}
		}
		
	}
	
}
