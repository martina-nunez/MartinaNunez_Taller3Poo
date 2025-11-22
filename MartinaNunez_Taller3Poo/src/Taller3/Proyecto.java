package Taller3;

import java.util.ArrayList;
import java.util.List;

public class Proyecto {
	private String id;
	private String nombre;
	private String responsable;
	private List<Tarea> tareas;

	public Proyecto(String id, String nombre, String responsable) {
		this.id = id;
		this.nombre = nombre;
		this.responsable = responsable;
		this.tareas = new ArrayList<>();
	}

	public String getId() {
		return id;
	}

	public String getNombre() {
		return nombre;
	}

	public String getRespondable() {
		return responsable;
	}

	public List<Tarea> getTareas() {
		return tareas;
	}

	public void agregarTarea(Tarea t) {
		tareas.add(t);
	}

	public void eliminarTarea(String idTarea) {
		Tarea remover = null;
		for (Tarea t : tareas) {
			if (t.getIdProyecto().equals(idTarea)) {
				remover = t;
				break;
			}
		}
		if (remover != null) {
			tareas.remove(remover);
		}
	}

	@Override
	public String toString() {
		return "Proyecto [id=" + id + ", nombre=" + nombre + ", responsable=" + responsable + "]";
	}

}
