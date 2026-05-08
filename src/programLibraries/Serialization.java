package programLibraries;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
/**
 * Corresponde con el mecanismo para serializar y deserializar a un objeto tipo SaveStateData
 * @author clcarndeas@unah.hn
 * @version 0.1.0
 * @date 12/08/24
 * */
public class Serialization implements Serializable {

	private static final long serialVersionUID = 1L;
	
	/**
	 * Guarda el contenido de todo los Label y areas de texto del programa.
	 * @author clcarndeas@unah.hn
	 * @version 0.1.0
	 * @date 12/08/24
	 * 
	 * @param ssd Una instancia de SaveStateData.
	 * */
	public static void Save(SaveStateData ssd) {
		try {
			FileOutputStream fos = new FileOutputStream(Configuration.FILE_NAME);
			ObjectOutputStream oos = new ObjectOutputStream(fos);
			
			oos.writeObject(ssd);
			oos.close();
			fos.close();
		} catch (IOException e) {
					e.printStackTrace();
		}
		
	}

	/**
	 * Carga el contenido de todo los Label y areas de texto del programa.
	 * @author clcarndeas@unah.hn
	 * @version 0.1.0
	 * @date 12/08/24
	 * */
	public static SaveStateData read() {
		SaveStateData ssd = new SaveStateData();
		try {
			FileInputStream fis = new FileInputStream(Configuration.FILE_NAME);
			ObjectInputStream ois = new ObjectInputStream(fis);
			
			ssd = (SaveStateData)ois.readObject();
			ois.close();
			fis.close();
			
		} catch (IOException | ClassNotFoundException e) {
					e.printStackTrace();
		}
		return ssd;
	}
	/**
	 * Elimina el contenido de todo los Label y areas de texto del programa.
	 * @author clcarndeas@unah.hn
	 * @version 0.1.0
	 * @date 12/08/24
	 * */
	public static void delete() {
		File file = new File(Configuration.FILE_NAME);
		file.delete();
	}

}
