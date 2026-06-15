package _ACT1_04;

public class Main {

	public static void main(String[] args) {
		CuentaJuego cj = new CuentaJuego();
		
		cj.setUsuario("ShadowX");
		cj.setNivel(5);
		cj.setMonedas(200);
		
		System.out.println("Estado inicial:");
		System.out.println("Usuario: " +cj.getUsuario());
		System.out.println("Nivel: " +cj.getNivel());
		System.out.println("Monedas:" +cj.getMonedas());
		
		cj.ganarMonedas(50);
		cj.subirNivel();
		
		System.out.println("Estado tras actualizar:");
		System.out.println("Usuario: " +cj.getUsuario());
		System.out.println("Nivel: " +cj.getNivel());
		System.out.println("Monedas:" +cj.getMonedas());

	}

}
