package _ACT2_01;

public class Main {

	public static void main(String[] args) {
		Producto pd1 = new Producto("Teclado", -50);
		Producto pd2 = new Producto("Raton", 25);
		
		System.out.println(pd1.getNombre()+" : " +pd1.getPrecio());
		System.out.println(pd2.getNombre()+" : " +pd2.getPrecio());
		

	}

}
