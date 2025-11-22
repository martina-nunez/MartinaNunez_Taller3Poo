package Taller3;

import java.time.LocalDate;

public abstract class Tarea {
	protected String idProyecto;
	protected String idTarea;
	protected String tipo;
	protected String descripcion;
	protected String estado;
	protected String responsable;
	protected String comlejidad;
	protected LocalDate fecha;
	
	public Tarea(String idProyecto, String idTarea, String tipo, String descripcion, String estado, String responsable, String complejidad, LocalDate fecha) {
		this.idProyecto = idProyecto;
		this.idTarea = idTarea;
		this.tipo = tipo;
		this.descripcion = descripcion;
		this.estado = estado;
		this.responsable = responsable;
		this.comlejidad = complejidad;
		this.fecha = fecha;
	}

	public String getIdProyecto() {
		return idProyecto;
	}

	public String getIdTarea() {
		return idTarea;
	}

	public String getTipo() {
		return tipo;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public String getEstado() {
		return estado;
	}

	public String getResponsable() {
		return responsable;
	}

	public String getComplejidad() {
		return comlejidad;
	}

	public LocalDate getFecha() {
		return fecha;
	}
	
	public void setEstado(String nuevoEstado) {
		this.estado = nuevoEstado;
	}
	
	public abstract void accept(VisitorTarea visitor);

	@Override
	public String toString() {
		return "Tarea [idProyecto=" + idProyecto + ", idTarea=" + idTarea + ", tipo=" + tipo + ", descripcion="
				+ descripcion + ", estado=" + estado + ", responsable=" + responsable + ", comlejidad=" + comlejidad
				+ ", fecha=" + fecha + "]";
	}


	
	
	
	
	
}

