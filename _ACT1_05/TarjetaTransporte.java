package _ACT1_05;

public class TarjetaTransporte {
	private String titular;
	private double saldo;
	public String getTitular() {
		return titular;
	}
	public void setTitular(String titular) {
		this.titular = titular;
	}
	public double getSaldo() {
		return saldo;
	}
	public void setSaldo(double saldo) {
		this.saldo = saldo;
	}
	
	public double recargar(double cantidad) {
		if (cantidad>0){
			return saldo=saldo+cantidad;
		}
		return saldo;
	}
	public double viajar(double coste) {
		if(coste>0&&saldo>coste) {
			return saldo=saldo-coste;
		}
		return saldo;
	}
}
