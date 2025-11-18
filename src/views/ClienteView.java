
package views;

import controllers.PedidoFacade;

import java.util.Scanner;
import models.Producto;

/**
 *
 * @author kelvincitopkmz
 */
public class ClienteView {
    
    
    public void run() {
        
        PedidoFacade facade = new PedidoFacade();
        
        Scanner sc = new Scanner(System.in);
        
        int option;
        
        do {
            
            System.out.println("\n=== Menú ===");
            System.out.println("1. Registrar pedido");
            System.out.println("2. Obtener pedidos registrados");
            System.out.println("3. Salir");
            
            
            option = sc.nextInt();
            sc.nextLine();
            
            String response = "";
            
            switch (option) {
                case 1:
                    
                    // pregunta nombre
                    System.out.println("Nombre:");
                    String name = sc.nextLine();
                    
                    // elige producto de la lista existente
                    System.out.println("Elige un producto:");
                    facade.mostrarListaProductos();
                    Producto product = facade.devolverProductoDeLista(sc.nextInt() - 1);
                    
                    // ingresa cantidad
                    System.out.println("Cantidad:");
                    int q = sc.nextInt();
                    
                    
                    response = facade.registrarPedido(name, product, q);
                    
                    System.out.println(response);
                    
                    break;
                case 2:
                    
                    response = facade.obtenerPedidos();
                    System.out.println(response);
                    
                    break;
                case 3:
                    option = 0;
                    System.out.println("Sistema apagado.");
                    break;
                case 4:
                    // crear producto
                    
                    break;
                default:
                    System.out.println("Función no existente. Vuelve a intentarlo.");
                    break;
            }
            
            
        } while (option != 0);
        
    }
}
