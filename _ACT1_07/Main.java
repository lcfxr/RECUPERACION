package _ACT1_07;

public class Main {

	public static void main(String[] args) {
		SuscripcionDigital sd = new SuscripcionDigital();
		
		sd.setUsuario("Luica89");
		sd.setTipoPlan("Premium");
		sd.activar();
		
		System.out.println("Usuario: " +sd.getUsuario());
		System.out.println("Estado actual de la suscripcion: " +sd.getActiva());
		
		sd.cancelar();
		System.out.println("Estado tras cancelar la suscripcion: " +sd.getActiva());
		
		

	}

}
