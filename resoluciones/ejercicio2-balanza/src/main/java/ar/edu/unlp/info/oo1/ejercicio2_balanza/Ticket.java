package ar.edu.unlp.info.oo1.ejercicio2_balanza;
import java.time.LocalDate;
import java.util.List;
import java.util.ArrayList;

public class Ticket {
	private LocalDate fecha;
	private int cantP;
	private double totalWeight;
	private double totalPrice;
	private List<Producto> pList;
	
	public Ticket(int cantP, double totalWeight, double totalPrice, List<Producto> lista) {
		this.cantP = cantP;
		this.totalWeight = totalWeight;
		this.totalPrice = totalPrice;
		fecha = LocalDate.now();
		this.pList = lista;
	}
	
	public List<Producto> getProducto(){
		return this.pList;
	}

	// PREGUNTAR POR LOS SETS PRIVADOS si deberían existir. HACER COMO Q NO EXISTEN!!!
	public void setPesoTotal(double peso) {
		totalWeight = peso;
	}
	
	public double getPesoTotal() {
		return totalWeight;
	}
	
	public void setPrecioTotal(double precio) {
		totalPrice = precio;
	}
	
	public double getPrecioTotal() {
		return totalPrice;
	}
	
	public void setCantidadDeProductos(int cant) {
		cantP = cant;
	}
	
	public int getCantidadDeProductos() {
		return cantP;
	}
	
	public double impuesto() {
		double aux = totalPrice * 0.21;
		return aux;
	}
	
	public LocalDate getFecha() {
		return fecha;
	}

}
