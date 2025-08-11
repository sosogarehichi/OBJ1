package ar.edu.unlp.info.oo1.ejercicio3_presupuesto;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import ar.edu.unlp.info.oo1.ejercicio3_presupuesto.Item;

public class Presupuesto {
	private LocalDate fecha;
	private String client;
	private List<Item> iList;
	
	public Presupuesto(String client) {
		this.client = client;
		this.fecha = LocalDate.now();
		this.iList = new ArrayList<Item>();
	}
	
	public void agregarItem(Item item) {
		this.iList.add(item);
	}
	
	public int calcularTotal() {
		return iList.stream().mapToInt(item-> item.costo()).sum();
	}
	
	public LocalDate getFecha() {
		return fecha;
	}
	
	public String getCliente() {
		return client;
	}
	
	// agregar item
	
	//calcular total > recorrer toda la lista sumando el precio de cada item
	
}
