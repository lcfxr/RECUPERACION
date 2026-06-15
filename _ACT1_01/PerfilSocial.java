package _ACT1_01;

public class PerfilSocial {
	public String nombreUsuario;
	public int seguidores;
	public int publicaciones;
	
	public PerfilSocial(String nombreUsuario, int seguidores, int publicaciones) {
		this.nombreUsuario=nombreUsuario;
		this.seguidores=seguidores;
		this.publicaciones=publicaciones;
	}
	
	public String getNombreUsuario() {
		return nombreUsuario;
	}
	public void setNombreUsuario(String nombreUsuario) {
		this.nombreUsuario=nombreUsuario;
	}
	public int getSeguidores() {
		return seguidores;
	}
	public void setSeguidores(int seguidores) {
		this.seguidores=seguidores;
	}
	public int getPublicaciones() {
		return publicaciones;
	}
	public void setPublicaciones(int publicaciones) {
		this.publicaciones=publicaciones;
	}
	
}
