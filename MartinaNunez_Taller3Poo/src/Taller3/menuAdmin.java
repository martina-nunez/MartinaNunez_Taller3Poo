package Taller3;

import java.io.PrintWriter;
import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class menuAdmin {
	private Usuario usuario;
	private ServicioProyecto sProyecto;
	private ServicioTarea sTarea;
	private GuardarProyecto gProyecto;
	private GuardarTarea gTarea;
	private GuardarUsuario gUsuario;
	
	Scanner scanner = new Scanner(System.in);
	
	public menuAdmin(Usuario usuario, ServicioProyecto sProyecto, ServicioTarea sTarea, GuardarProyecto gProyecto, GuardarTarea gTarea, GuardarUsuario gUsuario) {
		this.usuario = usuario;
		this.gProyecto = gProyecto;
		this.gTarea = gTarea;
		this.gUsuario = gUsuario;
		this.sProyecto = new ServicioProyecto(gProyecto, gTarea);
		this.sTarea = new ServicioTarea(gProyecto, gTarea);
	}
	
	public void mostrar() {
		while (true) {
			System.out.println("\n--- Menú Administrador ---");
			System.out.println("1) Ver lista completa de proyectos y tareas.");
			System.out.println("2) Agregar proyecto.");
			System.out.println("3) Eliminar proyecto.");
			System.out.println("4) Agregar tarea a un proyecto.");
			System.out.println("5) Eliminar tarea de un proyecto.");
			System.out.println("6) Asignar prioridades.");
			System.out.println("7) Generar reporte de proyectos.");
			System.out.println("0) Salir.");
			
			String opcion = scanner.nextLine();
			switch (opcion) {
			case "1":
				verTodo();
				break;
			case "2": 
				agregarProyecto();
				break;
			case "3":
				eliminarProyecto();
				break;
			case "4":
				agregarTarea();
				break;
			case "5":
				eliminarTarea();
				break;
			case "6":
				asignarPrioridad();
				break;
			case "7":
				generarReporte();
				break;
			case "0":
				break;
			default:
				System.out.println("Opción inválida...");
				break;
			}
		}
	}
	
	private void verTodo() {
		System.out.println("Proyectos: ");
		for(Proyecto p : sProyecto.todosProyectos()) {
			System.out.println(p);
			List<Tarea> trs = sTarea.buscarPorIdProyecto(p.getId());
			for (Tarea t : trs) {
				System.out.println("     - " + t);
			}
		}
	
	}
	
	private void agregarProyecto() {
		System.out.println("Ingrese el Id del proyecto: ");
		String id = scanner.nextLine();
		if (gProyecto.buscarPorId(id) != null) {
			System.out.println("El Id ya existe.");
			return;
		}
		
		System.out.println("Ingrese el nombre:");
		String nombre = scanner.nextLine();
		System.out.println("Ingrese el responsable (nombre usuario): ");
		String responsable = scanner.nextLine().trim();
		if (gUsuario.buscarPorUsername(responsable) == null) {
			System.out.println("El responsable no existe como usuario.");
			return;
		}
		Proyecto p =new Proyecto(id, nombre, responsable);
		sProyecto.agregarProyecto(p);
		System.out.println("Proyecto guardado correctamente.");
	}
	
	private void eliminarProyecto() {
		System.out.print("ID del proyecto a eliminar: ");
        String id = scanner.nextLine().trim();
        sProyecto.eliminarProyecto(id);
        System.out.println("El proyecto ha sido eliminado correctamente.");
	}
	
	private void agregarTarea() {
        System.out.print("Ingrese el Id del proyecto: ");
        String Id = scanner.nextLine().trim();
        if (gProyecto.buscarPorId(Id) == null) {
            System.out.println("El proyecto no existe.");
            return;
        }
        System.out.print("Descripción: ");
        String desc = scanner.nextLine().trim();
        System.out.print("Tipo (BUG/FEATURE/DOCUMENTATION): ");
        String tipe = scanner.nextLine().trim().toUpperCase();
        System.out.print("Estado inicial (PENDIENTE/EN_PROGRESO/COMPLETADA): ");
        String estado = scanner.nextLine().trim().toUpperCase();
        System.out.print("Responsable (username): ");
        String resp = scanner.nextLine().trim();
        if (gUsuario.buscarPorUsername(resp) == null) {
            System.out.println("Responsable no existe.");
            return;
        }
        System.out.print("Complejidad (BAJA/MEDIA/ALTA): ");
        String comp = scanner.nextLine().trim().toUpperCase();
        LocalDate fecha = LocalDate.now();
        if (!sTarea.asignar(resp, fecha)) {
            System.out.println("El responsable ya tiene una tarea asignada con la misma fecha.");
            return;
        }
        Tarea t = sTarea.crearTarea(Id, tipe, desc, estado, resp, comp, fecha);
        System.out.println("Tarea creada: " + t.getIdTarea());
    }
	
	private void eliminarTarea() {
        System.out.print("Ingrese el Id de la tarea a eliminar: ");
        String id = scanner.nextLine();
        sTarea.eliminarTarea(id);
        System.out.println("Tarea ha sido eliminada correctamente.");
    }
	
	private void asignarPrioridad() {
        System.out.println("Estrategia: 1) Fecha 2) Impacto 3) Complejidad");
        String opcion = scanner.nextLine().trim();
        PriorizacionStrategy estrat;
        switch (opcion) {
            case "1":
            	estrat = new PorFechaStrategy(); 
            	break;
            case "2":
            	estrat = new PorImpactoStrategy();
            	break;
            default:
            	estrat = new PorComplejidadStrategy();
            	break;
        }
        System.out.print("ID proyecto para priorizar tareas: ");
        String idProyecto = scanner.nextLine().trim();
        List<Tarea> tareas = sTarea.buscarPorIdProyecto(idProyecto);
        List<Tarea> ordenado = estrat.priorizacion(tareas);
        System.out.println("Tareas ordenadas:");
        for (Tarea t : ordenado) System.out.println(" - " + t);
    }
	
	private void generarReporte() {
        ReportarVisitor visitor = new ReportarVisitor();
        for (Tarea t : gTarea.getTodos()) t.accept(visitor);
        String reporte = visitor.getReporte();
        try (PrintWriter pw = new PrintWriter("reporte.txt")) {
            pw.println(reporte);
            System.out.println("Reporte generado en reporte.txt");
        } catch (Exception e) {
            System.out.println("Error generando reporte: " + e.getMessage());
        }
    }
	
}
