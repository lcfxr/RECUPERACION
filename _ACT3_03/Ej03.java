package _ACT3_03;

public class Ej03 {
	String nombre;
	double salario;
	String departamento;
	/**
	 * 1-Este tiene que ser una instancia ya que va a ir variando
	 */
	public double aumentar(int porcentaje) {
		return salario=salario+((salario*porcentaje)/100);
	}
	/**
	 * 2-puede implementarse como método de instancia o como método static. 
	 * Como método de instancia, un empleado compara su salario con el de otro. 
	 * Como método static, la clase recibe dos empleados como parámetros y realiza la comparación
	 */
	public Empleado mayorSalario(Empleado otro) {
		   if (this.salario > otro.salario) {
		       return this;
		   } else {
		       return otro;
		   }
		}
	public static Empleado mayorSalario(Empleado e1, Empleado e2) {
		   if (e1.salario > e2.salario) {
		       return e1;
		   } else {
		       return e2;
		   }
		}
	
	/**
	 * 3-Se crearia una constante para definir el salario minimo
	*/
	private static final double SALARIO_MINIMO=1200.0;
	public static double getSalarioMinimo() {
		return SALARIO_MINIMO;
	}
}
	
