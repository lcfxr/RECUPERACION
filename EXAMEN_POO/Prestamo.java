package EXAMEN_POO;

public class Prestamo {
	private int diasPrestamo;
	private int diasRetraso;
	private Libro libro;
	private Usuario usuario;
	
	public Prestamo (int diasPrestamo, Libro libro, Usuario usuario) {
		if(diasPrestamo>0) {
			this.diasPrestamo=diasPrestamo;
		}else {
			this.diasPrestamo=0;
		}
		this.diasRetraso=0;
		this.libro=libro;
		this.usuario=usuario;
	}

	public int getDiasPrestamo() {
		return diasPrestamo;
	}

	public void setDiasPrestamo(int diasPrestamo) {
		this.diasPrestamo = diasPrestamo;
	}

	public int getDiasRetraso() {
		return diasRetraso;
	}

	public void setDiasRetraso(int diasRetraso) {
		this.diasRetraso = diasRetraso;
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
	
	public int registrarRetraso(int dias) {
	    if (dias > 0) {
	        this.diasRetraso = this.diasRetraso + dias; 
	    }
	    return this.diasRetraso;
	}
	public double obtenerImporteSancion() {
		return Sancion.calcularImporte(diasRetraso);
	}
	public boolean esRetrasoGrave() {
		if (diasRetraso>5) {
			return true;
		}
		return true;
	}
	public String obtenerResumen() {
		return "PRESTAMO: | Usuario: "+ usuario.getNombre()+ " | Libro: " +libro.getTitulo()+ " | Dias prestamo: " +diasPrestamo+ " |Retraso: " +diasRetraso;
	}

}
