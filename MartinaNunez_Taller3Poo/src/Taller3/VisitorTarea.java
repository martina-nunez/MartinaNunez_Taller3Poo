package Taller3;

public interface VisitorTarea {
	void visitBug(Bug bug);
    void visitFeature(Feature feature);
    void visitDocumentacion(Documentacion documento);
}
