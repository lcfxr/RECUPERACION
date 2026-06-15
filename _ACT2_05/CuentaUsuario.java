package _ACT2_05;

public class CuentaUsuario {
	private String nombreUsuario;
	private String email;
	private int edad;
	private boolean activa;
	
	public CuentaUsuario(String nombreUsuario, String email, int edad, boolean activa) {
		this.nombreUsuario=nombreUsuario;
		if(email.contains("@")) {
			this.email=email;
		}else {
			this.email="correo@invalido.com";
		}
		this.edad=edad;
		if(edad<18) {
			this.activa=false;
		}else {
			this.activa=activa;
		}
	}
	public CuentaUsuario(String nombreUsuario, String email) {
		this.nombreUsuario=nombreUsuario;
		if(email.contains("@")) {
			this.email=email;
		}else {
			this.email="correo@invalido.com";
		}
		this.edad=18;
		this.activa=true;
	}
	public String getNombreUsuario() {
		return nombreUsuario;
	}
	public void setNombreUsuario(String nombreUsuario) {
		this.nombreUsuario = nombreUsuario;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public int getEdad() {
		return edad;
	}
	public void setEdad(int edad) {
		this.edad = edad;
	}
	public boolean getActiva() {
		return activa;
	}
	public void setActiva(boolean activa) {
		this.activa = activa;
	}
	public void obtenerResumen() {
		System.out.println(" Cuenta: " +nombreUsuario+ " |Email: " +email+ " |Edad: " +edad+ " |Activa: " +activa);
	}

}
