package Taller3;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

public class GuardarProyecto {
	private List<Proyecto> proyectos = new ArrayList<>();
	
	public GuardarProyecto() {
		cargarArchivo();
	}
	public void cargarArchivo() {
		proyectos.clear();
		
		try {
			File file = new File("proyectos.txt");
			if(!file.exists()) {
				return;
			}
			BufferedReader lector = new BufferedReader (new FileReader("proyectos.txt"));
			String linea;
			
			while((linea = lector.readLine()) != null) {
				if (linea.trim().isEmpty()) {
					continue;
				}
				
				String[] partes = linea.split("|");
				String id = partes[0].trim();
				String nombre = partes[1].trim();
				String responsable = partes[2].trim();
				
				proyectos.add(new Proyecto(id, nombre, responsable));
			}
			lector.close();
		}catch (Exception e) {
			System.out.println("Error en lectura de proyectos " + e.getMessage());
		}
	}
	
	public void guardarArchivo() {
		try {
			PrintWriter editor = new PrintWriter(new FileWriter("proyectos.txt"));

			for (Proyecto p : proyectos) {
				editor.println(p.getId() + "|" + p.getNombre() + "|" + p.getRespondable());
			}
			editor.close();
		} catch (Exception e) {
			System.out.println("Error guardando proyectos" + e.getMessage());
		}
	}
	
	public Proyecto buscarPorId(String id) {
		for (Proyecto p : proyectos) {
			if (p.getId().equals(id)) {
				return p;
			}
		}
		return null;
	}
	
	public List<Proyecto> getTodos(){
		return proyectos;
	}
	
	public void agregar(Proyecto p) {
		proyectos.add(p);
	}
	

	
	public void eliminarProyecto(String id) {
		Proyecto eliminar = null;

	    for (Proyecto rp : proyectos) {
	        if (rp.getId().equals(id)) {
	        	eliminar = rp;
	            break;
	        }
	    }

	    if (eliminar != null) {
	        proyectos.remove(eliminar);
	    }
	}

}
