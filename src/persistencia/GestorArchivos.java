package persistencia;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class GestorArchivos {
	
	public void guardardatos() {
		
		try {
			
			BufferedWriter writer =
					new BufferedWriter(
							new FileWriter("contenidos.csv"));
	writer.write("Titulo,Tipo");
	writer.newLine();
			
	writer.write("Avatar,Pelicula");
	writer.newLine();
	
	writer.write("Game of Thrones,Serie");
	writer.newLine();
	
	writer.close();
									
		
		System.out.println("Datos guardados correctamente");
	
		} catch (IOException e) {
		
		System.out.println("Error al guardar archivo");
		
		}
	}
}
	
	
