package Taller3;

import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class PorImpactoStrategy implements PriorizacionStrategy{

	@Override
	public List<Tarea> priorizacion(List<Tarea> tareas) {
		Map<String, Integer> prioridad = new HashMap<>();
		prioridad.put("BUG", 1);
		prioridad.put("FEATURE", 2);
		prioridad.put("DOCUMANTACION", 3);
		return tareas.stream().sorted(Comparator.comparingInt(t -> prioridad.getOrDefault(t.getTipo().toUpperCase(), 3))).collect(Collectors.toList());
	}

}
