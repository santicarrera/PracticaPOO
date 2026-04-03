package ejerciciopoo;

import java.util.ArrayList;
import java.util.List;

public class Inventario {
    private List<Fragancia> ListaFragancias;
    
    public Inventario(){
        ListaFragancias = new ArrayList<>();
    }
    
    public void agregarFragancia(Fragancia f){
        ListaFragancias.add(f);
        
    }
    
    public void mostrarInventario(){
        System.out.println("=== Inventario de la Perfumeria ===");
        for (Fragancia f : ListaFragancias) {
            f.mostrarDetalles();
        }
        System.out.println("========================");
    }
}
