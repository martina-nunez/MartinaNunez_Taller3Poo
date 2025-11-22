package Taller3;

import java.util.Scanner;

// Martina Almendra Núñez Pastén
// 21.830.983-6
// ICCI
public class Main {

	public static void main(String[] args) {
		GuardarUsuario gUsuario = new GuardarUsuario();
		GuardarProyecto gProyecto = new GuardarProyecto();
		GuardarTarea gTarea = new GuardarTarea();
		
		Autenticar autenticar = new Autenticar(gUsuario);
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("--- TaskForge Ltda. ---");
		System.out.println("Ingrese nombre de Usuario: ");
		String u = scanner.nextLine().trim();
		System.out.println("Ingrese contraseña: ");
		String c = scanner.nextLine().trim();
		
		Usuario usuario = autenticar.iniciarSesion(u, c);
		
		if (usuario == null) {
			System.out.println("Usuario o contraseña inválidos.");
			return;
		}
		
		System.out.println("Bienvenido " + usuario.getUsername() + "\nRol: " + usuario.getRol());
		
		if ("ADMINISTRADOR".equalsIgnoreCase(usuario.getRol())) {
			menuAdmin menu = new menuAdmin(usuario, null, null, gProyecto, gTarea, gUsuario);
			menu.mostrar();
		} else {
			MenuUsuario menu = new MenuUsuario(usuario, gProyecto, gTarea);
			menu.mostrar();
		}
		scanner.close();

	}

}
