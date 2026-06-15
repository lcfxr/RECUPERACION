package _ACT2_04;

public class Main {

	public static void main(String[] args) {
		ReservaCine rs1 = new ReservaCine("Ana", "Interestelar", "Viernes", 20, 3);
		ReservaCine rs2 = new ReservaCine("Luis", "Avatar", "Sábado", 25, -2);
		ReservaCine rs3 = new ReservaCine("Marta", "Dune", "Domingo", 18);
		
		System.out.println("Reserva - Cliente: " +rs1.getCliente()+ " |Pelicula: " +rs1.getPelicula()+ " | Dia: " +rs1.getDia()+ " | Hora: " +rs1.getHora()+ " | Entradas: " +rs1.getEntradas());
		System.out.println("Reserva - Cliente: " +rs1.getCliente()+ " |Pelicula: " +rs2.getPelicula()+ " | Dia: " +rs2.getDia()+ " | Hora: " +rs2.getHora()+ " | Entradas: " +rs2.getEntradas());
		System.out.println("Reserva - Cliente: " +rs1.getCliente()+ " |Pelicula: " +rs3.getPelicula()+ " | Dia: " +rs3.getDia()+ " | Hora: " +rs3.getHora()+ " | Entradas: " +rs3.getEntradas());

	}

}
