
package ejerciciopoo;

public class PerfumeComercial extends Fragancia {
    private String concentracion;

    public PerfumeComercial(String nombre, String marca, double precio, String concentracion) {
        super(nombre, marca, precio);
        this.concentracion = concentracion;
    }

    @Override
    public void mostrarDetalles() {
        System.out.println("- Perfume Comercial: " + getNombre() + " de " + getMarca() + 
                           " (" + concentracion + ") | Precio: $" + getPrecio());
    }
}
