package _ACT4_05;

public class ProgramaPrincipal {

	public static void main(String[] args) {
		Libro libro = new Libro("Memorias de Idhun", "Laura Gallego", "ASB78598");
		Usuario usuario = new Usuario ("Nerea", "NereGV98");
		Prestamo prestamo = new Prestamo (libro, usuario, "2026/06/15");
		
		String resumen=prestamo.obtenerResumen();
		System.out.println(resumen);

	}

}
