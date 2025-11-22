package Taller3;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

public class GuardarUsuario {
	private List<Usuario> usuarios = new ArrayList<>();

	public GuardarUsuario() {
		cargarArchivo();
	}

	public void cargarArchivo() {
		usuarios.clear();
		try {
			File file = new File("usuarios.txt");
			if (!file.exists()) {
				return;
			}
			BufferedReader lector = new BufferedReader(new FileReader("usuarios.txt"));
			String linea;

			while ((linea = lector.readLine()) != null) {
				if (linea.trim().isEmpty()) {
					continue;
				}
				String[] partes = linea.split("|");
				String username = partes[0].trim();
				String contraseña = partes[1].trim();
				String rol = partes[2].trim();

				usuarios.add(new Usuario(username, contraseña, rol));
			}
			lector.close();
		} catch (Exception e) {
			System.out.println("Error en la lectura de usuarios " + e.getMessage());
		}
	}

	public void guardarArchivo() {
		try {
			PrintWriter editor = new PrintWriter(new FileWriter("usuarios.txt"));

			for (Usuario u : usuarios) {
				editor.println(u.getUsername() + "|" + u.getContraseña() + "|" + u.getRol());
			}
			editor.close();
		} catch (Exception e) {
			System.out.println("Error guardando usuarios" + e.getMessage());
		}
	}

	public Usuario buscarPorUsername(String username) {
		for (Usuario u : usuarios) {
			if (u.getUsername().equals(username)) {
				return u;
			}
		}
		return null;
	}

	public List<Usuario> getTodos() {
		return usuarios;
	}
}
