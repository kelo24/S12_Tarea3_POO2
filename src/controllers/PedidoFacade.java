package controllers;

import java.util.ArrayList;

import controllers.PedidoController;
import java.util.concurrent.CountDownLatch;
import models.Pedido;
import models.Producto;


public class PedidoFacade {
    
    PedidoController pCon;
    
    
    public PedidoFacade() {
        this.pCon = new PedidoController();
    }
    
    public void registrarPedido(String name, Producto producto, int q) {
        
        // Latch para coordinar los pasos
        CountDownLatch pedidoRegistrado = new CountDownLatch(1);
        CountDownLatch facturaGenerada = new CountDownLatch(1);
        
        
        String response = "";
        
        // Validación de stock
        if (!pCon.stockValidation(producto, q)) {
            response = "No hay suficiente stock para registrar el pedido.";
            System.out.println(response);
        }
        
        // Cálculo de impuestos
        int cantidad = q;
        ArrayList<Double> price = pCon.calcTaxes(producto, cantidad);
        
        // Registro del Cliente
        pCon.registrarCliente(name);
        
        // Registro del pedido
        // Hilo 1: registrarPedido
        Pedido p = new Pedido(name, producto, q);
        
        Thread hiloRegistrar = new Thread(() -> {
            try {
                pCon.register(p);
            } finally {
                // avisar que terminó el paso 1
                pedidoRegistrado.countDown();
            }
        });
        
        // Factura
        // Hilo 2: generateTicket (espera a que termine registrarPedido)
        Thread hiloTicket = new Thread(() -> {
            try {
                // espera a que el hilo 1 termine
                pedidoRegistrado.await();
                pCon.generateTicket(p, price);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            } finally {
                // avisar que terminó el paso 2
                facturaGenerada.countDown();
            }
        });
        
        
        // Hilo 3: notifyObservers (espera a que termine generateTicket)
        Thread hiloNotify = new Thread(() -> {
            try {
                // espera a que el hilo 2 termine
                facturaGenerada.await();
                (new FacturaService()).notifyObservers(p); //notificar
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });
        
        // arrancar los 3 hilos
        hiloRegistrar.start();
        hiloTicket.start();
        hiloNotify.start();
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
