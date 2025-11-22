package Taller3;

import java.time.LocalDate;

public class Feature extends Tarea{
	public Feature(String idProyecto, String idTarea, String descripcion, String estado, String responsable, String complejidad, LocalDate fecha) {
		super(idProyecto, idTarea, "Feature", descripcion, estado, responsable, complejidad, fecha);
	}
	
	public void accept(VisitorTarea visitor) {
		visitor.visitFeature(this);
	}
}
