/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.mycompany.laboratorio2;

/**
 *
 * @author Angel Sotoy
 */
public class DesbloquearUsuario extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(DesbloquearUsuario.class.getName());

    /**
     * Creates new form DesbloquearUsuario
     */
    private Usuarios usuarioEncontrado = null;

    public DesbloquearUsuario() {
        initComponents();
        
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setSize(450, 350);
        setResizable(false);
        
        getContentPane().setBackground(new java.awt.Color(236, 240, 245));
        jButton1.setBackground(new java.awt.Color(40, 167, 69)); 
        jButton1.setForeground(java.awt.Color.WHITE);
        jButton1.setOpaque(true);
        jButton1.setBorderPainted(false);
        jButton2.setBackground(new java.awt.Color(0, 123, 255)); 
        jButton2.setForeground(java.awt.Color.WHITE);
        jButton2.setOpaque(true);
        jButton2.setBorderPainted(false);

        // Deshabilita campos hasta verificar correo
        jTextField2.setEnabled(false);
        jTextField3.setEnabled(false);
        jPasswordField1.setEnabled(false);
        jPasswordField2.setEnabled(false);
        jButton1.setEnabled(false);

        jButton2.addActionListener(evt -> verificarCorreo());

        jButton1.addActionListener(evt -> guardarCambios());
        
        jToggleButton1.addActionListener(evt -> {
            if (jToggleButton1.isSelected()) {
                jPasswordField1.setEchoChar((char) 0);
                jToggleButton1.setText("🙈");
            } else {
                jPasswordField1.setEchoChar('•');
                jToggleButton1.setText("👁");
            }
        });

        jToggleButton2.addActionListener(evt -> {
            if (jToggleButton2.isSelected()) {
                jPasswordField2.setEchoChar((char) 0);
                jToggleButton2.setText("🙈");
            } else {
                jPasswordField2.setEchoChar('•');
                jToggleButton2.setText("👁");
            }
        });
    }

    private void verificarCorreo() {
        String correo = jTextField1.getText();

        if (correo.isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this, "Ingresa tu correo");
            return;
        }

        for (Usuarios u : Login.usuarios) {
            if (u.getCorreo().equals(correo)) {
                usuarioEncontrado = u;
                break;
            }
        }

        // Verifica si se encontró el usuario
        if (usuarioEncontrado == null) {
            javax.swing.JOptionPane.showMessageDialog(this, "Correo no encontrado.");
            return; // ← detiene aquí si no existe
        }

        jTextField2.setEnabled(true);
        jTextField3.setEnabled(true);
        jPasswordField1.setEnabled(true);
        jPasswordField2.setEnabled(true);
        jButton1.setEnabled(true);

        javax.swing.JOptionPane.showMessageDialog(this, "Correo verificado. Ahora puedes cambiar tus datos.");
    }

    private void guardarCambios() {

        if (usuarioEncontrado == null) {
            javax.swing.JOptionPane.showMessageDialog(this, "Primero debes verificar tu correo.");
            return;
        }
        String nuevoUsuario = jTextField2.getText();
        String confirmarUsuario = jTextField3.getText();
        String nuevaContrasena = new String(jPasswordField1.getPassword());
        String confirmarContrasena = new String(jPasswordField2.getPassword());

        if (nuevoUsuario.isEmpty() || confirmarUsuario.isEmpty()
                || nuevaContrasena.isEmpty() || confirmarContrasena.isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this, "Todos los campos son obligatorios.");
            return;
        }

        if (!nuevoUsuario.equals(confirmarUsuario)) {
            javax.swing.JOptionPane.showMessageDialog(this, "Los nombres de usuario no coinciden.");
            return;
        }

        if (nuevaContrasena.length() < 13) {
            javax.swing.JOptionPane.showMessageDialog(this, "La contraseña debe tener mínimo 13 caracteres.");
            return;
        }

        if (nuevaContrasena.equals(nuevaContrasena.toLowerCase())) {
            javax.swing.JOptionPane.showMessageDialog(this, "La contraseña debe tener al menos una mayúscula.");
            return;
        }

        if (!nuevaContrasena.matches(".*[!@#$%^&*()_+\\-=\\[\\]{}|;':\",./<>?].*")) {
            javax.swing.JOptionPane.showMessageDialog(this, "La contraseña debe tener al menos un signo especial.");
            return;
        }

        if (!nuevaContrasena.equals(confirmarContrasena)) {
            javax.swing.JOptionPane.showMessageDialog(this, "Las contraseñas no coinciden.");
            return;
        }

        String nombreOriginal = usuarioEncontrado.getNombreUsuario();

        usuarioEncontrado.setNombreUsuario(nuevoUsuario);
        usuarioEncontrado.setContrasena(nuevaContrasena);
        usuarioEncontrado.setEstado("Activo");

        UsuariosDB.ActualizarUsuario(usuarioEncontrado, nombreOriginal);
        UsuariosDB.ActualizarContrasena(nuevoUsuario, nuevaContrasena);

        Login.usuarios.clear();
        Login.usuarios.addAll(UsuariosDB.obtenerUsuarios());

        javax.swing.JOptionPane.showMessageDialog(this, "Usuario desbloqueado correctamente.");
        this.dispose();
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        jPasswordField1 = new javax.swing.JPasswordField();
        jPasswordField2 = new javax.swing.JPasswordField();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jTextField2 = new javax.swing.JTextField();
        jTextField3 = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jToggleButton1 = new javax.swing.JToggleButton();
        jToggleButton2 = new javax.swing.JToggleButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setText("Unblock User");

        jLabel2.setText("Email");

        jLabel3.setText("New Password");

        jLabel4.setText("Confirm Password");

        jLabel5.setText("New User");

        jLabel6.setText("Confirm User");

        jButton1.setText("Save");

        jButton2.setText("Verify");

        jToggleButton1.setText("👁");

        jToggleButton2.setText("👁");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(162, 162, 162)
                .addComponent(jLabel1)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(50, 50, 50)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jButton2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jButton1))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jLabel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(95, 95, 95)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jTextField3)
                            .addComponent(jTextField2)
                            .addComponent(jTextField1)
                            .addComponent(jPasswordField1)
                            .addComponent(jPasswordField2))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jToggleButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 55, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jToggleButton1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(63, 63, 63))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(43, 43, 43)
                .addComponent(jLabel1)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel2)
                    .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel5)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel4))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jTextField2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jTextField3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel6))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jPasswordField1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel3)
                            .addComponent(jToggleButton1))
                        .addGap(18, 18, 18)
                        .addComponent(jPasswordField2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(jToggleButton2)))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton1)
                    .addComponent(jButton2))
                .addGap(44, 44, 44))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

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
        java.awt.EventQueue.invokeLater(() -> new DesbloquearUsuario().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JPasswordField jPasswordField1;
    private javax.swing.JPasswordField jPasswordField2;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTextField jTextField2;
    private javax.swing.JTextField jTextField3;
    private javax.swing.JToggleButton jToggleButton1;
    private javax.swing.JToggleButton jToggleButton2;
    // End of variables declaration//GEN-END:variables
}
