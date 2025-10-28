
package AdminOptions;

import Models.UsuarioModel;
import Services.UsuarioService;
import com.mycompany.boletos.*;
import conexion.CreateConection;
import java.awt.Image;
import java.io.InputStream;
import java.sql.Connection;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.view.JasperViewer;

public class UsuarioA extends javax.swing.JFrame {
    private DefaultTableModel modeloTabla;
    private DefaultTableModel modeloTablaDetalle;
    private UsuarioService service = new UsuarioService();
    private List<UsuarioModel> listaPartidos;

    public UsuarioA() {
        initComponents();
        cmbRol.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Todos", "user", "admin" }));
        poneImagenes();
        tabla();
        limpiar();
        System.out.println("El id del usuario es: "+Constante.id_Usuario);
    }
    
    private ImageIcon imagen;
    private Icon icono; 


    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel2 = new javax.swing.JPanel();
        jPanel1 = new javax.swing.JPanel();
        lblSalir = new javax.swing.JLabel();
        lblVenta = new javax.swing.JLabel();
        lblBoleto = new javax.swing.JLabel();
        lblUsuario = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        lblLocalidad = new javax.swing.JLabel();
        lblPartido = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        txtName = new javax.swing.JPanel();
        lblUser = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        txtUsuario = new javax.swing.JTextField();
        jSeparator1 = new javax.swing.JSeparator();
        jLabel14 = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        cmbRol = new javax.swing.JComboBox<>();
        jLabel18 = new javax.swing.JLabel();
        jLabel19 = new javax.swing.JLabel();
        txtPassword = new javax.swing.JTextField();
        jSeparator7 = new javax.swing.JSeparator();
        btnCrear = new javax.swing.JButton();
        btnActualizar = new javax.swing.JButton();
        btnBorrar = new javax.swing.JButton();
        txtNombre = new javax.swing.JTextField();
        jSeparator9 = new javax.swing.JSeparator();
        btnImprimir = new javax.swing.JButton();
        LbmF = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        jScrollPane3 = new javax.swing.JScrollPane();
        tablaUsuarios = new javax.swing.JTable();
        LbmF2 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBackground(new java.awt.Color(66, 122, 161));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblSalir.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblSalirMouseClicked(evt);
            }
        });
        jPanel1.add(lblSalir, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 600, 50, 50));

        lblVenta.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblVentaMouseClicked(evt);
            }
        });
        jPanel1.add(lblVenta, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 430, 50, 50));

        lblBoleto.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblBoletoMouseClicked(evt);
            }
        });
        jPanel1.add(lblBoleto, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 340, 50, 50));

        lblUsuario.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblUsuarioMouseClicked(evt);
            }
        });
        jPanel1.add(lblUsuario, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 70, 70));

        jLabel3.setForeground(new java.awt.Color(235, 242, 250));
        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel3.setText("Salir");
        jPanel1.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 650, 50, 30));

        lblLocalidad.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblLocalidadMouseClicked(evt);
            }
        });
        jPanel1.add(lblLocalidad, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 240, 50, 60));

        lblPartido.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblPartidoMouseClicked(evt);
            }
        });
        jPanel1.add(lblPartido, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 150, 50, 50));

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

        jPanel2.add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 90, 750));

        jPanel3.setBackground(new java.awt.Color(208, 235, 248));
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        txtName.setBackground(new java.awt.Color(235, 242, 250));
        txtName.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                txtNameMouseEntered(evt);
            }
        });
        txtName.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblUser.setFont(new java.awt.Font("Roboto", 0, 48)); // NOI18N
        txtName.add(lblUser, new org.netbeans.lib.awtextra.AbsoluteConstraints(18, 16, 94, 81));

        jLabel9.setFont(new java.awt.Font("Imprint MT Shadow", 1, 48)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(66, 122, 161));
        jLabel9.setText("Usuarios");
        txtName.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 20, -1, -1));

        jLabel10.setFont(new java.awt.Font("MS UI Gothic", 1, 24)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(66, 122, 161));
        jLabel10.setText("Equipos:");
        txtName.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 80, 90, -1));

        txtUsuario.setBackground(new java.awt.Color(235, 242, 250));
        txtUsuario.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtUsuario.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        txtUsuario.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                txtUsuarioMousePressed(evt);
            }
        });
        txtUsuario.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtUsuarioActionPerformed(evt);
            }
        });
        txtName.add(txtUsuario, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 130, 312, 34));

        jSeparator1.setBackground(new java.awt.Color(0, 0, 0));
        jSeparator1.setForeground(new java.awt.Color(0, 0, 0));
        txtName.add(jSeparator1, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 170, 312, 10));

        jLabel14.setFont(new java.awt.Font("MS UI Gothic", 1, 24)); // NOI18N
        jLabel14.setForeground(new java.awt.Color(66, 122, 161));
        jLabel14.setText("Rol:");
        txtName.add(jLabel14, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 320, -1, -1));

        jLabel15.setFont(new java.awt.Font("MS UI Gothic", 1, 24)); // NOI18N
        jLabel15.setForeground(new java.awt.Color(66, 122, 161));
        jLabel15.setText("Nombre:");
        txtName.add(jLabel15, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 260, -1, -1));

        cmbRol.setBackground(new java.awt.Color(235, 242, 250));
        cmbRol.setFont(new java.awt.Font("Roboto", 0, 14)); // NOI18N
        cmbRol.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "user", "admin" }));
        txtName.add(cmbRol, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 310, 310, 41));

        jLabel18.setFont(new java.awt.Font("MS UI Gothic", 1, 24)); // NOI18N
        jLabel18.setForeground(new java.awt.Color(66, 122, 161));
        jLabel18.setText("Usuario:");
        txtName.add(jLabel18, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 140, 115, -1));

        jLabel19.setFont(new java.awt.Font("MS UI Gothic", 1, 24)); // NOI18N
        jLabel19.setForeground(new java.awt.Color(66, 122, 161));
        jLabel19.setText("Contraseña:");
        txtName.add(jLabel19, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 200, -1, -1));

        txtPassword.setBackground(new java.awt.Color(235, 242, 250));
        txtPassword.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtPassword.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        txtPassword.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                txtPasswordMousePressed(evt);
            }
        });
        txtPassword.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtPasswordActionPerformed(evt);
            }
        });
        txtName.add(txtPassword, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 190, 312, 34));

        jSeparator7.setBackground(new java.awt.Color(0, 0, 0));
        jSeparator7.setForeground(new java.awt.Color(0, 0, 0));
        txtName.add(jSeparator7, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 230, 312, 10));

        btnCrear.setBackground(new java.awt.Color(103, 148, 54));
        btnCrear.setFont(new java.awt.Font("Roboto", 1, 18)); // NOI18N
        btnCrear.setForeground(new java.awt.Color(255, 255, 255));
        btnCrear.setText("CREAR");
        btnCrear.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCrearActionPerformed(evt);
            }
        });
        txtName.add(btnCrear, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 390, 101, 41));

        btnActualizar.setBackground(new java.awt.Color(5, 102, 141));
        btnActualizar.setFont(new java.awt.Font("Roboto", 1, 18)); // NOI18N
        btnActualizar.setForeground(new java.awt.Color(255, 255, 255));
        btnActualizar.setText("ACTUALIZAR");
        btnActualizar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnActualizarActionPerformed(evt);
            }
        });
        txtName.add(btnActualizar, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 390, 150, 40));

        btnBorrar.setBackground(new java.awt.Color(5, 102, 141));
        btnBorrar.setFont(new java.awt.Font("Roboto", 1, 18)); // NOI18N
        btnBorrar.setForeground(new java.awt.Color(255, 255, 255));
        btnBorrar.setText("BORRAR");
        btnBorrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBorrarActionPerformed(evt);
            }
        });
        txtName.add(btnBorrar, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 390, 110, 40));

        txtNombre.setBackground(new java.awt.Color(235, 242, 250));
        txtNombre.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtNombre.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        txtNombre.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                txtNombreMousePressed(evt);
            }
        });
        txtNombre.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtNombreActionPerformed(evt);
            }
        });
        txtName.add(txtNombre, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 250, 312, 34));

        jSeparator9.setBackground(new java.awt.Color(0, 0, 0));
        jSeparator9.setForeground(new java.awt.Color(0, 0, 0));
        txtName.add(jSeparator9, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 290, 312, 10));

        btnImprimir.setBackground(new java.awt.Color(65, 118, 7));
        btnImprimir.setFont(new java.awt.Font("Roboto", 1, 18)); // NOI18N
        btnImprimir.setForeground(new java.awt.Color(255, 255, 255));
        btnImprimir.setText("REPORTE");
        btnImprimir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnImprimirActionPerformed(evt);
            }
        });
        txtName.add(btnImprimir, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 470, 130, 40));
        txtName.add(LbmF, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 340, 510, 410));

        jPanel3.add(txtName, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 500, 750));

        jPanel4.setBackground(new java.awt.Color(235, 242, 250));
        jPanel4.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        tablaUsuarios.setBackground(new java.awt.Color(230, 243, 249));
        tablaUsuarios.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "Id", "Nombre", "Grado", "Encargado", "Telefono", "DPI / CUI"
            }
        ));
        tablaUsuarios.setRowHeight(30);
        jScrollPane3.setViewportView(tablaUsuarios);

        jPanel4.add(jScrollPane3, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 640, 730));
        jPanel4.add(LbmF2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 760, 750));

        jPanel3.add(jPanel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 0, 660, 750));

        jPanel2.add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 0, -1, -1));

        getContentPane().add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1250, 750));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtUsuarioMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txtUsuarioMousePressed

    }//GEN-LAST:event_txtUsuarioMousePressed

    private void txtUsuarioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtUsuarioActionPerformed

    }//GEN-LAST:event_txtUsuarioActionPerformed

    private void txtNameMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txtNameMouseEntered

    }//GEN-LAST:event_txtNameMouseEntered

    private void btnActualizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualizarActionPerformed
int fila = tablaUsuarios.getSelectedRow();
if (fila == -1) {
    JOptionPane.showMessageDialog(this, "Debe seleccionar un usuario de la tabla.");
    return;
}

try {
    int idUsuario = (int) tablaUsuarios.getValueAt(fila, 0); // columna 0 = ID
    UsuarioModel actual = service.getUsuarioById(idUsuario);

    if (actual == null) {
        JOptionPane.showMessageDialog(this, "Usuario no encontrado con ID: " + idUsuario);
        return;
    }

    // Solo actualizar campos que tengan valor en el JTextField
    String usuarioTxt = txtUsuario.getText().trim();
    if (!usuarioTxt.isEmpty()) {
        actual.setUsername(usuarioTxt);
    }

    String nombreTxt = txtNombre.getText().trim();
    if (!nombreTxt.isEmpty()) {
        if (!nombreTxt.matches("[a-zA-Z ]+")) {
            JOptionPane.showMessageDialog(null, "El nombre solo puede contener letras");
            return;
        }
        actual.setNombre(nombreTxt);
    }

    // Actualizar contraseña solo si hay texto
    String passwordTxt = new String(txtPassword.getText()).trim();
    if (!passwordTxt.isEmpty()) {
        actual.setPassword(passwordTxt);
    }

    if (cmbRol.getSelectedItem() != null) {
        String rol = (String) cmbRol.getSelectedItem();
        actual.setRol(rol);
    }

    UsuarioModel actualizado = service.updateUsuario(idUsuario, actual);

    JOptionPane.showMessageDialog(this, "Usuario actualizado correctamente");

} catch (NumberFormatException e) {
    JOptionPane.showMessageDialog(this, "Los valores numéricos deben ser válidos.");
} catch (Exception e) {
    JOptionPane.showMessageDialog(this, "Error al actualizar usuario: " + e.getMessage());
    e.printStackTrace();
}

// Refrescar tabla y limpiar campos
tabla();
limpiar();
    }//GEN-LAST:event_btnActualizarActionPerformed

    private void btnCrearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCrearActionPerformed
        if (txtUsuario.getText().isEmpty() || txtPassword.getText().isEmpty() || txtNombre.getText().isEmpty() || cmbRol.getSelectedIndex()==-1) {

            JOptionPane.showMessageDialog(this, "Todos los campos deben ser rellenados");
            return;

        } else if (!txtNombre.getText().matches("[a-zA-Z ]+")) {
            JOptionPane.showMessageDialog(this, "El campo nombre solo pueden contener letras");
            return;
        }
        
        
        UsuarioModel usuario = new UsuarioModel();
        usuario.setUsername(txtUsuario.getText().trim());
        usuario.setPassword(txtPassword.getText().trim());
        usuario.setNombre(txtNombre.getText().trim());
        usuario.setRol((String) cmbRol.getSelectedItem());
        
        try {  
            UsuarioModel usuarioCreado = service.createUsuario(usuario);

        JOptionPane.showMessageDialog(this, "Usuario creado exitosamente: ");

        } catch (Exception e) { 
            JOptionPane.showMessageDialog(this, "Error al crear usuario: " + e.getMessage());
             e.printStackTrace();
        }
        
        tabla(); //para actualizar despues de ccrearla xd
        limpiar();
    }//GEN-LAST:event_btnCrearActionPerformed

    private void btnBorrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBorrarActionPerformed
int fila = tablaUsuarios.getSelectedRow();
if (fila == -1) {
    JOptionPane.showMessageDialog(this, "Debe seleccionar un usuario de la tabla.");
    return;
}

try {
    int idUsuario = (int) tablaUsuarios.getValueAt(fila, 0);
    UsuarioModel actual = service.getUsuarioById(idUsuario);

    if (actual == null) {
        JOptionPane.showMessageDialog(this, "Usuario no encontrado con ID: " + idUsuario);
        return;
    }
    
    actual.setEstado(false);

    UsuarioModel actualizado = service.updateUsuario(idUsuario, actual);

    JOptionPane.showMessageDialog(this, "Usuario eliminado correctamente");

} catch (Exception e) {
    JOptionPane.showMessageDialog(this, "Error al eliminar el usuario: " + e.getMessage());
    e.printStackTrace();
}

// Refrescar tabla y limpiar campos
tabla();
limpiar();
    }//GEN-LAST:event_btnBorrarActionPerformed

    private void txtPasswordMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txtPasswordMousePressed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtPasswordMousePressed

    private void txtPasswordActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtPasswordActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtPasswordActionPerformed

    private void txtNombreMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txtNombreMousePressed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtNombreMousePressed

    private void txtNombreActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtNombreActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtNombreActionPerformed

    private void btnImprimirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnImprimirActionPerformed
 try {
               String rolSeleccionado = (String) cmbRol.getSelectedItem();

               if (rolSeleccionado == null) {
                   JOptionPane.showMessageDialog(this, "Por favor seleccione un filtro");
                   return;
               }

               // Determinar qué reporte cargar según la selección
               String archivoReporte;
               switch (rolSeleccionado) {
                   case "Todos":
                       archivoReporte = "/Reportes/UsuariosTodos.jrxml";
                       break;
                   case "user":
                       archivoReporte = "/Reportes/UsuariosUser.jrxml";
                       break;
                   case "admin":
                       archivoReporte = "/Reportes/UsuariosAdmin.jrxml";
                       break;
                   default:
                       JOptionPane.showMessageDialog(this, "Filtro no válido");
                       return;
               }

               CreateConection cn = new CreateConection();
               Connection cnn = cn.getConnection();

               // Cargar el reporte específico
               InputStream reportStream = getClass().getResourceAsStream(archivoReporte);

               if (reportStream == null) {
                   JOptionPane.showMessageDialog(this, "No se encontró el archivo del reporte: " + archivoReporte);
                   return;
               }

               // Compilar y mostrar el reporte (sin parámetros)
               JasperReport jr = JasperCompileManager.compileReport(reportStream);
               JasperPrint jp = JasperFillManager.fillReport(jr, null, cnn);
               JasperViewer.viewReport(jp, false);

           } catch (Exception ex) {
               JOptionPane.showMessageDialog(this, "Error cargando reporte: " + ex.getMessage());
               ex.printStackTrace();
           }
    }//GEN-LAST:event_btnImprimirActionPerformed

    private void lblPartidoMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblPartidoMouseClicked
            new PartidoA().setVisible(true);
            this.dispose();
    }//GEN-LAST:event_lblPartidoMouseClicked

    private void lblLocalidadMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblLocalidadMouseClicked
            new LocalidadA().setVisible(true);
            this.dispose();
    }//GEN-LAST:event_lblLocalidadMouseClicked

    private void lblBoletoMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblBoletoMouseClicked
            new InventarioA().setVisible(true);
            this.dispose();
    }//GEN-LAST:event_lblBoletoMouseClicked

    private void lblVentaMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblVentaMouseClicked
            new VentaA().setVisible(true);
            this.dispose();
    }//GEN-LAST:event_lblVentaMouseClicked

    private void lblUsuarioMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblUsuarioMouseClicked
            new UsuarioA().setVisible(true);
            this.dispose();
    }//GEN-LAST:event_lblUsuarioMouseClicked

    private void lblSalirMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblSalirMouseClicked
            new LogIn().setVisible(true);
            this.dispose();
    }//GEN-LAST:event_lblSalirMouseClicked

    public static void main(String args[]) {

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new UsuarioA().setVisible(true);
            }
        });
    }
    
    public void tabla(){
        modeloTabla = new DefaultTableModel(new String []{"Id", "Usuario", "Nombre", "Rol"}, 0); //solo lo del modelo
        tablaUsuarios.setModel(modeloTabla);     
    
        try {
            modeloTabla.setRowCount(0);
            List<UsuarioModel> lista = service.getUsuario();
            for(UsuarioModel c: lista){
                if(c.isEstado()==true){
                                    modeloTabla.addRow(new Object []{c.getId_usuario(), c.getUsername(), c.getNombre(), c.getRol()});
                }
            }
                tablaUsuarios.getColumnModel().getColumn(0).setPreferredWidth(1);
        } catch (Exception ex){
            JOptionPane.showMessageDialog(this, "error cargando clientes "+ex.getMessage());
            System.out.println(ex.getMessage());
        }         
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

private void poneImagenes() {
    this.setLocationRelativeTo(this);


    this.Imagen(this.lblUsuario, "/Img/Inicio.png");
    this.Imagen(this.lblPartido, "/Img/P.png");
    this.Imagen(this.lblLocalidad, "/Img/L.png");
    this.Imagen(this.lblBoleto, "/Img/B.png");
    this.Imagen(this.lblVenta, "/Img/V.png");
    this.Imagen(this.lblSalir, "/Img/CS.png");
    this.Imagen(this.LbmF2, "/Img/Difu3.png");
    this.Imagen(this.LbmF, "/Img/Difu.png");

    setIconImage(new ImageIcon(getClass().getResource("/Img/logo.png")).getImage());
}
    

    
    public void limpiar(){
        txtUsuario.setText("");
        txtPassword.setText("");
        txtNombre.setText("");
        cmbRol.setSelectedIndex(-1);
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel LbmF;
    private javax.swing.JLabel LbmF2;
    private javax.swing.JButton btnActualizar;
    private javax.swing.JButton btnBorrar;
    private javax.swing.JButton btnCrear;
    private javax.swing.JButton btnImprimir;
    private javax.swing.JComboBox<String> cmbRol;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSeparator jSeparator7;
    private javax.swing.JSeparator jSeparator9;
    private javax.swing.JLabel lblBoleto;
    private javax.swing.JLabel lblLocalidad;
    private javax.swing.JLabel lblPartido;
    private javax.swing.JLabel lblSalir;
    private javax.swing.JLabel lblUser;
    private javax.swing.JLabel lblUsuario;
    private javax.swing.JLabel lblVenta;
    private javax.swing.JTable tablaUsuarios;
    private javax.swing.JPanel txtName;
    private javax.swing.JTextField txtNombre;
    private javax.swing.JTextField txtPassword;
    private javax.swing.JTextField txtUsuario;
    // End of variables declaration//GEN-END:variables
}
