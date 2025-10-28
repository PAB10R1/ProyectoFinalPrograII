
package AdminOptions;

import Models.InventarioModel;
import Services.InventarioService;
import Models.PartidoModel;
import Services.PartidoService;
import Models.LocalidadModel;
import Services.LocalidadService;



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

public class InventarioA extends javax.swing.JFrame {
    private DefaultTableModel modeloTabla;
    private DefaultTableModel modeloTablaBoletos;
    private DefaultTableModel modeloTablaDetalle;
    private PartidoService Partidoservice = new PartidoService();
    private List<PartidoModel> listaPartidos;
    private InventarioService Inventarioservice = new InventarioService();
    private List<InventarioModel> listaInventario;
    private LocalidadService Localidadservice = new LocalidadService();
    private List<LocalidadModel> listaLocalidades;
    
    int idPartido;
    
    public InventarioA() {
        initComponents();
        poneImagenes();
        tabla();
        limpiar();
        cargarLocalidades();
    }
    
    private ImageIcon imagen;
    private Icon icono; 


    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel2 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        txtName = new javax.swing.JPanel();
        lblUser = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        txtCantidad = new javax.swing.JTextField();
        jSeparator1 = new javax.swing.JSeparator();
        jLabel18 = new javax.swing.JLabel();
        btnCrear = new javax.swing.JButton();
        btnActualizar = new javax.swing.JButton();
        jLabel14 = new javax.swing.JLabel();
        cmbLocalidad = new javax.swing.JComboBox<>();
        btnImprimir = new javax.swing.JButton();
        LbmF = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        jScrollPane3 = new javax.swing.JScrollPane();
        tablaBoletos = new javax.swing.JTable();
        jScrollPane4 = new javax.swing.JScrollPane();
        tablaPartidos = new javax.swing.JTable();
        cmbMes = new javax.swing.JComboBox<>();
        cmbYear = new javax.swing.JComboBox<>();
        btnBuscar = new javax.swing.JButton();
        btnBuscar1 = new javax.swing.JButton();
        LbmF2 = new javax.swing.JLabel();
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

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel3.setBackground(new java.awt.Color(208, 235, 248));
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        txtName.setBackground(new java.awt.Color(255, 255, 255));
        txtName.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                txtNameMouseEntered(evt);
            }
        });
        txtName.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblUser.setFont(new java.awt.Font("Roboto", 0, 48)); // NOI18N
        txtName.add(lblUser, new org.netbeans.lib.awtextra.AbsoluteConstraints(18, 16, 94, 81));

        jLabel9.setFont(new java.awt.Font("Imprint MT Shadow", 1, 48)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(5, 102, 141));
        jLabel9.setText("Inventario");
        txtName.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 10, -1, -1));

        txtCantidad.setBackground(new java.awt.Color(235, 242, 250));
        txtCantidad.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtCantidad.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        txtCantidad.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                txtCantidadMousePressed(evt);
            }
        });
        txtCantidad.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtCantidadActionPerformed(evt);
            }
        });
        txtName.add(txtCantidad, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 100, 138, 34));

        jSeparator1.setBackground(new java.awt.Color(0, 0, 0));
        jSeparator1.setForeground(new java.awt.Color(0, 0, 0));
        txtName.add(jSeparator1, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 140, 138, 10));

        jLabel18.setFont(new java.awt.Font("MS UI Gothic", 1, 24)); // NOI18N
        jLabel18.setForeground(new java.awt.Color(66, 122, 161));
        jLabel18.setText("Cantidad:");
        txtName.add(jLabel18, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 100, 115, -1));

        btnCrear.setBackground(new java.awt.Color(103, 148, 54));
        btnCrear.setFont(new java.awt.Font("Roboto", 1, 18)); // NOI18N
        btnCrear.setForeground(new java.awt.Color(255, 255, 255));
        btnCrear.setText("CREAR");
        btnCrear.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCrearActionPerformed(evt);
            }
        });
        txtName.add(btnCrear, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 240, 110, 41));

        btnActualizar.setBackground(new java.awt.Color(165, 190, 0));
        btnActualizar.setFont(new java.awt.Font("Roboto", 1, 18)); // NOI18N
        btnActualizar.setForeground(new java.awt.Color(255, 255, 255));
        btnActualizar.setText("ACTUALIZAR");
        btnActualizar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnActualizarActionPerformed(evt);
            }
        });
        txtName.add(btnActualizar, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 240, 150, 40));

        jLabel14.setFont(new java.awt.Font("MS UI Gothic", 1, 24)); // NOI18N
        jLabel14.setForeground(new java.awt.Color(66, 122, 161));
        jLabel14.setText("Localidad:");
        txtName.add(jLabel14, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 170, -1, -1));

        cmbLocalidad.setFont(new java.awt.Font("Roboto", 0, 14)); // NOI18N
        cmbLocalidad.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "user", "admin" }));
        txtName.add(cmbLocalidad, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 170, 140, 41));

        btnImprimir.setBackground(new java.awt.Color(65, 118, 7));
        btnImprimir.setFont(new java.awt.Font("Roboto", 1, 18)); // NOI18N
        btnImprimir.setForeground(new java.awt.Color(255, 255, 255));
        btnImprimir.setText("REPORTE");
        btnImprimir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnImprimirActionPerformed(evt);
            }
        });
        txtName.add(btnImprimir, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 290, 130, 40));
        txtName.add(LbmF, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 400, 750));

        jPanel3.add(txtName, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 400, 750));

        jPanel4.setBackground(new java.awt.Color(235, 242, 250));
        jPanel4.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        tablaBoletos.setBackground(new java.awt.Color(230, 243, 249));
        tablaBoletos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null},
                {null},
                {null},
                {null},
                {null},
                {null},
                {null},
                {null},
                {null},
                {null},
                {null},
                {null},
                {null},
                {null},
                {null},
                {null},
                {null},
                {null},
                {null},
                {null},
                {null},
                {null},
                {null},
                {null},
                {null},
                {null},
                {null},
                {null},
                {null},
                {null},
                {null},
                {null},
                {null},
                {null},
                {null},
                {null},
                {null},
                {null},
                {null},
                {null},
                {null},
                {null},
                {null},
                {null},
                {null},
                {null},
                {null},
                {null},
                {null},
                {null},
                {null},
                {null},
                {null},
                {null},
                {null},
                {null},
                {null},
                {null},
                {null},
                {null},
                {null},
                {null},
                {null},
                {null},
                {null},
                {null},
                {null},
                {null},
                {null},
                {null},
                {null},
                {null},
                {null},
                {null},
                {null},
                {null},
                {null},
                {null},
                {null},
                {null},
                {null},
                {null},
                {null},
                {null},
                {null},
                {null},
                {null},
                {null},
                {null},
                {null},
                {null},
                {null},
                {null},
                {null},
                {null},
                {null},
                {null},
                {null},
                {null},
                {null}
            },
            new String [] {
                "Informacion"
            }
        ));
        tablaBoletos.setRowHeight(30);
        jScrollPane3.setViewportView(tablaBoletos);

        jPanel4.add(jScrollPane3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 450, 750, 200));

        tablaPartidos.setBackground(new java.awt.Color(230, 243, 249));
        tablaPartidos.setModel(new javax.swing.table.DefaultTableModel(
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
        tablaPartidos.setRowHeight(30);
        tablaPartidos.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tablaPartidosMouseClicked(evt);
            }
        });
        jScrollPane4.setViewportView(tablaPartidos);
        if (tablaPartidos.getColumnModel().getColumnCount() > 0) {
            tablaPartidos.getColumnModel().getColumn(1).setResizable(false);
            tablaPartidos.getColumnModel().getColumn(1).setHeaderValue("Nombre");
            tablaPartidos.getColumnModel().getColumn(2).setResizable(false);
            tablaPartidos.getColumnModel().getColumn(2).setHeaderValue("Grado");
            tablaPartidos.getColumnModel().getColumn(3).setHeaderValue("Encargado");
            tablaPartidos.getColumnModel().getColumn(4).setHeaderValue("Telefono");
            tablaPartidos.getColumnModel().getColumn(5).setResizable(false);
            tablaPartidos.getColumnModel().getColumn(5).setHeaderValue("DPI / CUI");
        }

        jPanel4.add(jScrollPane4, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 130, 750, 290));

        cmbMes.setFont(new java.awt.Font("Roboto", 0, 14)); // NOI18N
        cmbMes.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Enero", "Febrero", "Marzo", "Abril", "Mayo", "Junio", "Julio", "Agosto", "Septiembre", "Octubre", "Noviembre", "Diciembre" }));
        jPanel4.add(cmbMes, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 50, 116, 41));

        cmbYear.setFont(new java.awt.Font("Roboto", 0, 14)); // NOI18N
        cmbYear.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "2025", "2026", "2027", "2028", "2029", "2030", "2031", "2032", "2033", "2034", "2035" }));
        jPanel4.add(cmbYear, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 50, 116, 41));

        btnBuscar.setBackground(new java.awt.Color(51, 102, 0));
        btnBuscar.setFont(new java.awt.Font("Roboto", 1, 18)); // NOI18N
        btnBuscar.setForeground(new java.awt.Color(255, 255, 255));
        btnBuscar.setText("BUSCAR");
        btnBuscar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscarActionPerformed(evt);
            }
        });
        jPanel4.add(btnBuscar, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 50, 130, 40));

        btnBuscar1.setBackground(new java.awt.Color(51, 102, 0));
        btnBuscar1.setFont(new java.awt.Font("Roboto", 1, 18)); // NOI18N
        btnBuscar1.setForeground(new java.awt.Color(255, 255, 255));
        btnBuscar1.setText("Todos");
        btnBuscar1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscar1ActionPerformed(evt);
            }
        });
        jPanel4.add(btnBuscar1, new org.netbeans.lib.awtextra.AbsoluteConstraints(640, 50, 91, 40));
        jPanel4.add(LbmF2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 760, 750));

        jPanel3.add(jPanel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 0, 760, 750));

        jPanel2.add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 0, -1, -1));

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

        getContentPane().add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1250, 750));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtCantidadMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txtCantidadMousePressed

    }//GEN-LAST:event_txtCantidadMousePressed

    private void txtCantidadActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtCantidadActionPerformed

    }//GEN-LAST:event_txtCantidadActionPerformed

    private void txtNameMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txtNameMouseEntered

    }//GEN-LAST:event_txtNameMouseEntered

    private void btnActualizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualizarActionPerformed
int fila = tablaBoletos.getSelectedRow();
if (fila == -1) {
    JOptionPane.showMessageDialog(this, "Debe seleccionar un inventario de la tabla.");
    return;
}

// Validación de campos
if (txtCantidad.getText().isEmpty() || cmbLocalidad.getSelectedIndex() == -1) {
    JOptionPane.showMessageDialog(this, "Todos los campos deben ser rellenados");
    return;
} else if (!txtCantidad.getText().matches("\\d+")) {
    JOptionPane.showMessageDialog(this, "La cantidad debe contener solo números enteros positivos");
    return;
}

// Obtener ID del inventario seleccionado
int idInventario = (int) tablaBoletos.getValueAt(fila, 0);

// Obtener la localidad seleccionada en el comboBox
String nombreSeleccionado = (String) cmbLocalidad.getSelectedItem();
LocalidadModel localidadSeleccionada = null;

// Buscar la localidad correspondiente
for (LocalidadModel p : listaLocalidades) {
    if (p.getNombre().equals(nombreSeleccionado)) {
        localidadSeleccionada = p;
        break;
    }
}

// Validar que se haya encontrado
if (localidadSeleccionada == null) {
    JOptionPane.showMessageDialog(this, "Localidad no encontrada");
    return;
}
Integer idLocalidad = localidadSeleccionada.getId_localidad();

// Parsear cantidad
int cantidad = Integer.parseInt(txtCantidad.getText().trim());

// Crear objeto InventarioModel con los nuevos valores
InventarioModel inventario = new InventarioModel();
inventario.setCantidad_total(cantidad);
inventario.setCantidad_disponible(cantidad);
inventario.setId_localidad(idLocalidad);
inventario.setId_partido(idPartido);
inventario.setId_inventario(idInventario);

// Actualizar inventario usando el servicio
try {
    InventarioModel inventarioActualizado = Inventarioservice.updateInventario(idInventario, inventario);
    JOptionPane.showMessageDialog(this, "Inventario actualizado exitosamente");
} catch (Exception e) {
    JOptionPane.showMessageDialog(this, "Error al actualizar inventario: " + e.getMessage());
    e.printStackTrace();
}

// Actualizar tablas y limpiar campos
tabla();
tablaBoletos(idPartido);
limpiar();
    }//GEN-LAST:event_btnActualizarActionPerformed

    private void btnCrearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCrearActionPerformed
        int fila = tablaPartidos.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Debe seleccionar un partido de la tabla.");
            return;
        }
        
        if (txtCantidad.getText().isEmpty()||cmbLocalidad.getSelectedIndex()==-1) {

            JOptionPane.showMessageDialog(this, "Todos los campos deben ser rellenados");
            return;

        } else if (!txtCantidad.getText().matches("\\d+")) {
            JOptionPane.showMessageDialog(this, "La cantidad debe contener solo números enteros positivos");
            return;
        }
        
            String nombreSeleccionado = (String) cmbLocalidad.getSelectedItem();
            LocalidadModel LocalidadSeleccionada = null;

            // Buscar el proveedor correspondiente
            for (LocalidadModel p : listaLocalidades) {
                if (p.getNombre().equals(nombreSeleccionado)) {
                    LocalidadSeleccionada = p;
                    break;
                }
            }

            // Validar que se haya encontrado
            if (LocalidadSeleccionada == null) {
                JOptionPane.showMessageDialog(this, "Producto no encontrado");
                return;
            }
            Integer idLocalidad = LocalidadSeleccionada.getId_localidad();
        
        int cantidad = Integer.parseInt(txtCantidad.getText().trim());
        int idPartido = (int) tablaPartidos.getValueAt(fila, 0);

        
        InventarioModel inventario = new InventarioModel();        
        inventario.setCantidad_total(cantidad);
        inventario.setCantidad_disponible(cantidad);
        inventario.setId_localidad(idLocalidad);
        inventario.setId_partido(idPartido);

        
        
        try {  
            InventarioModel inventarioCreado = Inventarioservice.createInventario(inventario);

        JOptionPane.showMessageDialog(this, "Inventario creado exitosamente: ");

        } catch (Exception e) { 
            JOptionPane.showMessageDialog(this, "Error al crear inventario: " + e.getMessage());
             e.printStackTrace();
        }
        
        tabla(); //para actualizar despues de ccrearla xd
        tablaBoletos(idPartido);
        limpiar();
    }//GEN-LAST:event_btnCrearActionPerformed

    private void btnBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarActionPerformed
tablaFiltradaPorFecha();
    }//GEN-LAST:event_btnBuscarActionPerformed

    private void btnBuscar1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscar1ActionPerformed
        tabla();
    }//GEN-LAST:event_btnBuscar1ActionPerformed

    private void tablaPartidosMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tablaPartidosMouseClicked
        int fila = tablaPartidos.getSelectedRow(); // Obtiene la fila seleccionada
        if (fila != -1) {
            // Obtiene el ID de la primera columna (columna 0)
            idPartido = (int) tablaPartidos.getValueAt(fila, 0);

            // Llama a la función tablaBoletos y le pasa el ID
            tablaBoletos(idPartido);
        }
    }//GEN-LAST:event_tablaPartidosMouseClicked

    private void lblSalirMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblSalirMouseClicked
        new LogIn().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_lblSalirMouseClicked

    private void lblVentaMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblVentaMouseClicked
        new VentaA().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_lblVentaMouseClicked

    private void lblBoletoMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblBoletoMouseClicked
        new InventarioA().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_lblBoletoMouseClicked

    private void lblUsuarioMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblUsuarioMouseClicked
        new UsuarioA().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_lblUsuarioMouseClicked

    private void lblLocalidadMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblLocalidadMouseClicked
        new LocalidadA().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_lblLocalidadMouseClicked

    private void lblPartidoMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblPartidoMouseClicked
        new PartidoA().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_lblPartidoMouseClicked

    private void btnImprimirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnImprimirActionPerformed

        try {
                // Conexión
                CreateConection cn = new CreateConection();
                Connection cnn = cn.getConnection();

                // Cargar el reporte desde ruta relativa
                InputStream reportStream = getClass().getResourceAsStream("/Reportes/Inventario.jrxml");

                if (reportStream == null) {
                    JOptionPane.showMessageDialog(this, "No se encontró el archivo del reporte.");
                    return;
                }

                // Compilar y llenar el reporte
                JasperReport jr = JasperCompileManager.compileReport(reportStream);
                JasperPrint jp = JasperFillManager.fillReport(jr, null, cnn);

                // Mostrar el reporte
                JasperViewer.viewReport(jp, false);

                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(this, "Error cargando reporte: " + ex.getMessage());
                    ex.printStackTrace();
                }
    }//GEN-LAST:event_btnImprimirActionPerformed

    public static void main(String args[]) {

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new InventarioA().setVisible(true);
            }
        });
    }
    
public void tabla() {
    modeloTabla = new DefaultTableModel(new String[]{"Id", "Visitante", "Local", "Fecha"}, 0);
    tablaPartidos.setModel(modeloTabla);

    try {
        modeloTabla.setRowCount(0);
        List<PartidoModel> lista = Partidoservice.getPartido();
        SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy");

        for (PartidoModel c : lista) {
            String fechaFormateada = c.getFecha() != null ? formato.format(c.getFecha()) : "";
            modeloTabla.addRow(new Object[]{
                c.getId_partido(),
                c.getVisitante(),
                c.getLocal(),
                fechaFormateada
            });
        }

        tablaPartidos.getColumnModel().getColumn(0).setPreferredWidth(1);

    } catch (Exception ex) {
        JOptionPane.showMessageDialog(this, "Error cargando clientes " + ex.getMessage());
    }
}


public void tablaBoletos(int idPartido) {
    System.out.println("El id del partido es: " + idPartido);
    modeloTablaBoletos = new DefaultTableModel(
        new String[]{"id_Inv", "Localidad", "Precio", "Total", "Disponibles"}, 0
    );
    tablaBoletos.setModel(modeloTablaBoletos);

    try {
        modeloTablaBoletos.setRowCount(0);
        List<InventarioModel> listaInventario = Inventarioservice.getInventario();
        List<LocalidadModel> listaLocalidades = Localidadservice.getLocalidad();

        for (InventarioModel inv : listaInventario) {
            if (inv.getId_partido() == idPartido) {
                for (LocalidadModel loc : listaLocalidades) {
                    if (inv.getId_localidad() == loc.getId_localidad()) {
                        modeloTablaBoletos.addRow(new Object[]{
                            inv.getId_inventario(),
                            loc.getNombre(),
                            "Q " + loc.getPrecio(),
                            inv.getCantidad_total(),
                            inv.getCantidad_disponible()
                        });
                    }
                }
            }
        }

        tablaPartidos.getColumnModel().getColumn(0).setPreferredWidth(1);

    } catch (Exception ex) {
        JOptionPane.showMessageDialog(this, "Error cargando boletos: " + ex.getMessage());
    }
}


public void tablaFiltradaPorFecha() {
    SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy HH:mm");

    modeloTabla = new DefaultTableModel(
        new String[]{"Id", "Visitante", "Local", "Fecha", "Estadio", "Estado"}, 0
    );
    tablaPartidos.setModel(modeloTabla);

    try {
        modeloTabla.setRowCount(0);
        List<PartidoModel> lista = Partidoservice.getPartido();

        int mesSeleccionado = cmbMes.getSelectedIndex();
        int anoSeleccionado = Integer.parseInt((String) cmbYear.getSelectedItem());

        Calendar cal = Calendar.getInstance();
        for (PartidoModel p : lista) {
            if (p.getFecha() != null) {
                cal.setTime(p.getFecha());
                int mes = cal.get(Calendar.MONTH);
                int ano = cal.get(Calendar.YEAR);

                if (mes == mesSeleccionado && ano == anoSeleccionado) {
                    String fechaFormateada = formato.format(p.getFecha());
                    modeloTabla.addRow(new Object[]{
                        p.getId_partido(),
                        p.getVisitante(),
                        p.getLocal(),
                        fechaFormateada,
                        p.getEstadio(),
                        p.getEstado()
                    });
                }
            }
        }

        tablaPartidos.getColumnModel().getColumn(0).setPreferredWidth(1);

    } catch (Exception ex) {
        JOptionPane.showMessageDialog(this, "Error cargando partidos: " + ex.getMessage());
        ex.printStackTrace();
    }
} 
    
    public void cargarLocalidades() {
        try {
            listaLocalidades = Localidadservice.getLocalidad(); // esta onda es una lsita que llamo desde el service

            cmbLocalidad.removeAllItems();
            for (LocalidadModel p : listaLocalidades) {
                cmbLocalidad.addItem(p.getNombre());
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                "Error al cargar localidades: " + e.getMessage());
            e.printStackTrace();
        }
    }  
        
private void Imagen(JLabel lbl, String ruta) {
    // Carga la imagen desde el classpath/JAR
    java.net.URL imgURL = getClass().getResource(ruta);
    if (imgURL != null) {
        this.imagen = new ImageIcon(imgURL);
        this.icono = new ImageIcon(
                this.imagen.getImage().getScaledInstance(
                        lbl.getWidth(),
                        lbl.getHeight(),
                        Image.SCALE_SMOOTH // mejor calidad que SCALE_DEFAULT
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
    this.Imagen(this.LbmF, "/Img/Difu.png");
    this.Imagen(this.LbmF2, "/Img/Difu3.png");


    setIconImage(new ImageIcon(getClass().getResource("/Img/logo.png")).getImage());
}

    
    public void limpiar(){
        txtCantidad.setText("");
        cmbLocalidad.setSelectedIndex(-1);
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel LbmF;
    private javax.swing.JLabel LbmF2;
    private javax.swing.JButton btnActualizar;
    private javax.swing.JButton btnBuscar;
    private javax.swing.JButton btnBuscar1;
    private javax.swing.JButton btnCrear;
    private javax.swing.JButton btnImprimir;
    private javax.swing.JComboBox<String> cmbLocalidad;
    private javax.swing.JComboBox<String> cmbMes;
    private javax.swing.JComboBox<String> cmbYear;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel18;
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
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JLabel lblBoleto;
    private javax.swing.JLabel lblLocalidad;
    private javax.swing.JLabel lblPartido;
    private javax.swing.JLabel lblSalir;
    private javax.swing.JLabel lblUser;
    private javax.swing.JLabel lblUsuario;
    private javax.swing.JLabel lblVenta;
    private javax.swing.JTable tablaBoletos;
    private javax.swing.JTable tablaPartidos;
    private javax.swing.JTextField txtCantidad;
    private javax.swing.JPanel txtName;
    // End of variables declaration//GEN-END:variables
}
