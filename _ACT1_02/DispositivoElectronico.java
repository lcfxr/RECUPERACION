package _ACT1_02;

public class DispositivoElectronico {
	public String marca;
	public String modelo;
	public double precio;
	
	public DispositivoElectronico(String marca, String modelo, double precio) {
		this.marca=marca;
		this.modelo=modelo;
		this.precio=precio;
	}

	public String getMarca() {
		return marca;
	}

	public void setMarca(String marca) {
		this.marca = marca;
	}

	public String getModelo() {
		return modelo;
	}

	public void setModelo(String modelo) {
		this.modelo = modelo;
	}

	public double getPrecio() {
		return precio;
	}

	public void setPrecio(double precio) {
		this.precio = precio;
	}
	
	public double aplicarDescuento(double porcentaje) {
		return precio=precio-((precio*porcentaje)/100);
	}

}
