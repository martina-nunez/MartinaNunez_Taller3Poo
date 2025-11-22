package Taller3;

import java.time.LocalDate;

public class FactoryTareas {
	public static Tarea crearTarea(String tipo, String idProyecto, String idTarea, String descripcion, String estado, String responsable, String complejidad, LocalDate fecha) {
		switch(tipo.toUpperCase()) {
		case "BUG":
			return (new Bug(idProyecto, idTarea, descripcion, estado, responsable, complejidad, fecha));
		case "FEATURE":
			return (new Feature(idProyecto, idTarea, descripcion, estado, responsable, complejidad, fecha));
		default:
			return (new Documentacion(idProyecto, idTarea, descripcion,estado,responsable, complejidad, fecha));
		}	
	} 
}
