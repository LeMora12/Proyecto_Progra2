package programLibraries;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

/**
 * Objeto que permite abrir todos los programas requeridos: "MousePad", "Consola - Terminal", "HTOP" y "Ping".
 * @author jose.inestroza@unah.edu.hn
 * @version 0.1.0
 * @date 11/08/24
 * 
 * */
public class SubProcess {

	/**
	 * Metodo que ejecuta todo el proceso para abrir el programa deseado.
	 * @author jose.inestroza@unah.edu.hn
	 * @version 0.1.0
	 * @date 11/08/24
	 * 
	 * */
	public String openMousepad() {
		Runtime runtime = Runtime.getRuntime();
		
		try {
			Process p = runtime.exec(new String[] {"mousepad"});
			int status = p.waitFor();
			
			if(status == 0) {
				InputStream is = p.getInputStream();
				InputStreamReader isr= new InputStreamReader(is);
				BufferedReader br = new BufferedReader(isr);
				
				String line;
				
				line = br.readLine();
				while(line != null) {
					System.out.println(line);
					line = br.readLine();
				}
			}else {
				
			}
		}catch(IOException e) {
			
		} catch (InterruptedException e) {
		
		}
		return "";
	}
	
	/**
	 * Metodo que ejecuta todo el proceso para abrir la terminal.
	 * @author jose.inestroza@unah.edu.hn
	 * @version 0.1.0
	 * @date 11/08/24
	 * 
	 * */
	public String openConsole() {
		Runtime runtime = Runtime.getRuntime();
		
		try {
			Process p = runtime.exec(new String[] {"xfce4-terminal"});
			int status = p.waitFor();
			
			if(status == 0) {
				InputStream is = p.getInputStream();
				InputStreamReader isr= new InputStreamReader(is);
				BufferedReader br = new BufferedReader(isr);
				
				String line;
				
				line = br.readLine();
				while(line != null) {
					System.out.println(line);
					line = br.readLine();
				}
			}else {
				
			}
		}catch(IOException e) {
			
		} catch (InterruptedException e) {
		
		}
		return "";
	}
	
	/**
	 * Metodo que ejecuta todo el proceso para abrir la terminal ingresando htop.
	 * @author jose.inestroza@unah.edu.hn
	 * @version 0.1.0
	 * @date 11/08/24
	 * 
	 * */
	public String openHTOP() {
		Runtime runtime = Runtime.getRuntime();
		
		try {
			Process p = runtime.exec(new String[] {"xfce4-terminal", "-e", "htop"});
			int status = p.waitFor();
			
			if(status == 0) {
				InputStream is = p.getInputStream();
				InputStreamReader isr= new InputStreamReader(is);
				BufferedReader br = new BufferedReader(isr);
				
				String line;
				
				line = br.readLine();
				while(line != null) {
					System.out.println(line);
					line = br.readLine();
					
				}
			}else {
				
			}
		}catch(IOException e) {
			
		} catch (InterruptedException e) {
		
		}
		return "";
	}
	
	/**
	 * Metodo que ejecuta todo el proceso para abrir la terminal ingresando ping google.com.
	 * @author jose.inestroza@unah.edu.hn
	 * @version 0.1.0
	 * @date 11/08/24
	 * 
	 * */
	public String openPing() {
		Runtime runtime = Runtime.getRuntime();
		
		try {
			Process p = runtime.exec(new String[] {"xfce4-terminal", "-e", "ping -c 10 google.com"});
			int status = p.waitFor();
			
			if(status == 0) {
				InputStream is = p.getInputStream();
				InputStreamReader isr= new InputStreamReader(is);
				BufferedReader br = new BufferedReader(isr);
				
				String line;
				
				line = br.readLine();
				while(line != null) {
					System.out.println(line);
					line = br.readLine();
				}
			}else {
				
			}
		}catch(IOException e) {
			
		} catch (InterruptedException e) {
		
		}
		return "";
	}
}
