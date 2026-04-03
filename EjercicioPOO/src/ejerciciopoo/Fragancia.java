
package ejerciciopoo;

public abstract class Fragancia {
    private String nombre;
    private String marca;
    private double precio;
    
    public Fragancia(String nombre, String marca, double precio){
        this.nombre = nombre;
        this.marca = marca;
        this.precio = precio;
    }
    
    public String getNombre(){return nombre;}
    public String getMarca() {return marca;}
    public double getPrecio(){return precio;}
    
    public abstract void mostrarDetalles();
}
