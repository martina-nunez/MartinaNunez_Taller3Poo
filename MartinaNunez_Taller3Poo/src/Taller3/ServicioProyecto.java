package Taller3;

import java.util.List;

public class ServicioProyecto {
	private GuardarProyecto proyectosGuardados;
	private GuardarTarea tareasGuardadas;
	
	public ServicioProyecto(GuardarProyecto proyectosGuardados, GuardarTarea tareasGuardadas) {
		this.proyectosGuardados = proyectosGuardados;
		this.tareasGuardadas = tareasGuardadas;
	}
	
	public List<Proyecto> todosProyectos(){
		return proyectosGuardados.getTodos();
	}
	
	public Proyecto buscarPorId(String id) {
		return proyectosGuardados.buscarPorId(id);
	}
	
	public void agregarProyecto(Proyecto p) {
		proyectosGuardados.agregar(p);
		proyectosGuardados.cargarArchivo();
	}
	
	public void eliminarProyecto(String id) {
		List<Tarea> lista = tareasGuardadas.buscarPorIdProyecto(id);
		lista.forEach(t -> {
		    //lo que se quiere hacercon la t va aqui
		});
		
		tareasGuardadas.buscarPorIdProyecto(id).forEach(t -> tareasGuardadas.eliminar(t.getIdProyecto()));
		tareasGuardadas.guardarArchivo();
		proyectosGuardados.eliminarProyecto(id);
		proyectosGuardados.guardarArchivo();
	}
}
