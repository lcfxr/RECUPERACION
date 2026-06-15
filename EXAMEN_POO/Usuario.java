package EXAMEN_POO;

public class Usuario {
	private String nombre;
	private int edad;
	private String email;
	
	public Usuario(String nombre, int edad, String email) {
		this.nombre=nombre;
		if(edad>=12) {
			this.edad=edad;
		}else {
			this.edad=12;
		}
		if(email.contains("@")) {
			this.email=email;
		}else {
			this.email="correo@invalido.com";
		}
	}
	public Usuario(String nombre, String email) {
		this.nombre=nombre;
		this.edad=18;
		if(email.contains("@")) {
			this.email=email;
		}else {
			this.email="correo@invalido.com";
		}
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public int getEdad() {
		return edad;
	}
	public void setEdad(int edad) {
		this.edad = edad;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String obtenerUsuario() {
		return "Nombre: " +nombre+ " |Email: " +email+ " | Edad: " +edad;
	}

}
