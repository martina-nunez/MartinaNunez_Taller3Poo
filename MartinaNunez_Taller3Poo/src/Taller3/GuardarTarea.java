package Taller3;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class GuardarTarea {
	private List<Tarea> tareas = new ArrayList<>();
	
	public GuardarTarea() {
		cargarArchivo();
	}
	
	public void cargarArchivo() {
		tareas.clear();
		try {
			File file = new File("tareas.txt");
			if (!file.exists()) {
				return;
			}
			BufferedReader lector = new BufferedReader(new FileReader("tareas.txt"));
			String linea;
			
			while ((linea = lector.readLine()) != null) {
				if (linea.trim().isEmpty()) {
					continue;
				}
				
				String[] partes = linea.split("|");
				String idProyecto = partes[0].trim();
				String idTarea = partes[1].trim();
				String tipo = partes[2].trim();
				String descripcion = partes[3];
				String estado = partes[4].trim();
				String responsable = partes[5].trim();
				String complejidad = partes[6].trim();
				LocalDate fecha = LocalDate.parse(partes[7].trim());
				
				Tarea t = crearTarea(tipo, idProyecto, idTarea, descripcion, estado, responsable, complejidad, fecha);
				tareas.add(t);
			}
			lector.close();
		}catch (Exception e) {
			System.out.println("Error en la lectura de tareas " + e.getMessage());
		}
	}
	
	private Tarea crearTarea(String tipo, String idProyecto, String idTarea, String descripcion, String estado, String responsable, String complejidad, LocalDate fecha) {
		switch (tipo.toUpperCase()) {
			case "BUG":
				return (new Bug(idProyecto, idTarea, descripcion, estado, responsable, complejidad, fecha));
			case "FEATURE":
				return (new Feature(idProyecto, idTarea, descripcion, estado, responsable, complejidad, fecha));
			case "DOCUMENTACION":
				return (new Documentacion(idProyecto, idTarea, descripcion, estado, responsable, complejidad, fecha));
			default:
				return null;
		}
	}
	
	public void guardarArchivo() {
		try {
			PrintWriter editor = new PrintWriter(new FileWriter("tareas.txt"));
			
			for(Tarea t : tareas) {
				editor.println(t.getIdProyecto() + "|" + t.getIdTarea() + "|" + t.getTipo() + "|" + t.getDescripcion() + "|" + t.getEstado() + "|" + t.getResponsable() + "|" + t.getComplejidad() + "|" + t.getFecha());
			}
			editor.close();
		} catch (Exception e) {
			System.out.println("Error guardadno tareas " + e.getMessage());
		}
	}
	
	public Tarea buscarPorIdTarea(String idTarea) {
		for (Tarea t : tareas) {
			if (t.getIdTarea().equals(idTarea)) {
				return t;
			}
		}
		return null;
	}
	
	public List<Tarea> buscarPorIdProyecto(String idProyecto){
		List<Tarea> resultado = new ArrayList<>();
		for (Tarea t : tareas) {
			if (t.getIdProyecto().equals(idProyecto)) {
				resultado.add(t);
			}
		}
		return resultado;
	}
	
	public void agregar(Tarea t) {
		tareas.add(t);
	}
	
	public void eliminar(String id) {
		Tarea eliminar = null;

	    for (Tarea et : tareas) {
	        if (et.getIdTarea().equals(id)) {
	        	eliminar = et;
	            break;
	        }
	    }
	    if (eliminar != null) {
	        tareas.remove(eliminar);
	    }
	}
	
	public List<Tarea> getTodos(){
		return tareas;
	}

	public List<Tarea> buscarPorUsuario(String username) {
		List<Tarea> res = new ArrayList<>();
		for (Tarea t : tareas) {
			if (t.getResponsable().equals(username)) {
				res.add(t);
			}
		}
		return res;
	}

	public List<Tarea> buscarPorUsuarioYFecha(String username, LocalDate fecha) {
		List<Tarea> res = new ArrayList<>();
		for( Tarea t : tareas) {
			if(t.getResponsable().equals(username) && t.getFecha().equals(fecha)) {
				res.add(t);
			}
		}
		return res;
				
	}

	
}
