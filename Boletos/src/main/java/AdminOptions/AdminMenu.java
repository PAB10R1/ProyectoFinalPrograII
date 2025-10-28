
package AdminOptions;

import java.awt.Image;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import AdminOptions.*;

public class AdminMenu extends javax.swing.JFrame {


    public AdminMenu() {
        initComponents();
        this.setLocationRelativeTo(this);
        this.Imagen(this.lblfondo, "/Img/f.png");
        this.Imagen(this.LblC, "/Img/Inicio.png");
        this.Imagen(this.Lblimg, "/Img/J2.png");
        this.Imagen(this.LblC1, "/Img/P.png");
        this.Imagen(this.LblC2, "/Img/L.png");
        this.Imagen(this.LblC3, "/Img/B.png");
        this.Imagen(this.LblC4, "/Img/V.png");
        this.Imagen(this.LblC5, "/Img/CS.png");
        setIconImage(new ImageIcon(getClass().getResource("/Img/logo.png")).getImage());
    }

    private ImageIcon imagen;
    private Icon icono;


    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        LblC5 = new javax.swing.JLabel();
        LblC4 = new javax.swing.JLabel();
        LblC3 = new javax.swing.JLabel();
        LblC = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        LblC2 = new javax.swing.JLabel();
        LblC1 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        Lblimg = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        lblfondo = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBackground(new java.awt.Color(66, 122, 161));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        jPanel1.add(LblC5, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 600, 50, 50));
        jPanel1.add(LblC4, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 430, 50, 50));
        jPanel1.add(LblC3, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 340, 50, 50));

        LblC.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                LblCMouseClicked(evt);
            }
        });
        jPanel1.add(LblC, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 70, 70));

        jLabel3.setForeground(new java.awt.Color(235, 242, 250));
        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel3.setText("Salir");
        jPanel1.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 650, 50, 30));
        jPanel1.add(LblC2, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 240, 50, 60));

        LblC1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                LblC1MouseClicked(evt);
            }
        });
        jPanel1.add(LblC1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 150, 50, 50));

        jLabel4.setForeground(new java.awt.Color(235, 242, 250));
        jLabel4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel4.setText("Usuarios");
        jPanel1.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 80, 70, 30));

        jLabel5.setForeground(new java.awt.Color(235, 242, 250));
        jLabel5.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel5.setText("Partidos");
        jPanel1.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 200, 70, 30));

        jLabel6.setForeground(new java.awt.Color(235, 242, 250));
        jLabel6.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel6.setText("Localidades");
        jPanel1.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 296, 70, 30));

        jLabel7.setForeground(new java.awt.Color(235, 242, 250));
        jLabel7.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel7.setText("Boletos");
        jPanel1.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 390, 70, 30));

        jLabel8.setForeground(new java.awt.Color(235, 242, 250));
        jLabel8.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel8.setText("Ventas");
        jPanel1.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 480, 70, 30));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 90, 750));

        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        jPanel3.add(Lblimg, new org.netbeans.lib.awtextra.AbsoluteConstraints(660, 110, 510, 570));

        jLabel1.setFont(new java.awt.Font("Imprint MT Shadow", 1, 100)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(5, 102, 141));
        jLabel1.setText("Bienvenido");
        jPanel3.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 290, 540, 130));
        jPanel3.add(lblfondo, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1170, 750));

        getContentPane().add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 0, 1160, 750));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void LblC1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_LblC1MouseClicked
        new PartidoA().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_LblC1MouseClicked

    private void LblCMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_LblCMouseClicked
            new UsuarioA().setVisible(true);
            this.dispose();
    }//GEN-LAST:event_LblCMouseClicked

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
            java.util.logging.Logger.getLogger(AdminMenu.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(AdminMenu.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(AdminMenu.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(AdminMenu.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new AdminMenu().setVisible(true);
            }
        });
    }
    
    private void Imagen(JLabel lbl, String ruta) {
        java.net.URL imgURL = getClass().getResource(ruta);
        if (imgURL != null) {
            this.imagen = new ImageIcon(imgURL);
            this.icono = new ImageIcon(
                    this.imagen.getImage().getScaledInstance(
                            lbl.getWidth(),
                            lbl.getHeight(),
                            Image.SCALE_SMOOTH
                    )
            );
            lbl.setIcon(this.icono);
        } else {
            System.err.println("No se encontró la imagen: " + ruta);
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel LblC;
    private javax.swing.JLabel LblC1;
    private javax.swing.JLabel LblC2;
    private javax.swing.JLabel LblC3;
    private javax.swing.JLabel LblC4;
    private javax.swing.JLabel LblC5;
    private javax.swing.JLabel Lblimg;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JLabel lblfondo;
    // End of variables declaration//GEN-END:variables
}
