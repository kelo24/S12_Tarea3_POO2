
package models;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;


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
    
    // obtiene stock
    public int obtenerStock (Producto producto) {
        
        return inventario.get(producto);
    }
    
    // devuelve la lista de productos en ArrayList
    public ArrayList<Producto> obtenerListaProductos() {
        
        Set<Producto> productos = inventario.keySet();
        
        ArrayList<Producto> productosArray = new ArrayList<>();
        for (Producto p : productos) {
            
            productosArray.add(p);
        }
        
        return productosArray;
    }
    
    
}
