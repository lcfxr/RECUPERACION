package _ACT2_02;

public class Main {
	public static void main (String[]args) {
		Empleado emp1 = new Empleado("Laura", 1500, 35);
		Empleado emp2 = new Empleado ("Carlos", -800, 50);
		
		System.out.println("Empleado: " +emp1.getNombre()+ " |Salario: " +emp1.getSalario()+ " |Horas semanales: " +emp1.getHorasSemanales());
		System.out.println("Empleado: " +emp2.getNombre()+ " |Salario: " +emp2.getSalario()+ " |Horas semanales: " +emp2.getHorasSemanales());
	}

}
