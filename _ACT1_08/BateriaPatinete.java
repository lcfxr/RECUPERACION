package _ACT1_08;

public class BateriaPatinete {
	private int porcentajeCarga;

	public int getPorcentajeCarga() {
		return porcentajeCarga;
	}

	public void setPorcentajeCarga(int porcentajeCarga) {
		if(porcentajeCarga>0&&porcentajeCarga<100) {
			this.porcentajeCarga = porcentajeCarga;
		}
	}
	
	public int cargar(int cantidad) {
		if(porcentajeCarga<=100) {
			return porcentajeCarga=porcentajeCarga+cantidad;
		}
		if(porcentajeCarga>100) {
			porcentajeCarga=100;
		}
		return porcentajeCarga;
	}
	public int usar(int cantidad) {
		if(porcentajeCarga>0) {
			return porcentajeCarga=porcentajeCarga-cantidad;
		}
		if(porcentajeCarga<0) {
			porcentajeCarga=0;
		}
		return porcentajeCarga;
	}
	
	

}
