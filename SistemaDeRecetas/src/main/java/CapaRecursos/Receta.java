/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package CapaRecursos;

/**
 *
 * @author Sofìa Isabel
 */
//Clase que representa una receta con nombre e ingredientes
public class Receta {
    private String nombre;
    private String ingredientes;
    
    //constructor que inicializa el nombre y los ingredientes
    public Receta(String nombre, String ingredientes){
    this.nombre = nombre;
    this.ingredientes = ingredientes;
    }
    //Metodo para obtener el nombre de la receta
    public String getNombre(){
     return nombre;
    }
    //Metodo para obtener los ingredientes de la receta
    public String getIngredientes(){
       return ingredientes;
    }
}