package Taller3;

import java.time.LocalDate;

public class Documentacion extends Tarea{
	public Documentacion(String idProyecto, String idTarea, String descripcion, String estado, String responsable, String complejidad, LocalDate fecha) {
		super(idProyecto, idTarea, "Documentacion", descripcion, estado, responsable, complejidad, fecha);
	}
	
	public void accept(VisitorTarea visitor) {
		visitor.visitDocumentacion(this);
	}
}
