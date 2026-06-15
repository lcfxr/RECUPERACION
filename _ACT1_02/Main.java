package _ACT1_02;

public class Main {
	public static void main (String[]args) {
		DispositivoElectronico de = new DispositivoElectronico("Sony", "WH-1000XM5", 379.99);
		
		System.out.println("Precio original del dispositivo: " +de.precio);
		
		double descuentoaplicado=de.aplicarDescuento(10);
		System.out.println("Precio tras aplicar 10% de descuento: " +descuentoaplicado);
	}

}
