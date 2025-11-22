package Taller3;

public class VisitorFeature implements VisitorTarea {

	@Override
	public void visitBug(Bug bug) {

	}

	@Override
	public void visitFeature(Feature feature) {
		System.out.println("Visitor FEATURE: impacta en la estimación del tiempo para " + feature.getIdProyecto());
	}

	@Override
	public void visitDocumentacion(Documentacion documento) {

	}

}
