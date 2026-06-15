package _ACT2_02;

public class Empleado {
	private String nombre;
	private double salario;
	private int horasSemanales;
	
	public Empleado(String nombre, double salario, int horasSemanales) {
		this.nombre=nombre;
		if(salario>=0) {
			this.salario=salario;
		}else {
			this.salario=0;
		}
		if(horasSemanales>=1&&horasSemanales<=40) {
			this.horasSemanales=horasSemanales;
		}else {
			this.horasSemanales=0;
		}
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public double getSalario() {
		return salario;
	}

	public void setSalario(double salario) {
		this.salario = salario;
	}

	public int getHorasSemanales() {
		return horasSemanales;
	}

	public void setHorasSemanales(int horasSemanales) {
		this.horasSemanales = horasSemanales;
	}
	
	

}
