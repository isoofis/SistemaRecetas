/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package CapaAplicacion;

/**
 *
 * @author Sofìa Isabel
 */
// Clase que representa la interfaz para gestionar recetas
public class frmGestordeRecetas extends javax.swing.JFrame {

    // Constructor que inicializa la interfaz
    public frmGestordeRecetas() {
        initComponents(); // Inicializa los componentes de la interfaz
        configurarEventos(); // Configura los eventos de los botones
    }

 
    // Método para configurar los eventos de los botones
    private void configurarEventos() {
       //Configura el botón de Registar para que guarde los datos
    btRegistrar.addActionListener(e -> {
        String nombre = txtNombre.getText();
        String ingredientes = txtIngredientes.getText();
        

        //los muestra
        CapaNegocio.LogicaRecetas.registrarReceta(nombre, ingredientes);
    });
    
    //Configura el botón Mostrar para que pueda mostar la lista en donde están  las recetas ya registradas
    btMostrar.addActionListener(e -> {
        java.util.ArrayList<CapaRecursos.Receta> lista = CapaNegocio.LogicaRecetas.ListarReceta();
        javax.swing.table.DefaultTableModel modelo = new javax.swing.table.DefaultTableModel();
        //Crea las columnas
        modelo.addColumn("Nombre");
        modelo.addColumn("Ingredientes");
        

        for (CapaRecursos.Receta m : lista) {
            modelo.addRow(new Object[]{m.getNombre(), m.getIngredientes()});
        }

        tablaRecetas.setModel(modelo);
    });

    //Configura el botón de Limpiar para reiniciar los campos y volver a escribir datos desde cero
    btEliminar.addActionListener(e -> {
        txtNombre.setText("");
        txtIngredientes.setText("");
        

        javax.swing.table.DefaultTableModel model = (javax.swing.table.DefaultTableModel) tablaRecetas.getModel();
        model.setRowCount(0);
    });
    
    //Programa el botón Menu para que devuelva a la página de menú
    btMenu.addActionListener(e -> {
            new frmMenu().setVisible(true);
            this.dispose();
        });
}
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        btMenu = new javax.swing.JButton();
        btEliminar = new javax.swing.JButton();
        btRegistrar = new javax.swing.JButton();
        btMostrar = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tablaRecetas = new javax.swing.JTable();
        txtNombre = new javax.swing.JTextField();
        txtIngredientes = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        btMenu.setText("Menu");

        btEliminar.setText("Eliminar");

        btRegistrar.setText("Registrar");

        btMostrar.setText("Mostrar");

        tablaRecetas.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(tablaRecetas);

        jLabel1.setText("Nombre");

        jLabel2.setText("Ingredientes");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btRegistrar)
                        .addGap(83, 83, 83)
                        .addComponent(btMostrar)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btEliminar)
                        .addGap(21, 21, 21))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btMenu)
                        .addGap(110, 110, 110)
                        .addComponent(jLabel1)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(33, 33, 33)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 371, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(143, 143, 143)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(txtNombre)
                            .addComponent(txtIngredientes, javax.swing.GroupLayout.DEFAULT_SIZE, 131, Short.MAX_VALUE)))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(186, 186, 186)
                        .addComponent(jLabel2)))
                .addGap(0, 49, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btMenu)
                    .addComponent(jLabel1))
                .addGap(42, 42, 42)
                .addComponent(txtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(29, 29, 29)
                .addComponent(jLabel2)
                .addGap(18, 18, 18)
                .addComponent(txtIngredientes, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 56, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 146, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btMostrar)
                    .addComponent(btEliminar)
                    .addComponent(btRegistrar))
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

  

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btEliminar;
    private javax.swing.JButton btMenu;
    private javax.swing.JButton btMostrar;
    private javax.swing.JButton btRegistrar;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tablaRecetas;
    private javax.swing.JTextField txtIngredientes;
    private javax.swing.JTextField txtNombre;
    // End of variables declaration//GEN-END:variables
}
