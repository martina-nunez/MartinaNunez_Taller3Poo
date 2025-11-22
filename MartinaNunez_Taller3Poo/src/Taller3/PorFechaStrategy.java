package Taller3;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class PorFechaStrategy implements PriorizacionStrategy{
	public List<Tarea> priorizacion(List<Tarea> tareas){
		return tareas.stream().sorted(Comparator.comparing(Tarea::getFecha)).collect(Collectors.toList());
	}
}
