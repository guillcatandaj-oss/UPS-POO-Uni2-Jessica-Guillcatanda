package controlador;

import modelo.Actor;
import modelo.ContenidoAudiovisual;
import modelo.Documental;
import modelo.Investigador;
import modelo.Pelicula;
import modelo.Podcast;
import modelo.SerieDeTV;
import modelo.Temporada;
import modelo.TikTokVideo;
import vista.ConsolaVista; 
import persistencia.GestorArchivos; 

public class ContenidoController {
	 private ConsolaVista vista;
	 private GestorArchivos gestorArchivos;
	 
	 public ContenidoController() {
		 vista = new ConsolaVista();
		 gestorArchivos = new GestorArchivos();
	 }
	 
	 public void iniciarSistema() {
		 
		 Actor actor1= new Actor("Johnny Deep");
	     Investigador investigador1= new Investigador ("Alex Gibney");
	     Temporada temporada1= new Temporada (8);

	        // Crear instancias de las subclases
	        ContenidoAudiovisual[] contenidos = new ContenidoAudiovisual[5];
	        contenidos[0] = new Pelicula("Avatar", 125, "Accion", "20th Century Studios",actor1);
	        contenidos[1] = new SerieDeTV("Game of Thrones", 60, "Fantasy", temporada1);
	        contenidos[2] = new Documental("Cosmos", 45, "Science", "Astronomy",investigador1);
	        contenidos[3] = new TikTokVideo("Novatos en Java",30,"Comedia","UPS ConectadosYT");
	        contenidos[4] = new Podcast("Tecnologia al dia",45,"Comunicacion","Google Podcast");
	        
	        // Mostrar los detalles de cada contenido audiovisual
	        for (ContenidoAudiovisual contenido : contenidos) 
	            contenido.mostrarDetalles(); {
	            	
	            }
		 vista.mostrarMensaje("Sistema iniciado exitosamente!");
		 gestorArchivos.guardardatos();
		 gestorArchivos.cargarDatos();
		 
	 }

}
