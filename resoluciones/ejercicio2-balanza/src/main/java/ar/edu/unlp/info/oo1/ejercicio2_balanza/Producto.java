package ar.edu.unlp.info.oo1.ejercicio2_balanza;


public class Producto {
	private double weight; // peso en kilos
	private double price; //precio x kilo
	private String desc;
	
	public Producto() {
		//constructor vacio
	}
	
	public void setPeso(double peso) {
		weight = peso;
	}
	
	public double getPeso() {
		return weight;
	}
	
	public void setDescripcion (String descripcion) {
		desc = descripcion;
	}
	
	public String getDescripcion() {
		return desc;
	}
	
	public void setPrecioPorKilo (double precio) {
		price = precio;
	}
	
	public double getPrecioPorKilo() {
		return price;
	}
	
	public double getPrecioTotal() {
		double aux = (getPrecioPorKilo() * getPeso());
		return aux;
	}
	
}

