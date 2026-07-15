/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.sofiaisabel.sistemaderecetas;

import CapaAplicacion.frmMenu;
/**
 *
 * @author Sofìa Isabel
 */
public class SistemaDeRecetas {

     public static void main(String[] args) {
        
        java.awt.EventQueue.invokeLater(() -> {
        // Se utiliza para asegurar que la interfaz gráfica se cree y se actualice, evita errores

        new frmMenu().setVisible(true);
        // Aquí se crea una nueva instancia del formulario 'frmMenu' y se hace visible.
    });
    }
}
