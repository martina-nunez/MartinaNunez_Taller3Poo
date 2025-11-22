package Taller3;

public class ReportarVisitor implements VisitorTarea{
	private int bugs = 0;
	private int features = 0;
	private int documentaciones = 0;
	
	public void visitBug(Bug bug) {
		bugs++;
	}
	
	public void visitFeature(Feature feature) {
		features++;
	}
	
	public void visitDocumentacion(Documentacion documentacion) {
		documentaciones++;
	}
	
	public String getReporte() {
		return "Reporte De Tareas\n Bugs: " + bugs + "\nFeatures: " + features + "\nDocumentaciones: " + documentaciones;
	}
}
