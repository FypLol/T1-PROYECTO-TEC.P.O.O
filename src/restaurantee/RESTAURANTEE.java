/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package restaurantee;

import java.util.Scanner;

/**
 *
 * @author cmarl
 */
public class RESTAURANTEE 
{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        GestorPedidos gestor = new GestorPedidos();

        int opcion;

        do {
            System.out.println("\n--- MENÚ ---");
            System.out.println("1. Crear pedido");
            System.out.println("2. Agregar plato");
            System.out.println("3. Listar pedidos");
            System.out.println("4. Salir");
            System.out.print("Opción: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    gestor.crearPedido();
                    System.out.println("Pedido creado.");
                    break;

                case 2:
                    System.out.print("ID del pedido: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    Pedido pedido = gestor.buscarPedido(id);

                    if (pedido == null) {
                        System.out.println("Pedido no encontrado.");
                        break;
                    }

                    try {
                        System.out.print("Nombre del plato: ");
                        String nombre = sc.nextLine();

                        System.out.print("Precio: ");
                        double precio = sc.nextDouble();

                        System.out.print("Cantidad: ");
                        int cantidad = sc.nextInt();

                        Plato plato = new Plato(nombre, precio);
                        DetallePedido detalle = new DetallePedido(plato, cantidad);

                        pedido.agregarDetalle(detalle);
                        System.out.println("Plato agregado.");

                    } 
                    catch (Exception e) 
                    {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;

                case 3:
                    if (gestor.getPedidos().isEmpty()) 
                    {
                        System.out.println("No hay pedidos.");
                    } 
                    else 
                    {
                        for (Pedido p : gestor.getPedidos()) 
                        {
                            System.out.println(p);
                            System.out.println("-------------");
                        }
                    }
                    break;

                case 4:
                    System.out.println("Saliendo...");
                    break;

                default:
                    System.out.println("Opción inválida");
            }

        } while (opcion != 4);
    }
}