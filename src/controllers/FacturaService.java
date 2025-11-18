package controllers;

import java.util.ArrayList;
import models.Observer;

import models.Pedido;


public class FacturaService {
    
    // observers
    static ArrayList<Observer> observerCollection = new ArrayList<>();
    
    public String registrarFactura(Pedido p, ArrayList<Double> price) {
        
        FacturaAdapter adapter = new FacturaAdapter();
        String response = adapter.registrarFactura(p, price);
        
        // avisar a los observers
        notifyObservers(p);
        
        return response;
    }
    
    
    // patron observer
    public void registerObserver(Observer observer) {
        observerCollection.add(observer);
    }
    
    public void notifyObservers(Pedido p) {
        
        for (Observer obs : observerCollection) {
            obs.update(p);
        }
    }
}
