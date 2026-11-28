package controlador;

import vista.ConsolaVista; 

public class ContenidoController {
	 private ConsolaVista vista;
	 public ContenidoController() {
		 vista = new ConsolaVista();
	 }
	 
	 public void iniciarSistema() {
		 
		 vista.mostrarMenu();
		 vista.mostrarMensaje("Sistema iniciado exitosamente!");
	 }

}
