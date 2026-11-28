package modelo;

public class CatalogoAudiovisual {
	
	private ContenidoAudiovisual[] contenidos;
	public CatalogoAudiovisual() {
		
		contenidos = new ContenidoAudiovisual[5];
		
	}
	
	public void agregarContenido(int posicion, ContenidoAudiovisual contenido) {
	
		contenidos[posicion] = contenido;
	}
	
	public ContenidoAudiovisual[] getContenidos() {
		return contenidos;
	}

}
