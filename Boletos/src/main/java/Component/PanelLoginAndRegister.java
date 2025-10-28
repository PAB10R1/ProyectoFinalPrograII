/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package Component;

import Handler.Button;
import Handler.MyPasswordField;
import Handler.MyTextField;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.File;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import net.miginfocom.swing.MigLayout;

public class PanelLoginAndRegister extends javax.swing.JPanel {

    private LoginListener loginListener;
    private RegisterListener registerListener;
    
    public PanelLoginAndRegister() {
        initComponents();
        initRegister();
        initLogin();
        login.setVisible(false);
        register.setVisible(true);
    }

    // Interfaces para comunicación
    public interface LoginListener {
        void onLoginSuccess(String usuario, String password);
    }
    
    public interface RegisterListener {
        void onRegisterSuccess(String usuario, String password);
    }
    
    // Setters para los listeners
    public void setLoginListener(LoginListener listener) {
        this.loginListener = listener;
    }
    
    public void setRegisterListener(RegisterListener listener) {
        this.registerListener = listener;
    }
    
    
    private void initRegister() {
    register.setLayout(new MigLayout("wrap", "push[center]push", "push[]25[]10[]10[]25[]push"));
    JLabel label = new JLabel("Accede al panel de control");
    label.setFont(new Font("sansserif", 1, 30));
    label.setForeground(new Color(41, 123, 230));
    register.add(label);
    
    // Cargar todas las imágenes primero
    ImageIcon userIcon = cargarImagenSegura("/Img/user.png");
    ImageIcon passIcon = cargarImagenSegura("/Img/pass.png");
    
    MyTextField txtUser = new MyTextField();
    txtUser.setPrefixIcon(userIcon);
    txtUser.setHint("Username");
    register.add(txtUser, "w 60%");
    
    MyPasswordField txtPass = new MyPasswordField();
    txtPass.setPrefixIcon(passIcon);
    txtPass.setHint("Password");
    register.add(txtPass, "w 60%");
    
    Button cmd = new Button();
    cmd.setBackground(new Color(39, 135, 245));
    cmd.setForeground(new Color(250, 250, 250));
    cmd.setText("ACCEDER");
    register.add(cmd, "w 40%, h 40");
    
    // Agregar acción al botón de registro (admin)
        cmd.addActionListener(e -> {
            String usuario = txtUser.getText();
            String password = new String(txtPass.getPassword());
            
            if (registerListener != null) {
                registerListener.onRegisterSuccess(usuario, password);
            }
        });
}

    
    
private ImageIcon cargarImagenSegura(String rutaRelativa) {
    try {
        System.out.println("Intentando cargar: " + rutaRelativa);
        
        
        java.net.URL imgURL = getClass().getResource(rutaRelativa);
        if (imgURL != null) {
            System.out.println("Imagen encontrada en resources: " + rutaRelativa);
            return new ImageIcon(imgURL);
        } else {
            
            String rutaAbsoluta = "src/main/resources" + rutaRelativa;
            File archivo = new File(rutaAbsoluta);
            if (archivo.exists()) {
                System.out.println("Imagen encontrada en filesystem: " + rutaAbsoluta);
                return new ImageIcon(rutaAbsoluta);
            } else {
                System.out.println("No se encontró la imagen: " + rutaRelativa);
                System.out.println("Buscando en: " + new File(".").getAbsolutePath());
                return crearIconoPlaceholder();
            }
        }
    } catch (Exception e) {
        System.out.println("Error cargando " + rutaRelativa + ": " + e.getMessage());
        return crearIconoPlaceholder();
    }
}

// Crear un icono placeholder si no se encuentra la imagen
private ImageIcon crearIconoPlaceholder() {
    try {
        BufferedImage img = new BufferedImage(20, 20, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2d = img.createGraphics();
        g2d.setColor(Color.GRAY);
        g2d.fillRect(0, 0, 20, 20);
        g2d.setColor(Color.WHITE);
        g2d.drawRect(0, 0, 19, 19);
        g2d.dispose();
        return new ImageIcon(img);
    } catch (Exception e) {
        return null; // Si falla el placeholder, retorna null
    }
}
    
    private void initLogin() {
    login.setLayout(new MigLayout("wrap", "push[center]push", "push[]25[]10[]10[]25[]push"));
    JLabel label = new JLabel("¡Bienvenido, vendedor!");
    label.setFont(new Font("sansserif", 1, 30));
    label.setForeground(new Color(41, 123, 230));
    login.add(label);
    
    MyTextField txtUser = new MyTextField();
    txtUser.setPrefixIcon(cargarImagenSegura("/Img/user.png")); 
    txtUser.setHint("Username");
    login.add(txtUser, "w 60%");
    
    MyPasswordField txtPass = new MyPasswordField();
    txtPass.setPrefixIcon(cargarImagenSegura("/Img/pass.png")); 
    txtPass.setHint("Password");
    login.add(txtPass, "w 60%");
    
    Button cmd = new Button();
    cmd.setBackground(new Color(39, 135, 245));
    cmd.setForeground(new Color(250, 250, 250));
    cmd.setText("INICIAR SESION");
    login.add(cmd, "w 40%, h 40");
    
    // Agregar action listener que envíe los 3 campos
    cmd.addActionListener(e -> {
        String usuario = txtUser.getText();
        String password = new String(txtPass.getPassword());
        
        if (loginListener != null) {
            loginListener.onLoginSuccess(usuario, password);
        }
    });
}

    public void showRegister(boolean show) {
        if (show) {
            register.setVisible(true);
            login.setVisible(false);
        } else {
            register.setVisible(false);
            login.setVisible(true);
        }
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLayeredPane2 = new javax.swing.JLayeredPane();
        login = new javax.swing.JPanel();
        register = new javax.swing.JPanel();

        jLayeredPane2.setLayout(new java.awt.CardLayout());

        setLayout(new java.awt.CardLayout());

        login.setBackground(new java.awt.Color(255, 255, 255));

        javax.swing.GroupLayout loginLayout = new javax.swing.GroupLayout(login);
        login.setLayout(loginLayout);
        loginLayout.setHorizontalGroup(
            loginLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );
        loginLayout.setVerticalGroup(
            loginLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 300, Short.MAX_VALUE)
        );

        add(login, "card3");

        register.setBackground(new java.awt.Color(255, 255, 255));

        javax.swing.GroupLayout registerLayout = new javax.swing.GroupLayout(register);
        register.setLayout(registerLayout);
        registerLayout.setHorizontalGroup(
            registerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );
        registerLayout.setVerticalGroup(
            registerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 300, Short.MAX_VALUE)
        );

        add(register, "card2");
    }// </editor-fold>//GEN-END:initComponents
                
   
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLayeredPane jLayeredPane2;
    private javax.swing.JPanel login;
    private javax.swing.JPanel register;
    // End of variables declaration//GEN-END:variables
}
