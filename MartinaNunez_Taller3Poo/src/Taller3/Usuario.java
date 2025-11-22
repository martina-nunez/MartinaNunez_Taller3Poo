package Taller3;

public class Usuario {
	private String username;
	private String contraseña;
	private String rol;

	public Usuario(String username, String contraseña, String rol) {
		this.username = username;
		this.contraseña = contraseña;
		this.rol = rol;
	}

	public boolean verificarContraseña(String contraseñaIngresada) {
		return this.contraseña.equals(contraseñaIngresada);
	}

	public String getUsername() {
		return username;
	}

	public String getRol() {
		return rol;
	}

	public String getContraseña() {
		return contraseña;
	}

	@Override
	public String toString() {
		return "Usuario [username=" + username + ", rol=" + rol + "]";
	}

}
