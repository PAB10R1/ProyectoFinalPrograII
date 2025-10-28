/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.mycompany.boletos;

import AdminOptions.AdminMenu;
import Component.PanelCover;
import Component.PanelLoginAndRegister;
import Models.UsuarioModel;
import UserOptions.VentaU;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.awt.Cursor;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;
import java.util.logging.Logger;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import javax.swing.Timer;
import net.miginfocom.swing.MigLayout;
import org.apache.hc.client5.http.classic.methods.HttpPost;
import org.apache.hc.client5.http.entity.EntityBuilder;
import org.apache.hc.client5.http.impl.classic.CloseableHttpClient;
import org.apache.hc.client5.http.impl.classic.HttpClients;
import org.apache.hc.core5.http.ClassicHttpResponse;
import org.apache.hc.core5.http.ContentType;
import org.apache.hc.core5.http.io.entity.EntityUtils;
import org.apache.hc.core5.http.io.entity.StringEntity;

public class LogIn extends javax.swing.JFrame {
    private PanelLoginAndRegister loginAndRegister;
    private static final String BASE_URL = "https://apiproyectoii.onrender.com/api/usuarios";
    private final DecimalFormat df = new DecimalFormat("##0.###", DecimalFormatSymbols.getInstance(Locale.US));
    private MigLayout layout;
    private PanelCover cover;
    private boolean isLogin = true;
    private final double addSize = 30;
    private final double coverSize = 40;
    private final double loginSize = 60;
    private Timer animator;
    private long startTime;
    private final int animationDuration = 800; // 800ms
   
    
    public LogIn() {
        initComponents();
        init();
        setupLoginRegisterListeners();
                        setIconImage(new ImageIcon(getClass().getResource("/Img/logo.png")).getImage());
    }

     private void init() {
        layout = new MigLayout("fill, insets 0");
        cover = new PanelCover();
        loginAndRegister = new PanelLoginAndRegister();
        
        setupLoginRegisterListeners();
        
        animator = new Timer(16, new ActionListener() { // 60 FPS
            @Override
            public void actionPerformed(ActionEvent e) {
                long currentTime = System.currentTimeMillis();
                long elapsed = currentTime - startTime;
                float fraction = Math.min(1.0f, (float) elapsed / animationDuration);
                
                updateAnimation(fraction);
                
                if (fraction >= 1.0f) {
                    animator.stop();
                    isLogin = !isLogin;
                }
            }
        });
        
        bgg.setLayout(layout);
        bgg.add(cover, "width " + coverSize + "%, pos " + (isLogin ? "1al" : "0al") + " 0 n 100%");
        bgg.add(loginAndRegister, "width " + loginSize + "%, pos " + (isLogin ? "0al" : "1al") + " 0 n 100%");
        loginAndRegister.showRegister(!isLogin);
        cover.login(isLogin);
        
        cover.addEvent(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent ae) {
                if (!animator.isRunning()) {
                    startTime = System.currentTimeMillis();
                    animator.start();
                }
            }
        });
    }
     
     private void setupLoginRegisterListeners() {
        // Configurar listener para el registro (admin)
        loginAndRegister.setRegisterListener(new PanelLoginAndRegister.RegisterListener() {
            @Override
            public void onRegisterSuccess(String usuario, String password) {
                // Mostrar loading
                setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
                
                
                if (validarAdmin(usuario, password)) {
                    abrirAdminMenu();
                } else {
                    JOptionPane.showMessageDialog(LogIn.this, 
                        "Credenciales de administrador incorrectas", 
                        "Error", JOptionPane.ERROR_MESSAGE);
                }
                
                // Restaurar cursor
                setCursor(Cursor.getDefaultCursor());
            }
        });
        
        // Configurar listener para el login (vendedor)
       loginAndRegister.setLoginListener(new PanelLoginAndRegister.LoginListener() {
        @Override
        public void onLoginSuccess(String usuario, String password) {
            setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
            
            if (validarUser(usuario, password)) {
                abrirVentaU();
            } else {
                JOptionPane.showMessageDialog(LogIn.this, 
                    "Credenciales de vendedor incorrectas", 
                    "Error", JOptionPane.ERROR_MESSAGE);
            }
            
            setCursor(Cursor.getDefaultCursor());
        }
    });
    }
    
    private boolean validarAdmin(String usuario, String password) {
        try {
            UsuarioModel usuarioModel = login(usuario, password);
            
            if (usuarioModel != null && "admin".equals(usuarioModel.getRol())) {
                return true;
            }
            
        } catch (Exception e) {
            Logger.getLogger(LogIn.class.getName()).log(java.util.logging.Level.SEVERE, "Error validando admin", e);
            JOptionPane.showMessageDialog(this, 
                "Error de conexión: " + e.getMessage(), 
                "Error", JOptionPane.ERROR_MESSAGE);
        }
        
        return false;
    }
    
    private boolean validarUser(String usuario, String password) {
        try {
            UsuarioModel usuarioModel = login(usuario, password);
            
            if (usuarioModel != null && "user".equals(usuarioModel.getRol())) {
                return true;
            }
            
        } catch (Exception e) {
            Logger.getLogger(LogIn.class.getName()).log(java.util.logging.Level.SEVERE, "Error validando vendedor", e);
            JOptionPane.showMessageDialog(this, 
                "Error de conexión: " + e.getMessage(), 
                "Error", JOptionPane.ERROR_MESSAGE);
        }
        
        return false;
    }

    // Método de login usando tu servicio REST
    public UsuarioModel login(String username, String password) throws Exception {
        try (CloseableHttpClient client = HttpClients.createDefault()) {
            HttpPost request = new HttpPost(BASE_URL + "/login");
            
            // CORREGIDO: Usar StringEntity en lugar de EntityBuilder
            String json = String.format("{\"username\": \"%s\", \"password\": \"%s\"}", username, password);
            StringEntity entity = new StringEntity(json, ContentType.APPLICATION_JSON);
            request.setEntity(entity);

            ClassicHttpResponse response = (ClassicHttpResponse) client.execute(request);

            int statusCode = response.getCode();
            if (statusCode != 200) {
                // Leer el mensaje de error si existe
                String errorMessage = EntityUtils.toString(response.getEntity());
                throw new Exception("Error en login: Código " + statusCode + " - " + errorMessage);
            }

            String responseBody = EntityUtils.toString(response.getEntity());
            ObjectMapper mapper = new ObjectMapper();
            var jsonNode = mapper.readTree(responseBody);
            var userNode = jsonNode.get("user");

            if (userNode == null || userNode.isNull()) {
                throw new Exception("Usuario o contraseña incorrectos.");
            }

            UsuarioModel usuario = mapper.treeToValue(userNode, UsuarioModel.class);
            Constante.id_Usuario = usuario.getId_usuario();
            return usuario;
        }
    }
    
    private void abrirAdminMenu() {
        // Abrir el AdminMenu y cerrar este frame
        SwingUtilities.invokeLater(() -> {
            AdminMenu adminMenu = new AdminMenu();
            adminMenu.setVisible(true);
            this.dispose(); // Cerrar el frame actual
        });
    }
    
    private void abrirVentaU() {
        SwingUtilities.invokeLater(() -> {
           VentaU ventaU = new VentaU();
           ventaU.setVisible(true);
           this.dispose();       
        });
    }    
    
    
    private void updateAnimation(float fraction) {
        double fractionCover;
        double fractionLogin;
        double size = coverSize;
        
        // Calcular el tamaño durante la animación
        if (fraction <= 0.5f) {
            size += fraction * addSize;
        } else {
            size += addSize - fraction * addSize;
        }
        
        // Determinar direcciones de la animación
        if (isLogin) {
            fractionCover = 1f - fraction;
            fractionLogin = fraction;
            if (fraction >= 0.5f) {
                cover.registerRight(fractionCover * 100);
            } else {
                cover.loginRight(fractionLogin * 100);
            }
        } else {
            fractionCover = fraction;
            fractionLogin = 1f - fraction;
            if (fraction <= 0.5f) {
                cover.registerLeft(fraction * 100);
            } else {
                cover.loginLeft((1f - fraction) * 100);
            }
        }
        
        // Cambiar entre login/register a la mitad de la animación
        if (fraction >= 0.5f) {
            loginAndRegister.showRegister(isLogin);
        }
        
        // Aplicar formato y actualizar constraints
        fractionCover = Double.valueOf(df.format(fractionCover));
        fractionLogin = Double.valueOf(df.format(fractionLogin));
        layout.setComponentConstraints(cover, "width " + size + "%, pos " + fractionCover + "al 0 n 100%");
        layout.setComponentConstraints(loginAndRegister, "width " + loginSize + "%, pos " + fractionLogin + "al 0 n 100%");
        bgg.revalidate();
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        bgg = new javax.swing.JLayeredPane();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setUndecorated(true);

        bgg.setBackground(new java.awt.Color(255, 255, 255));
        bgg.setOpaque(true);

        javax.swing.GroupLayout bggLayout = new javax.swing.GroupLayout(bgg);
        bgg.setLayout(bggLayout);
        bggLayout.setHorizontalGroup(
            bggLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 854, Short.MAX_VALUE)
        );
        bggLayout.setVerticalGroup(
            bggLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 520, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(bgg)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(bgg)
        );

        pack();
        setLocationRelativeTo(null);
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
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(LogIn.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(LogIn.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(LogIn.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(LogIn.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new LogIn().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLayeredPane bgg;
    // End of variables declaration//GEN-END:variables
}
