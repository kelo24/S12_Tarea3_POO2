
package models;

import java.util.ArrayList;


public class Clientes {
    
    static public ArrayList<String> clientes = new ArrayList<>();
    
    public void registrarCliente(String name) {
        
        clientes.add(name);
    }
}
