package _ACT1_03;

public class Main {

	public static void main(String[] args) {
		BilleteraDigital bd = new BilleteraDigital("Laura", 100.00);
		
		bd.ingresar(50);
		bd.pagar(30);
		
		System.out.println("Saldo final de Laura: " +bd.saldo);

	}

}
