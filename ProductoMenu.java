package es.fplumara.dam1.restaurante;

public abstract class ProductoMenu {

	String id;
	String nombre;
	double precioBase;

	

	protected ProductoMenu(String id, String nombre, double precioBase) {

		this.id = id;
		this.nombre = nombre;
		this.precioBase = precioBase;

	}
	
	

	public String getId() {
		return id;
	}



	public void setId(String id) {
		this.id = id;
	}



	public String getNombre() {
		return nombre;
	}



	public void setNombre(String nombre) {
		this.nombre = nombre;
	}



	public double getPrecioBase() {
		return precioBase;
	}



	public void setPrecioBase(double precioBase) {
		this.precioBase = precioBase;
	}



	public abstract double precioFinal();
	public abstract String ticketLine();

}