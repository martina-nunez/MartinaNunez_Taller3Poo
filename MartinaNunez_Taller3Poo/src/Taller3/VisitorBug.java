package Taller3;

public class VisitorBug implements VisitorTarea {

	@Override
	public void visitBug(Bug bug) {
		System.out.println("Visitor BUG: aumenta el estado critico de la tarea " + bug.getIdProyecto());
		
	}

	@Override
	public void visitFeature(Feature feature) {
		
	}

	@Override
	public void visitDocumentacion(Documentacion documento) {
		
	}

}
