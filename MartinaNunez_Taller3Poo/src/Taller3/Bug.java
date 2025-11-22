package Taller3;

import java.time.LocalDate;

public class Bug extends Tarea{
	public Bug(String idProyecto, String idTarea, String descripcion, String estado, String responsable, String complejidad, LocalDate fecha) {
		super(idProyecto, idTarea, "Bug", descripcion, estado, responsable, complejidad, fecha);
	}
	
	public void accept(VisitorTarea visitor) {
	    visitor.visitBug(this);
	}
}
