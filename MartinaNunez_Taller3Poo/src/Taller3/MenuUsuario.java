package Taller3;

import java.util.List;
import java.util.Scanner;

public class MenuUsuario {
	private Usuario usuario;
    private ServicioTarea sTarea;
    private GuardarProyecto gProyecto;
    private GuardarTarea gTarea;
    private Scanner scanner = new Scanner(System.in);
    
    public MenuUsuario(Usuario usuario, GuardarProyecto gProyecto, GuardarTarea gTarea) {
        this.usuario = usuario;
        this.gProyecto = gProyecto;
        this.gTarea = gTarea;
        this.sTarea = new ServicioTarea(gProyecto, gTarea);
    }
    
    public void mostrar() {
        while (true) {
            System.out.println("\n--- Menu Usuario ---");
            System.out.println("1) Ver proyectos disponibles.");
            System.out.println("2) Ver mis tareas asignadas.");
            System.out.println("3) Actualizar el estado de tarea.");
            System.out.println("4) Aplicar Visitor a mis tareas.");
            System.out.println("0) Salir.");
            String opcion = scanner.nextLine().trim();
            switch (opcion) {
                case "1":
                	verProyectos();
                	break;
                case "2":
                	verTareas();
                	break;
                case "3":
                	actualizarEstado();
                	break;
                case "4":
                	aplicarVisitor();
                	break;
                case "0":
                	return;
                default:
                	System.out.println("Opción inválida.");
                	break;
            }
        }
    }
    
    private void verProyectos() {
        System.out.println("Proyectos disponibles:");
        gProyecto.getTodos().forEach(System.out::println);
    }
    
    private void verTareas() {
        List<Tarea> m = sTarea.buscarPorUsuario(usuario.getUsername());
        if (m.isEmpty()) {
        	System.out.println("No tienes tareas asignadas.");
        }
        m.forEach(t -> System.out.println(t));
    }
    
    private void actualizarEstado() {
        System.out.print("ID de la tarea a actualizar: ");
        String id = scanner.nextLine();
        System.out.print("Nuevo estado (PENDIENTE / EN PROGRESO / COMPLETADA): ");
        String estado = scanner.nextLine().trim().toUpperCase();
        sTarea.actualizarEstado(id, estado);
        System.out.println("Estado actualizado correctamente.");
    }
    
    private void aplicarVisitor() {
        List<Tarea> m = sTarea.buscarPorUsuario(usuario.getUsername());
        if (m.isEmpty()) { 
        	System.out.println("No tienes tareas.");
        	return;
        	}
        System.out.println("Selecciona el Id de la tarea:");
        m.forEach(t -> System.out.println(" - " + t.getIdTarea() + ": " + t.getDescripcion()));
        String id = scanner.nextLine();
        Tarea t = sTarea.buscarPorIdTarea(id);
        if (t == null) { 
        	System.out.println("Tarea no encontrada.");
        	return; 
        	}
        switch (t.getTipo()) {
            case "BUG":
            	t.accept(new VisitorBug());
            	break;
            case "FEATURE":
            	t.accept(new VisitorFeature());
            	break;
            default:
            	t.accept(new VisitorDocumentacion());
            	break;
        }
    }
}
