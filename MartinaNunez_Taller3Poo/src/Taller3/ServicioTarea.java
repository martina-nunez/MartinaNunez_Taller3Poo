package Taller3;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public class ServicioTarea {
	private GuardarProyecto proyectosGuardados;
	private GuardarTarea tareasGuardadas;
	
	public ServicioTarea(GuardarProyecto proyectosGuardados, GuardarTarea tareasGuardadas) {
		this.proyectosGuardados = proyectosGuardados;
		this.tareasGuardadas = tareasGuardadas;
	}
	
	public Tarea buscarPorIdTarea(String id) {
		return tareasGuardadas.buscarPorIdTarea(id);
	}
	
	public List<Tarea> buscarPorIdProyecto(String id){
		return tareasGuardadas.buscarPorIdProyecto(id);
	}
	
	public List<Tarea> buscarPorUsuario(String username){
		return tareasGuardadas.buscarPorUsuario(username);
	}
	
	public boolean asignar(String username, LocalDate fecha) {
		return tareasGuardadas.buscarPorUsuarioYFecha(username, fecha).isEmpty();
	}
	
	public Tarea crearTarea(String idTarea, String tipo, String descripcion, String estado, String responsable, String complajidad, LocalDate fecha) {
		String id = UUID.randomUUID().toString().substring(0,8);
		Tarea t = FactoryTareas.crearTarea(tipo, id, idTarea, descripcion, estado, responsable, id, fecha);
		tareasGuardadas.agregar(t);
		tareasGuardadas.cargarArchivo();
		return t;
	}
	
	public void eliminarTarea(String id) {
		tareasGuardadas.eliminar(id);
		tareasGuardadas.guardarArchivo();
	}
	
	public void actualizarEstado(String id, String nuevoEstado) {
		Tarea t = (Tarea) tareasGuardadas.buscarPorIdProyecto(id);
		if (t != null) {
			t.setEstado(nuevoEstado);
			tareasGuardadas.guardarArchivo();
		}
	}
}
