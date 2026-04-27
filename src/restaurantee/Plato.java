/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package restaurantee;

/**
 *
 * @author cmarl
 */
public class Plato 
{
    private String nombre;
    private double precio;

    public Plato(String nombre, double precio) 
    {
        if (nombre == null || nombre.trim().isEmpty())
        {
            throw new IllegalArgumentException("El nombre del plato no debe estar vacío");
        }
        if (precio <= 0) 
        {
            throw new IllegalArgumentException("El precio debe ser mayor a 0");
        }
        this.nombre = nombre;
        this.precio = precio;
    }

    public String getNombre() 
    {
        return nombre;
    }

    public double getPrecio() 
    {
        return precio;
    }
}
