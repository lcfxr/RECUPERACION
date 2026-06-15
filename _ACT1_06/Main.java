package _ACT1_06;

public class Main {

	public static void main(String[] args) {
		ReservaHotel rh = new ReservaHotel();
		
		rh.setNombreCliente("Elena Ruiz");
		rh.setNumeroNoches(3);
		rh.setPrecioPorNoche(75);
		
		System.out.println("Numero de noches inicial: " +rh.getNumeroNoches());
		System.out.println("Precio por noche: " +rh.getPrecioPorNoche());
		
		double precioTotal=rh.calcularTotal();
		
		System.out.println("Total de la reserva: " +precioTotal);
		
		rh.setNumeroNoches(-2);
		
		System.out.println("Numero de noches tras intento invalido: " +rh.getNumeroNoches());
		
		
		
		

	}

}
