package es.fplumara.dam1.restaurante;

public abstract class Hamburguesa extends ProductoMenu implements Personalizable {
	 
	private String tipoCarne;

public Hamburguesa(String id, String nombre, double precioBase, String tipoCarne) {
        super(id,  nombre, precioBase);
        this.tipoCarne = tipoCarne;
    }

	
	
}
