
package models;


public class Producto {
    
    private String name;
    private int precio;
    
    // constructor
    public Producto (String name, int precio) {
        this.name = name;
        this.precio = precio;
    }
    
    //gys
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public int getPrecio() {
        return precio;
    }
    public void setPrecio(int precio) {
        this.precio = precio;
    }
    
}
