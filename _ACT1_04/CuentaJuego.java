package _ACT1_04;

public class CuentaJuego {
	private String usuario;
	private int nivel;
	private int monedas;
	
	

	public String getUsuario() {
		return usuario;
	}

	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}

	public int getNivel() {
		return nivel;
	}

	public void setNivel(int nivel) {
		this.nivel = nivel;
	}

	public int getMonedas() {
		return monedas;
	}

	public void setMonedas(int monedas) {
		this.monedas = monedas;
	}
	public int ganarMonedas(int cantidad) {
		return monedas=monedas+cantidad;
	}
	public int subirNivel() {
		return nivel=nivel+1;
	}
}
