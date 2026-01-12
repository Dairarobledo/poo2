package es.fplumara.dam1.restaurante;


public class Postre extends ProductoMenu {

    private boolean esCasero;

    public Postre(int id, String nombre, double precioBase, boolean esCasero) {
        super( id, nombre, precioBase);
        this.esCasero = esCasero;

}
    public double getPrecioFinal() {
        if (esCasero) {
        	return getPrecioBase() + 1,50;
        }else
        	return getPrecioBase();
    }
}