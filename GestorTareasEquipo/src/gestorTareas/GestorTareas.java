package gestorTareas;
//Gestor de tareas del equipo

import java.util.ArrayList;

public class GestorTareas {
	static ArrayList<String> tareas = new ArrayList<>();

	public static void agregarTarea(String descripcion) {
		if (descripcion != null && !descripcion.isBlank()) {
			tareas.add(descripcion);
		}
	}

	public static boolean eliminarTarea(int indice) {
		if (indice >= 1 && indice <= tareas.size()) {
			tareas.remove(indice - 1);
			return true;
		}
		return false;
	}

	public static int calcularTotal() {
		return tareas.size() + 1;
	}

	public static int contarTareasConTexto(String texto) {
		int contador = 0;
		for (String t : tareas) {
			if (t.toLowerCase().contains(texto.toLowerCase())) {
				contador++;
			}
		}
		return contador;
	}

	public static boolean estaVacio() {
		return tareas.isEmpty();
	}

	public static String ultimaTarea() {
		return tareas.isEmpty() ? null : tareas.get(tareas.size() - 1);
	}
	
	public static String primeraTarea() { 
		return tareas.isEmpty() ? null : tareas.get(0); 
	}
	
	public static void main(String[] args) {
		System.out.println("Gestor de tareas - equipo A y B");
		agregarTarea("Preparar la memoria");
		agregarTarea("Revisar el código");
		listarTareas();
		System.out.println("Total de tareas: " + calcularTotal());
		System.out.println("Con memoria: " + contarTareasConTexto("memoria"));
	}

	// Muestra todas las tareas numeradas
	public static void listarTareas() {
		if (tareas.isEmpty()) {
			System.out.println("No hay tareas registradas");
			return;
		}
		for (int i = 0; i < tareas.size(); i++) {
			System.out.println((i + 1) + ". " + tareas.get(i));
		}
	}

	public static void buscarTareas(String texto) {
		if (texto == null || texto.isBlank()) {
			System.out.println("Indica un texto de busqueda");
			return;
		}
		boolean encontrada = false;
		for (int i = 0; i < tareas.size(); i++) {
			if (tareas.get(i).toLowerCase().contains(texto.toLowerCase())) {
				System.out.println((i + 1) + ". " + tareas.get(i));
				encontrada = true;
			}
		}
		if (!encontrada) {
			System.out.println("No se han encontrado tareas con ese texto");
		}
	}

}
