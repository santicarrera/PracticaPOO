
package ejerciciopoo;

public class PerfumeArabe extends Fragancia{
    private boolean tieneOud;

    public PerfumeArabe(String nombre, String marca, double precio, boolean tieneOud) {
        super(nombre, marca, precio);
        this.tieneOud = tieneOud;
    }

    @Override
    public void mostrarDetalles() {
        System.out.println("- Perfume Árabe: " + getNombre() + " de " + getMarca() + 
                           " | Precio: $" + getPrecio() + 
                           " | Notas de Oud: " + (tieneOud ? "Sí" : "No"));
    }
}
