package _ACT2_04;

public class ReservaCine {
	private String cliente;
	private String pelicula;
	private String dia;
	private int hora;
	private int entradas;
	
	public ReservaCine(String cliente, String pelicula, String dia, int hora, int entradas) {
		this.cliente=cliente;
		this.pelicula=pelicula;
		this.dia=dia;
		if(hora>=10&&hora<=23) {
			this.hora=hora;
		}else {
			this.hora=0;
		}
		if(entradas>0) {
			this.entradas=entradas;
		}
		else {
			this.entradas=0;
		}
	}
	public ReservaCine(String cliente, String pelicula, String dia, int hora) {
		this.cliente=cliente;
		this.pelicula=pelicula;
		this.dia=dia;
		if(hora>=10&&hora<=23) {
			this.hora=hora;
		}else {
			this.hora=0;
		}
		this.entradas=1;
	}
	public String getCliente() {
		return cliente;
	}
	public void setCliente(String cliente) {
		this.cliente = cliente;
	}
	public String getPelicula() {
		return pelicula;
	}
	public void setPelicula(String pelicula) {
		this.pelicula = pelicula;
	}
	public String getDia() {
		return dia;
	}
	public void setDia(String dia) {
		this.dia = dia;
	}
	public int getHora() {
		return hora;
	}
	public void setHora(int hora) {
		this.hora = hora;
	}
	public int getEntradas() {
		return entradas;
	}
	public void setEntradas(int entradas) {
		this.entradas = entradas;
	}
	

}
