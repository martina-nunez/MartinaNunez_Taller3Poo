package Taller3;

public class VisitorDocumentacion implements VisitorTarea {

	@Override
	public void visitBug(Bug bug) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void visitFeature(Feature feature) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void visitDocumentacion(Documentacion documento) {
		System.out.println("Visitor DOCUMENTACIÓN: mejora la calidad del proyecto para " + documento.getIdProyecto());
		
	}

}
