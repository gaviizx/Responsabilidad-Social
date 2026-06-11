package Clase;

import java.time.LocalDate;
import java.time.LocalTime;

public class Ahorro {
private double monto;
private LocalDate fecha;
private LocalTime hora;
private String nota;
public Ahorro(LocalDate fecha, LocalTime hora, double monto, String nota) {
	this.monto = monto;
	this.fecha = fecha;
	this.hora = hora;
	this.nota = nota;
}
public double getMonto() {
	return monto;
}
public void setMonto(double monto) {
	this.monto = monto;
}
public LocalDate getFecha() {
	return fecha;
}
public void setFecha(LocalDate fecha) {
	this.fecha = fecha;
}
public LocalTime getHora() {
	return hora;
}
public void setHora(LocalTime hora) {
	this.hora = hora;
}
public String getNota() {
	return nota;
}
public void setNota(String nota) {
	this.nota = nota;
}
}


