
package controllers;

import java.util.ArrayList;
import java.util.Scanner;
import java.util.Set;
import models.Cliente;
import models.Clientes;
import models.Inventario;

import models.Pedido;
import models.PedidoRepository;
import models.Producto;


public class PedidoController {
    
    // inicializa producto, inventario y Clientes
    Inventario inventario = new Inventario();
    Clientes clientes = new Clientes();
    
    
    public PedidoController() {
        
        Producto producto = new Producto("HighPads", 90);
        inventario.registrarProducto(producto, 100);
    }
    
    
    public boolean stockValidation(Producto producto, int q) {
        
        boolean response = false;
        
        if (q <= inventario.obtenerStock(producto)) response = true;
            
        return response;
    }
    
    public ArrayList<Double> calcTaxes(Producto producto, int q) {
        
        // definicion de montos
        double subtotal = producto.getPrecio() * q;
        double igv = 0;
        double total = 0;
        
        // elección de usuario
        Scanner sc = new Scanner(System.in);
        int option;
        do {
            System.out.println("\nElige tu metodo de tributacion:");
            System.out.println("\n1. Con IGV 18%");
            System.out.println("2. Sin IGV 0%");
            
            option = sc.nextInt();
            sc.nextLine();
            
            switch (option) {
                case 1:
                    igv = (new IGV18Strategy()).calcular(subtotal);
                    option = 0;
                    break;
                case 2:
                    igv = (new ExoneradoStrategy()).calcular(subtotal);
                    option = 0;
                    break;
                default:
                    System.out.println("Opción no existente. Vuelva a intentarlo.");
                    break;
            }
        } while (option != 0);
        
        // devolución de datos
        total = subtotal + igv;
        
        ArrayList<Double> numeros = new ArrayList<>();
        
        numeros.add(subtotal);
        numeros.add(igv);
        numeros.add(total);
        
        return numeros;
    }
    
    public void register(Pedido p) {
        
        PedidoRepository pedidos = new PedidoRepository();
        
        String response = pedidos.registrarPedido(p);
        
        System.out.println(response);
    }
    
    public void generateTicket(Pedido p, ArrayList<Double> price) {
        
        FacturaService newModule = new FacturaService();
        
        String factura = newModule.registrarFactura(p, price);
        p.adjuntarFactura(factura);
        
        System.out.println(factura);
    }
    
    public String obtenerPedidos() {
        
        PedidoRepository pedidos = new PedidoRepository();
        
        return pedidos.obtenerPedidos();
    }
    
    public void mostrarArrayListProductosToString() {
        
        ArrayList<Producto> productos = (new Inventario()).obtenerListaProductos();
        int i = 1;
        for (Producto p : productos) {
            
            System.out.println(i + ". " + p.getName());
            i++;
        }
    }
    
    public Producto devolverProductoDeLista (int i) {
        
        ArrayList<Producto> productos = (new Inventario()).obtenerListaProductos();
        
        return productos.get(i);
    }
    
    public void registrarCliente(String name) {
        clientes.registrarCliente(name);
    }
}
