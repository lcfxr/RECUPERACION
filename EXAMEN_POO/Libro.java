package EXAMEN_POO;

public class Libro {
	private String titulo;
	private String autor;
	private int numPag;
	
	public Libro(String titulo, String autor, int numPag) {
		this.titulo=titulo;
		this.autor=autor;
		this.numPag=numPag;
	}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public String getAutor() {
		return autor;
	}

	public void setAutor(String autor) {
		this.autor = autor;
	}

	public int getNumPag() {
		return numPag;
	}

	public void setNumPag(int numPag) {
		this.numPag = numPag;
	}
	public String obtenerLibro() {
		return "Titulo: " +titulo+" | Autor: " +autor+ " | Numero de paginas: " +numPag;
	}

}
