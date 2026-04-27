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
public class GestorPedidos 
{
    private ArrayList<Pedido> pedidos;
    private int contador;

    public GestorPedidos()
    {
        pedidos = new ArrayList<>();
        contador = 1;
    }

    public void crearPedido()
    {
        pedidos.add(new Pedido(contador++));
    }

    public Pedido buscarPedido(int id) 
    {
        for (Pedido p : pedidos)
        {
            if (p.getId() == id) 
            {
                return p;
            }
        }
        return null;
    }

    public ArrayList<Pedido> getPedidos() 
    {
        return pedidos;
    }
}