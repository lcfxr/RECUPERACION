package _ACT2_03;

public class Main {
	public static void main (String[]args) {
		Empleado emp1 = new Empleado("Ana", 1800, 38);
		Empleado emp2 = new Empleado ("Luis", 1200);
		Empleado emp3 = new Empleado ("Marta");
		
		System.out.println("Empleado: " +emp1.getNombre()+ " |Salario: " +emp1.getSalario()+ " |Horas semanales: " +emp1.getHorasSemanales());
		System.out.println("Empleado: " +emp2.getNombre()+ " |Salario: " +emp2.getSalario()+ " |Horas semanales: " +emp2.getHorasSemanales());
		System.out.println("Empleado: " +emp3.getNombre()+ " |Salario: " +emp3.getSalario()+ " |Horas semanales: " +emp3.getHorasSemanales());
	}

}
