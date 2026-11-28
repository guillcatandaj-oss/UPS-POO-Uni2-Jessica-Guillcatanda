package controlador;

import modelo.Actor;
import modelo.CatalogoAudiovisual;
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
		 
		 vista.mostrarMenu();
		 
		 Actor actor1= new Actor("Johnny Deep");
	     Investigador investigador1= new Investigador ("Alex Gibney");
	     Temporada temporada1= new Temporada (8);
	     CatalogoAudiovisual catalogo = new CatalogoAudiovisual();
	     
	     catalogo.agregarContenido(0,new Pelicula("Avatar", 125, "Accion", "20th Century Studios",actor1));
	      
	     catalogo.agregarContenido(1,new SerieDeTV("Game of Thrones", 60, "Fantasy", temporada1));
	       
	     catalogo.agregarContenido(2,new Documental("Cosmos", 45, "Science", "Astronomy",investigador1));
	     
	     catalogo.agregarContenido(3,new TikTokVideo("Novatos en Java",30,"Comedia","UPS ConectadosYT"));
	     
	     catalogo.agregarContenido(4,new Podcast("Tecnologia al dia",45,"Comunicacion","Google Podcast"));
	       
	        
	        for (ContenidoAudiovisual contenido : catalogo.getContenidos()) {
	        	
	        	if (contenido != null) {
	        		contenido.mostrarDetalles();
	        	}
	        }
	      
		 gestorArchivos.guardardatos();
		 gestorArchivos.cargarDatos();
		 
		 vista.mostrarMensaje("Sistema iniciado existosamente");
		 
	 }

}
