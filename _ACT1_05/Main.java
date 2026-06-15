package _ACT1_05;

public class Main {

	public static void main(String[] args) {
		TarjetaTransporte tt = new TarjetaTransporte();
		tt.setTitular("Marcos");
		tt.setSaldo(10);
		
		System.out.println("Saldo inicial: " +tt.getSaldo());
		tt.viajar(3);
		System.out.println("Saldo tras viajar 3€: " +tt.getSaldo());
		tt.viajar(15);
		System.out.println("Saldo tras viajar 15€: " +tt.getSaldo());
		tt.recargar(20);
		System.out.println("Saldo recargar: " +tt.getSaldo());
		tt.viajar(5);
		System.out.println("Saldo final: " +tt.getSaldo());

	}

}
