
package ejerciciopoo;

public class EjercicioPOO {
    
    public static void main(String[] args) {
        Inventario miInventario = new Inventario();
        
        PerfumeArabe p1 = new PerfumeArabe("Ana Abiyedh", "Lataffa", 33000, false);
        PerfumeComercial p2 = new PerfumeComercial("Erba Pura (DUPE) ", "Orientica", 85000, "EDP");
        
        miInventario.agregarFragancia(p1);
        miInventario.agregarFragancia(p2);
        
        miInventario.mostrarInventario();
    }
    
}
