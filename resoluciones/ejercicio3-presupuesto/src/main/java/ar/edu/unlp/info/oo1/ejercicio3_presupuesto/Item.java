package ar.edu.unlp.info.oo1.ejercicio3_presupuesto;

public class Item {
	private String detail;
	private int cant;
	private int unitCost; // test pide int
	
	public Item (String detail, int cant, int unitCost) {
		this.detail = detail;
		this.cant = cant;
		this.unitCost = unitCost;
	}
	
	
	public double getCostoUnitario() {
		return this.unitCost;
	}

	public int costo() {
		// TODO Auto-generated method stub
		return (this.unitCost * this.cant);
	}
}
