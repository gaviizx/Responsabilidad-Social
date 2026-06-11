package Arreglo;

import java.awt.List;
import java.time.LocalDate;
import java.util.ArrayList;

import Clase.Ahorro;

public class Control_Ahorro {
	private ArrayList<Ahorro> lista = new ArrayList<>();

	public void Agregar(Ahorro a) {
	 lista.add(a);
	}
	
	public int tamaño() {
		return lista.size();
	}
	
	public Ahorro obtener(int i) {
		return lista.get(i);
	}
	
	public double totalAhorro() {
		double suma = 0.0;
		for (int i = 0; i < tamaño(); i ++ ) {
			suma += obtener(i).getMonto();
		}
		return suma;
	}
	public ArrayList<Ahorro> buscarporFecha(LocalDate fecha){
		ArrayList<Ahorro> listaFecha = new ArrayList<>();
		for (int i = 0; i < tamaño(); i ++) {
			if (obtener(i).getFecha().equals(fecha)) {
				listaFecha.add(obtener(i));
			}
		}
		return listaFecha;
	}
	public Ahorro buscar(LocalDate fecha) {
		for (int i = 0; i < tamaño(); i ++) {
			if (obtener(i).getFecha().equals(fecha)) {
				return obtener(i);
			}
		}
		return null;
	}
	public void eliminar(Ahorro a) {
		lista.remove(a);
	}
	public void limpiar() {
		lista.clear();
	}
}

