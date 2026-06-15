package _ACT1_03;

public class BilleteraDigital {
	String propietario;
	double saldo;
	
	public BilleteraDigital(String propietario, double saldo) {
		this.propietario=propietario;
		this.saldo=saldo;
	}

	public String getPropietario() {
		return propietario;
	}

	public void setPropietario(String propietario) {
		this.propietario = propietario;
	}

	public double getSaldo() {
		return saldo;
	}

	public void setSaldo(double saldo) {
		this.saldo = saldo;
	}
	public double ingresar(double cantidad) {
		return saldo=saldo+cantidad;
	}
	public double pagar(double cantidad) {
		return saldo=saldo-cantidad;
	}
}
