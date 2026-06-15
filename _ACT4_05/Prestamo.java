package _ACT4_05;

public class Prestamo {
	private Libro libro;
	private Usuario usuario;
	private String fecha;
	
	public Prestamo (Libro libro, Usuario usuario, String fecha) {
		this.libro=libro;
		this.usuario=usuario;
		this.fecha=fecha;
	}

	public Libro getLibro() {
		return libro;
	}

	public void setLibro(Libro libro) {
		this.libro = libro;
	}

	public Usuario getUsuario() {
		return usuario;
	}

	public void setUsuario(Usuario usuario) {
		this.usuario = usuario;
	}

	public String getFecha() {
		return fecha;
	}

	public void setFecha(String fecha) {
		this.fecha = fecha;
	}
	public String obtenerResumen() {
		return "Prestamo - Fecha: " +fecha+ " - " +libro.obtenerDescripcion()+ " - " +usuario.obtenerIdentificacion();
	}

}
