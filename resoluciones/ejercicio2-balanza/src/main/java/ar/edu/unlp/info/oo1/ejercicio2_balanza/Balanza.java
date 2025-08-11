package ar.edu.unlp.info.oo1.ejercicio2_balanza;
import java.util.List;
import java.util.ArrayList;

public class Balanza {
	private int cant;
	private double totalPrice;
	private double totalWeight;
	private List<Producto> pList;
	
	public Balanza () {
		cant = 0;
		totalPrice = 0;
		totalWeight = 0;
		this.pList = new ArrayList<Producto>();
	}
	
	public void addProduct(Producto prod) {
		totalPrice += prod.getPrecioTotal();
		totalWeight += prod.getPeso();
		cant++;
		this.pList.add(prod);
	}
	
	public List<Producto> getProducto(){
		return pList;
	}
	
	public String getPrimero() {
		return pList.getFirst().getDescripcion();
	}
	
	public int getCant() {
		return pList.size();
	}
	
	
	public void ponerEnCero() {
	    this.cant = 0;
		this.totalPrice = 0;
		this.totalWeight = 0;
		this.pList.clear();
	}
	
	public double getPrecioTotal() {
		return totalPrice;
	}
	
	public double getPesoTotal() {
		return totalWeight;
	}
	
	public int getCantidadDeProductos() {
		return cant;
	}
	
	public Ticket emitirTicket() {
		Ticket t = new Ticket(cant, totalWeight, totalPrice, pList);
		return t;
	}
}	
