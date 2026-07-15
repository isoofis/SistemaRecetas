/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package CapaDatos;
import CapaRecursos.Receta;
import java.util.ArrayList;

/**
 *
 * @author Sofìa Isabel
 */
public class DatosReceta {
    //Importar la capa Recursos
public static final ArrayList<Receta> listaReceta = new ArrayList<>();//Crea la lista
    
    //metodo agregar
    public static void agregarReceta(Receta rec){
        listaReceta.add(rec);//Agrega la receta a la lista
    }
    
    //metodo para obtener
    public static ArrayList<Receta> obtenerTodo (){
        return listaReceta; //devuelve la lista
    }
}
