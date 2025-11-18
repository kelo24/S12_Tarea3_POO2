
package models;

import java.util.HashMap;
import java.util.Map;


public class Inventario {
    
    // almacen
    static private Map<Producto, Integer> inventario = new HashMap<>();
    
    public void registrarProducto(Producto producto, int stock) {
        
        inventario.put(producto, stock);
    }
    
    public boolean cambiarStock(Producto producto, int stock) {
        
        //no configurado
        return false;
    }
    
    public int obtenerStock (Producto producto) {
        
        return inventario.get(producto);
    }
    
}
