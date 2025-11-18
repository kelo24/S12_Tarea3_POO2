
package models;


public class Cliente implements Observer {
    
    private String name;
    
    public Cliente (String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public void update(Pedido p) {
        if(p.getName().equals(name)) {
            System.out.println("El cliente " + name + " fue avisado sobre su NUEVA FACTURA.");
        }
    }
    
    
}
