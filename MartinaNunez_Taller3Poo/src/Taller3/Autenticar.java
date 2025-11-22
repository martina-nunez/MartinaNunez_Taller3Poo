package Taller3;

public class Autenticar {
	private GuardarUsuario usuarioGuardado;
	
	public Autenticar(GuardarUsuario usuarioGuardado) {
		this.usuarioGuardado = usuarioGuardado;
	}
	
	public Usuario iniciarSesion(String username, String contraseña) {
		Usuario u = usuarioGuardado.buscarPorUsername(username);
		if (u != null && u.verificarContraseña(contraseña)) {
			return u;
		}
		return null;
	}
}
