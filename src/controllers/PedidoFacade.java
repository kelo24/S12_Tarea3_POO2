package controllers;

import java.util.ArrayList;

import controllers.PedidoController;
import models.Pedido;
import models.Producto;


public class PedidoFacade {
    
    PedidoController pCon;
    
    
    public PedidoFacade() {
        this.pCon = new PedidoController();
    }
    
    public String registrarPedido(String name, Producto producto, int q) {
        
        String response = "";
        
        // Validación de stock
        if (!pCon.stockValidation(producto, q)) {
            response = "No hay suficiente stock para registrar el pedido.";
            return response;
        }
        
        // Cálculo de impuestos
        int cantidad = q;
        ArrayList<Double> price = pCon.calcTaxes(producto, cantidad);
        
        // Registro del Cliente
        pCon.registrarCliente(name);
        
        // Registro del pedido
        Pedido p = new Pedido(name, producto, q);
        response += pCon.register(p);
        
        // Factura
        String factura = pCon.generateTicket(p, price);
        response += factura;
        
        return response;    
    }
    
    public String obtenerPedidos() {
        return pCon.obtenerPedidos();
    }
    
    public void mostrarListaProductos() {
        
        pCon.mostrarArrayListProductosToString();
    }
    
    public Producto devolverProductoDeLista(int i) {
        
        return pCon.devolverProductoDeLista(i);
    }
    
}
