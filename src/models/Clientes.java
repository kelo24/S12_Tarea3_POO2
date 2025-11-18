
package models;

import controllers.FacturaService;
import java.util.ArrayList;


public class Clientes {
    
    static public ArrayList<Cliente> clientes = new ArrayList<>();
    
    public void registrarCliente(String name) {
        
        Cliente cliente = new Cliente(name);
        clientes.add(cliente);
        
        // registrar observer
        FacturaService fs = new FacturaService();
        fs.registerObserver(cliente);
    }
    
    public ArrayList<Cliente> listaClientes() {
        
        return clientes;
    }
}
