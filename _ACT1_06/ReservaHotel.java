package _ACT1_06;

public class ReservaHotel {
	private String nombreCliente;
	private int numeroNoches;
	private double precioPorNoche;
	public String getNombreCliente() {
		return nombreCliente;
	}
	public void setNombreCliente(String nombreCliente) {
		this.nombreCliente = nombreCliente;
	}
	public int getNumeroNoches() {
		return numeroNoches;
	}
	public void setNumeroNoches(int numeroNoches) {
		if(numeroNoches>0) {
			this.numeroNoches = numeroNoches;
		}
	}
	public double getPrecioPorNoche() {
		return precioPorNoche;
	}
	public void setPrecioPorNoche(double precioPorNoche) {
		if(precioPorNoche>0) {
			this.precioPorNoche = precioPorNoche;
		}
	}
	public double calcularTotal() {
		return numeroNoches*precioPorNoche;
	}
	
	

}
