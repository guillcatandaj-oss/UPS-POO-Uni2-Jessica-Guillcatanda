package persistencia;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.FileReader;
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
	
	public void cargarDatos() {
		
		try {
			BufferedReader reader =
					new BufferedReader(
							new FileReader("contenidos.csv"));
					String linea;
			while ((linea = reader.readLine()) !=null) {
				System.out.println(linea);
			}
			
			reader.close();
			
		
		} catch (IOException e) {
			

		System.out.println("Error al cargar archivo");
		
		}
	}
}
	
	
	
