package EXAMEN_POO;

public class Principal {

	public static void main(String[] args) {
		Libro libro = new Libro ("Fundamentos de Java", "Equipo Docente", 320);
		Usuario u1 = new Usuario("Maury",10, "maurygmail.com");
		Usuario u2 = new Usuario("Nerea",19, "nerea@gamil.com");
		Usuario u3 = new Usuario("Manuel", "manuel@gmail.com");
		
		Prestamo prestamo = new Prestamo(14, libro, u2);
		
		prestamo.registrarRetraso(6);
		String resumen=prestamo.obtenerResumen();
		System.out.println(resumen);
		double sancion=prestamo.obtenerImporteSancion();
		System.out.println("Importe de la sancion: " +sancion+ " €");
		boolean retraso=prestamo.esRetrasoGrave();
		System.out.println("Retraso grave: " +retraso);

	}

}
