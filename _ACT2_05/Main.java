package _ACT2_05;

public class Main {

	public static void main(String[] args) {
		CuentaUsuario cu1=new CuentaUsuario("ana23", "ana@email.com", 25, true);
		CuentaUsuario cu2=new CuentaUsuario("carlos", "carlosmail.com", 16, true);
		CuentaUsuario cu3=new CuentaUsuario("marta", "marta@email.com");
		
		
		cu1.obtenerResumen();
		if(cu1.getActiva()==false) {
			System.out.println("No puede darse de alta en la plataforma por ser menor de edad.");
		}
		cu2.obtenerResumen();
		if(cu2.getActiva()==false) {
			System.out.println("No puede darse de alta en la plataforma por ser menor de edad.");
		}
		cu3.obtenerResumen();
		if(cu3.getActiva()==false) {
			System.out.println("No puede darse de alta en la plataforma por ser menor de edad.");
		}
		

	}

}
