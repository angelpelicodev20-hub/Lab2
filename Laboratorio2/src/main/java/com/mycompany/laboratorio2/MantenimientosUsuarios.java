/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.mycompany.laboratorio2;

/**
 *
 * @author Angel Sotoy
 */
public class MantenimientosUsuarios extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(MantenimientosUsuarios.class.getName());

    /**
     * Creates new form MantenimientosUsuarios
     */
    public MantenimientosUsuarios() {
        initComponents();
        setLocationRelativeTo(null);
        setSize(700, 450);
        cargarTabla();
        
        getContentPane().setBackground(new java.awt.Color(236, 240, 245));
        jButton1.setBackground(new java.awt.Color(40, 167, 69));
        jButton1.setForeground(java.awt.Color.WHITE);
        jButton1.setOpaque(true);
        jButton1.setBorderPainted(false);

        jButton2.setBackground(new java.awt.Color(255, 140, 0));
        jButton2.setForeground(java.awt.Color.WHITE);
        jButton2.setOpaque(true);
        jButton2.setBorderPainted(false);

        jButton3.setBackground(new java.awt.Color(0, 123, 255));
        jButton3.setForeground(java.awt.Color.WHITE);
        jButton3.setOpaque(true);
        jButton3.setBorderPainted(false);

        jButton4.setBackground(new java.awt.Color(255, 193, 7));
        jButton4.setForeground(java.awt.Color.BLACK);
        jButton4.setOpaque(true);
        jButton4.setBorderPainted(false);

        jButton5.setBackground(new java.awt.Color(102, 204, 0));
        jButton5.setForeground(java.awt.Color.WHITE);
        jButton5.setOpaque(true);
        jButton5.setBorderPainted(false);

        jButton6.setBackground(new java.awt.Color(108, 117, 125));
        jButton6.setForeground(java.awt.Color.WHITE);
        jButton6.setOpaque(true);
        jButton6.setBorderPainted(false);

        jButton7.setBackground(new java.awt.Color(220, 53, 69));
        jButton7.setForeground(java.awt.Color.WHITE);
        jButton7.setOpaque(true);
        jButton7.setBorderPainted(false);

        jButton1.addActionListener(evt -> {
            CrearUsuario ventana = new CrearUsuario();
            ventana.setVisible(true);
        });

        jButton3.addActionListener(evt -> {
            int fila = jTable1.getSelectedRow();
            if (fila == -1) {
                javax.swing.JOptionPane.showMessageDialog(this, "Selecciona un usuario primero.");
                return;
            }
            EditarUsuario ventana = new EditarUsuario(Login.usuarios.get(fila), fila);
            ventana.setVisible(true);
        });

        jButton2.addActionListener(evt -> {
            int fila = jTable1.getSelectedRow();
            if (fila == -1) {
                javax.swing.JOptionPane.showMessageDialog(this, "Selecciona un usuario primero.");
                return;
            }
            ReiniciarContraseña ventana = new ReiniciarContraseña(Login.usuarios.get(fila));
            ventana.setVisible(true);
        });

        jButton4.addActionListener(evt -> {
            int fila = jTable1.getSelectedRow();
            if (fila == -1) {
                javax.swing.JOptionPane.showMessageDialog(this, "Selecciona un usuario primero.");
                return;
            }
            Usuarios u = Login.usuarios.get(fila);
            if (u.getEstado().equals("Activo")) {
                u.setEstado("Inactivo");
            } else {
                u.setEstado("Activo");
            }
            UsuariosDB.ActualizarUsuario(u, u.getNombreUsuario());

            Login.usuarios.clear();
            Login.usuarios.addAll(UsuariosDB.obtenerUsuarios());

            cargarTabla();

        });

        jButton5.addActionListener(evt -> {
            int fila = jTable1.getSelectedRow();
            if (fila == -1) {
                javax.swing.JOptionPane.showMessageDialog(this, "Selecciona un usuario primero.");
                return;
            }
            Usuarios u = Login.usuarios.get(fila);

            if (!u.getEstado().equals("Inactivo")) {
                javax.swing.JOptionPane.showMessageDialog(this, "El usuario ya está activo.");
                return;
            }

            u.setEstado("Activo");
            UsuariosDB.ActualizarUsuario(u, u.getNombreUsuario());
            Login.usuarios.clear();
            Login.usuarios.addAll(UsuariosDB.obtenerUsuarios());
            cargarTabla();
            javax.swing.JOptionPane.showMessageDialog(this, "Usuario activado correctamente.");
        });

        jButton6.addActionListener(evt -> {
            this.dispose();
        });
        
        jButton7.addActionListener(evt -> {
            int fila = jTable1.getSelectedRow();
            if (fila == -1) {
                javax.swing.JOptionPane.showMessageDialog(this, "Selecciona un usuario primero.");
                return;
            }

            // Confirmación antes de eliminar
            int confirmar = javax.swing.JOptionPane.showConfirmDialog(
                    this,
                    "¿Estás seguro de eliminar este usuario?",
                    "Eliminar Usuario",
                    javax.swing.JOptionPane.YES_NO_OPTION
            );

            if (confirmar == javax.swing.JOptionPane.YES_OPTION) {
                Usuarios u = Login.usuarios.get(fila);
                UsuariosDB.EliminarUsuario(u.getNombreUsuario());
                Login.usuarios.clear();
                Login.usuarios.addAll(UsuariosDB.obtenerUsuarios());
                cargarTabla();
                javax.swing.JOptionPane.showMessageDialog(this, "Usuario eliminado correctamente.");
            }
        });
    }

    public void cargarTabla() {
        String[] columnas = {"Name", "User", "Email", "Type", "State"};
        javax.swing.table.DefaultTableModel modelo = new javax.swing.table.DefaultTableModel(columnas, 0);
        for (Usuarios u : Login.usuarios) {
            modelo.addRow(new Object[]{
                u.getNombre(),
                u.getNombreUsuario(),
                u.getCorreo(),
                u.getTipo(),
                u.getEstado()
            });
        }
        jTable1.setModel(modelo);
    }
    
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jComboBox1 = new javax.swing.JComboBox<>();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTextArea1 = new javax.swing.JTextArea();
        jLabel1 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jButton4 = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();
        jButton6 = new javax.swing.JButton();
        jButton7 = new javax.swing.JButton();

        jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jTextArea1.setColumns(20);
        jTextArea1.setRows(5);
        jScrollPane2.setViewportView(jTextArea1);

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("User Maintenance");

        jButton1.setText("New User");

        jButton2.setText("Reset Password");

        jButton3.setText("Edit Users");

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane1.setViewportView(jTable1);

        jButton4.setText("Deactivate User");
        jButton4.addActionListener(this::jButton4ActionPerformed);

        jButton5.setText("Activate User");

        jButton6.setText(" Return to list");

        jButton7.setText("Delete User");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 579, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(114, 114, 114)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(jButton3, javax.swing.GroupLayout.DEFAULT_SIZE, 112, Short.MAX_VALUE)
                                    .addComponent(jButton1, javax.swing.GroupLayout.DEFAULT_SIZE, 112, Short.MAX_VALUE)
                                    .addComponent(jButton5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                .addGap(79, 79, 79)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(jButton2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jButton4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jButton7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                            .addGroup(layout.createSequentialGroup()
                                .addGap(206, 206, 206)
                                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 169, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
            .addGroup(layout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addComponent(jButton6)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 124, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jButton1)
                    .addComponent(jButton2))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton3)
                    .addComponent(jButton4))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton5)
                    .addComponent(jButton7))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jButton6)
                .addContainerGap(13, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton4ActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new MantenimientosUsuarios().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JButton jButton6;
    private javax.swing.JButton jButton7;
    private javax.swing.JComboBox<String> jComboBox1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable jTable1;
    private javax.swing.JTextArea jTextArea1;
    // End of variables declaration//GEN-END:variables
}
