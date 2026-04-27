/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package restaurantee;

import java.util.ArrayList;

/**
 *
 * @author cmarl
 */
public class Pedido 
{
    private int id;
    private ArrayList<DetallePedido> detalles;

    public Pedido(int id) 
    {
        this.id = id;
        this.detalles = new ArrayList<>();
    }

    public int getId() 
    {
        return id;
    }

    public void agregarDetalle(DetallePedido detalle) 
    {
        detalles.add(detalle);
    }

    public double calcularTotal() 
    {
        if (detalles.isEmpty()) 
        {
            throw new IllegalStateException("Pedido vacío");
        }

        double total = 0;
        for (DetallePedido d : detalles) 
        {
            total += d.calcularSubtotal();
        }
        return total;
    }

    public String ToString() 
    {
        StringBuilder sb = new StringBuilder();
        sb.append("Pedido #").append(id).append("\n");

        for (DetallePedido d : detalles) 
        {
            sb.append(d).append("\n");
        }

        if (!detalles.isEmpty()) 
        {
            sb.append("Total: ").append(calcularTotal());
        }

        return sb.toString();
    }
}
