package _ACT1_07;

public class SuscripcionDigital {
	private String usuario;
	private String tipoPlan;
	private boolean activa;
	public String getUsuario() {
		return usuario;
	}
	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}
	public String getTipoPlan() {
		return tipoPlan;
	}
	public void setTipoPlan(String tipoPlan) {
		if(tipoPlan.equals("Premium")||tipoPlan.equals("Free")) {
			this.tipoPlan = tipoPlan;
		}
	}
	public boolean getActiva() {
		return activa;
	}
	public void setActiva(boolean activa) {
		this.activa = activa;
	}
	public boolean activar() {
		return activa=true;
	}
	public boolean cancelar() {
		return activa=false;
	}
	
	

}
