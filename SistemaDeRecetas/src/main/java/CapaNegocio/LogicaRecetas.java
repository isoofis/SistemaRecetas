/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package CapaNegocio;
import CapaDatos.DatosReceta;
import CapaRecursos.Receta;
import java.util.ArrayList;

/**
 *
 * @author Sofìa Isabel
 */
public class LogicaRecetas {
        //Metodo estático que registra al receta
      public static void registrarReceta (String nombre, String ingredientes){
        Receta rec = new Receta (nombre, ingredientes); //objeto
        DatosReceta.agregarReceta(rec);//Agrega al receta
    }
    
      //Metodo que devuelve la lista
       public static ArrayList<Receta> ListarReceta() {
        return DatosReceta.obtenerTodo();
    }
}
