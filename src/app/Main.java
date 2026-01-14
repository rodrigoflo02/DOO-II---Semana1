package app;

import model.Pedido;
import model.PedidoComida;
import model.PedidoEncomienda;
import model.PedidoExpress;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       int sel = 0;

       Boolean ciclo1 = true;
       while(ciclo1){
           System.out.println("""
                Que tipo de pedido desea realizar?
                1) Comida
                2) Encomienda (peso debe ser maximo o inferior a 20 KG)
                3) Express (supermercados o farmacia)
                4) Salir
                """);
           String sel_str = sc.nextLine();
           try {
               sel = Integer.parseInt(sel_str);
           } catch (NumberFormatException e) {
               System.out.println("Formato de seleccion incorrecto...");
               continue;
           }
           switch (sel) {
               case 1:
                   Pedido pedido1 = new PedidoComida(1, "Avenida Antonio Varas 666", "Comida", "Aji Seco", true);
                   pedido1.asignarRepartidor();
                   pedido1.asignarRepartidor("Rodrigo Flores");
                   break;
               case 2:
                   Pedido pedido2 = new PedidoEncomienda(2, "Vickuña Mackenna 123", "Encomienda", 15);
                   pedido2.asignarRepartidor();
                   pedido2.asignarRepartidor("Juan Hernandez");
                   break;
               case 3:
                   Pedido pedido3 = new PedidoExpress(3,"Avenida Siempre Viva 123", "Express", 9);
                   pedido3.asignarRepartidor();
                   pedido3.asignarRepartidor("Benjamin Ramirez");
                   break;
               case 4:
                   System.out.println("El programa se cerrara en unos segundos");
                   ciclo1 = false;
                   break;
               default:
                   System.out.println("Favor seleccione una opcion valida...");
           }
       }
    }
}