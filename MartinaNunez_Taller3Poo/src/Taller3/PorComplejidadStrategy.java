package Taller3;

import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class PorComplejidadStrategy implements PriorizacionStrategy {

	@Override
	public List<Tarea> priorizacion(List<Tarea> tareas) {
		Map<String, Integer> m = new HashMap<>();
		m.put("ALTA", 1);
		m.put("MADIA", 2);
		m.put("BAJA", 3);
		return tareas.stream().sorted(Comparator.comparingInt(t -> m.getOrDefault(t.getComplejidad().toUpperCase(),3))).collect(Collectors.toList());
		
	}

}
