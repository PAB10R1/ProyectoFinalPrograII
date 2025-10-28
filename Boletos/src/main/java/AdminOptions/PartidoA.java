
package AdminOptions;

import Models.PartidoModel;
import Services.PartidoService;
import com.mycompany.boletos.*;
import conexion.CreateConection;
import java.awt.Image;
import java.io.InputStream;
import java.sql.Connection;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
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

public class PartidoA extends javax.swing.JFrame {
    private DefaultTableModel modeloTabla;
    private DefaultTableModel modeloTablaDetalle;
    private PartidoService service = new PartidoService();
    private List<PartidoModel> listaPartidos;

    public PartidoA() {
        initComponents();
        poneImagenes();
        tabla();
        limpiar();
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
        jLabel10 = new javax.swing.JLabel();
        txtVisitante = new javax.swing.JTextField();
        jSeparator1 = new javax.swing.JSeparator();
        jLabel14 = new javax.swing.JLabel();
        cmbFecha = new com.toedter.calendar.JDateChooser();
        jLabel15 = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();
        cmbEstado = new javax.swing.JComboBox<>();
        jLabel18 = new javax.swing.JLabel();
        jLabel19 = new javax.swing.JLabel();
        txtLocal = new javax.swing.JTextField();
        jSeparator7 = new javax.swing.JSeparator();
        txtEstadio = new javax.swing.JTextField();
        jSeparator8 = new javax.swing.JSeparator();
        btnCrear = new javax.swing.JButton();
        btnActualizar = new javax.swing.JButton();
        cmbYear1 = new javax.swing.JComboBox<>();
        btnImprimir = new javax.swing.JButton();
        LbmF = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        jScrollPane3 = new javax.swing.JScrollPane();
        tablaPartidos = new javax.swing.JTable();
        btnBuscar = new javax.swing.JButton();
        cmbMes = new javax.swing.JComboBox<>();
        cmbYear = new javax.swing.JComboBox<>();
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
        jLabel9.setText("Partido");
        txtName.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 20, -1, -1));

        jLabel10.setFont(new java.awt.Font("MS UI Gothic", 1, 24)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(66, 122, 161));
        jLabel10.setText("Equipos:");
        txtName.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 70, 90, -1));

        txtVisitante.setBackground(new java.awt.Color(235, 242, 250));
        txtVisitante.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtVisitante.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        txtVisitante.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                txtVisitanteMousePressed(evt);
            }
        });
        txtVisitante.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtVisitanteActionPerformed(evt);
            }
        });
        txtName.add(txtVisitante, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 120, 312, 34));

        jSeparator1.setBackground(new java.awt.Color(0, 0, 0));
        jSeparator1.setForeground(new java.awt.Color(0, 0, 0));
        txtName.add(jSeparator1, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 160, 312, 10));

        jLabel14.setFont(new java.awt.Font("MS UI Gothic", 1, 24)); // NOI18N
        jLabel14.setForeground(new java.awt.Color(66, 122, 161));
        jLabel14.setText("Estadio:");
        txtName.add(jLabel14, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 310, -1, -1));
        txtName.add(cmbFecha, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 240, 310, 38));

        jLabel15.setFont(new java.awt.Font("MS UI Gothic", 1, 24)); // NOI18N
        jLabel15.setForeground(new java.awt.Color(66, 122, 161));
        jLabel15.setText("Fecha:");
        txtName.add(jLabel15, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 250, 88, -1));

        jLabel16.setFont(new java.awt.Font("MS UI Gothic", 1, 24)); // NOI18N
        jLabel16.setForeground(new java.awt.Color(66, 122, 161));
        jLabel16.setText("Estado:");
        txtName.add(jLabel16, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 370, -1, -1));

        cmbEstado.setBackground(new java.awt.Color(235, 242, 250));
        cmbEstado.setFont(new java.awt.Font("Roboto", 0, 14)); // NOI18N
        cmbEstado.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Programado", "En curso", "Finalizado", "Cancelado" }));
        txtName.add(cmbEstado, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 360, 310, 41));

        jLabel18.setFont(new java.awt.Font("MS UI Gothic", 1, 24)); // NOI18N
        jLabel18.setForeground(new java.awt.Color(66, 122, 161));
        jLabel18.setText("Visitante:");
        txtName.add(jLabel18, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 130, 115, -1));

        jLabel19.setFont(new java.awt.Font("MS UI Gothic", 1, 24)); // NOI18N
        jLabel19.setForeground(new java.awt.Color(66, 122, 161));
        jLabel19.setText("Local:");
        txtName.add(jLabel19, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 190, 81, -1));

        txtLocal.setBackground(new java.awt.Color(235, 242, 250));
        txtLocal.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtLocal.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        txtLocal.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                txtLocalMousePressed(evt);
            }
        });
        txtLocal.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtLocalActionPerformed(evt);
            }
        });
        txtName.add(txtLocal, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 180, 312, 34));

        jSeparator7.setBackground(new java.awt.Color(0, 0, 0));
        jSeparator7.setForeground(new java.awt.Color(0, 0, 0));
        txtName.add(jSeparator7, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 220, 312, 10));

        txtEstadio.setBackground(new java.awt.Color(235, 242, 250));
        txtEstadio.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtEstadio.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        txtEstadio.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                txtEstadioMousePressed(evt);
            }
        });
        txtEstadio.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtEstadioActionPerformed(evt);
            }
        });
        txtName.add(txtEstadio, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 300, 312, 34));

        jSeparator8.setBackground(new java.awt.Color(0, 0, 0));
        jSeparator8.setForeground(new java.awt.Color(0, 0, 0));
        txtName.add(jSeparator8, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 340, 312, 10));

        btnCrear.setBackground(new java.awt.Color(103, 148, 54));
        btnCrear.setFont(new java.awt.Font("Roboto", 1, 18)); // NOI18N
        btnCrear.setForeground(new java.awt.Color(255, 255, 255));
        btnCrear.setText("CREAR");
        btnCrear.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCrearActionPerformed(evt);
            }
        });
        txtName.add(btnCrear, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 440, 110, 41));

        btnActualizar.setBackground(new java.awt.Color(165, 190, 0));
        btnActualizar.setFont(new java.awt.Font("Roboto", 1, 18)); // NOI18N
        btnActualizar.setForeground(new java.awt.Color(255, 255, 255));
        btnActualizar.setText("ACTUALIZAR");
        btnActualizar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnActualizarActionPerformed(evt);
            }
        });
        txtName.add(btnActualizar, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 440, 150, 40));

        cmbYear1.setBackground(new java.awt.Color(65, 118, 7));
        cmbYear1.setFont(new java.awt.Font("Roboto", 1, 18)); // NOI18N
        cmbYear1.setForeground(new java.awt.Color(255, 255, 255));
        cmbYear1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Todos", "En curso", "Finalizado", "Programado" }));
        cmbYear1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbYear1ActionPerformed(evt);
            }
        });
        txtName.add(cmbYear1, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 500, 116, 40));

        btnImprimir.setBackground(new java.awt.Color(65, 118, 7));
        btnImprimir.setFont(new java.awt.Font("Roboto", 1, 18)); // NOI18N
        btnImprimir.setForeground(new java.awt.Color(255, 255, 255));
        btnImprimir.setText("REPORTE");
        btnImprimir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnImprimirActionPerformed(evt);
            }
        });
        txtName.add(btnImprimir, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 500, 130, 40));
        txtName.add(LbmF, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 340, 510, 410));

        jPanel3.add(txtName, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 500, 750));

        jPanel4.setBackground(new java.awt.Color(235, 242, 250));
        jPanel4.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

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
        jScrollPane3.setViewportView(tablaPartidos);

        jPanel4.add(jScrollPane3, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 640, 470));

        btnBuscar.setBackground(new java.awt.Color(165, 190, 0));
        btnBuscar.setFont(new java.awt.Font("Roboto", 1, 18)); // NOI18N
        btnBuscar.setForeground(new java.awt.Color(255, 255, 255));
        btnBuscar.setText("BUSCAR");
        btnBuscar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscarActionPerformed(evt);
            }
        });
        jPanel4.add(btnBuscar, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 510, 140, 40));

        cmbMes.setFont(new java.awt.Font("Roboto", 0, 14)); // NOI18N
        cmbMes.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Enero", "Febrero", "Marzo", "Abril", "Mayo", "Junio", "Julio", "Agosto", "Septiembre", "Octubre", "Noviembre", "Diciembre" }));
        jPanel4.add(cmbMes, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 510, 116, 41));

        cmbYear.setFont(new java.awt.Font("Roboto", 0, 14)); // NOI18N
        cmbYear.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "2025", "2026", "2027", "2028", "2029", "2030", "2031", "2032", "2033", "2034", "2035" }));
        jPanel4.add(cmbYear, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 510, 116, 41));

        btnBuscar1.setBackground(new java.awt.Color(103, 148, 54));
        btnBuscar1.setFont(new java.awt.Font("Roboto", 1, 18)); // NOI18N
        btnBuscar1.setForeground(new java.awt.Color(255, 255, 255));
        btnBuscar1.setText("Todos");
        btnBuscar1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscar1ActionPerformed(evt);
            }
        });
        jPanel4.add(btnBuscar1, new org.netbeans.lib.awtextra.AbsoluteConstraints(550, 510, 91, 40));
        jPanel4.add(LbmF2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 760, 750));

        jPanel3.add(jPanel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 0, 660, 750));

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

    private void txtVisitanteMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txtVisitanteMousePressed

    }//GEN-LAST:event_txtVisitanteMousePressed

    private void txtVisitanteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtVisitanteActionPerformed

    }//GEN-LAST:event_txtVisitanteActionPerformed

    private void txtNameMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txtNameMouseEntered

    }//GEN-LAST:event_txtNameMouseEntered

    private void btnActualizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualizarActionPerformed
        int fila = tablaPartidos.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Debe seleccionar un estudiante de la tabla.");
            return;
        }

        try {
            int idPartido = (int) tablaPartidos.getValueAt(fila, 0); // columna 0 = ID

            PartidoModel actual = service.getPartidoById(idPartido);

            if (actual == null) {
                JOptionPane.showMessageDialog(this, "Estudiante no encontrado con ID: " + idPartido);
                return;
            }

        String visitante = txtVisitante.getText().trim();
        if (visitante.isEmpty()) {
            visitante = (String) tablaPartidos.getValueAt(fila, 1); // columna visitante
        } else if (!visitante.matches("[a-zA-Z ]+")) {
            JOptionPane.showMessageDialog(null, "El nombre del equipo visitante solo puede contener letras");
            return;
        }
        actual.setVisitante(visitante);

        String local = txtLocal.getText().trim();
        if (local.isEmpty()) {
            local = (String) tablaPartidos.getValueAt(fila, 2); // columna local
        } else if (!local.matches("[a-zA-Z ]+")) {
            JOptionPane.showMessageDialog(null, "El nombre del equipo local solo puede contener letras");
            return;
        }
        actual.setLocal(local);

        String estadio = txtEstadio.getText().trim();
        if (estadio.isEmpty()) {
            estadio = (String) tablaPartidos.getValueAt(fila, 4); // columna estadio
        } else if (!estadio.matches("[a-zA-Z ]+")) {
            JOptionPane.showMessageDialog(null, "El nombre del estadio solo puede contener letras");
            return;
        }
        actual.setEstadio(estadio);
            
            if (cmbFecha.getDate() != null) {
                actual.setFecha(cmbFecha.getDate());
            }


            if (cmbEstado.getSelectedItem() != null) {
                String Estado = (String) cmbEstado.getSelectedItem();
                actual.setEstado(Estado);
            }

            PartidoModel actualizado = service.updatePartido(idPartido, actual);

            JOptionPane.showMessageDialog(this, "Estudiante actualizado correctamente");

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Los valores numéricos deben ser válidos.");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al actualizar estudiante: " + e.getMessage());
            e.printStackTrace();
        }

        tabla();
        limpiar();
    }//GEN-LAST:event_btnActualizarActionPerformed

    private void btnCrearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCrearActionPerformed
        if (txtVisitante.getText().isEmpty() || txtLocal.getText().isEmpty() || txtEstadio.getText().isEmpty() || cmbEstado.getSelectedIndex()==-1 || cmbFecha.getDate()==null ) {

            JOptionPane.showMessageDialog(this, "Todos los campos deben ser rellenados");
            return;

        } else if (!txtVisitante.getText().matches("[a-zA-Z ]+") || 
                   !txtLocal.getText().matches("[a-zA-Z ]+") || 
                   !txtEstadio.getText().matches("[a-zA-Z ]+")) {
            JOptionPane.showMessageDialog(this, "Los campos Estadio, Equipo local y visitante solo pueden contener letras");
            return;
        }
        
        
        PartidoModel partido = new PartidoModel();
        partido.setVisitante(txtVisitante.getText().trim());
        partido.setLocal(txtLocal.getText().trim());
        partido.setEstadio(txtEstadio.getText().trim());
        partido.setFecha(cmbFecha.getDate());
        partido.setEstado((String) cmbEstado.getSelectedItem());
        
        try {  
            PartidoModel partidoCreado = service.createPartido(partido);

        JOptionPane.showMessageDialog(this, "Partido creado exitosamente: ");

        } catch (Exception e) { 
            JOptionPane.showMessageDialog(this, "Error al crear estudiante: " + e.getMessage());
             e.printStackTrace();
        }
        
        tabla(); //para actualizar despues de ccrearla xd
        limpiar();
    }//GEN-LAST:event_btnCrearActionPerformed

    private void btnBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarActionPerformed
tablaFiltradaPorFecha();
    }//GEN-LAST:event_btnBuscarActionPerformed

    private void txtLocalMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txtLocalMousePressed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtLocalMousePressed

    private void txtLocalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtLocalActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtLocalActionPerformed

    private void txtEstadioMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txtEstadioMousePressed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtEstadioMousePressed

    private void txtEstadioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtEstadioActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtEstadioActionPerformed

    private void btnBuscar1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscar1ActionPerformed
        tabla();
    }//GEN-LAST:event_btnBuscar1ActionPerformed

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

    private void cmbYear1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbYear1ActionPerformed
        
    }//GEN-LAST:event_cmbYear1ActionPerformed

    private void btnImprimirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnImprimirActionPerformed
         try {
            String estadoSeleccionado = (String) cmbYear1.getSelectedItem();

            if (estadoSeleccionado == null) {
                JOptionPane.showMessageDialog(this, "Por favor seleccione un filtro");
                return;
            }

            String filtroEstado;
            if (estadoSeleccionado.equals("Todos")) {
                filtroEstado = "Todos";
            } else if (estadoSeleccionado.equals("En curso")) {
                filtroEstado = "En curso";
            } else if (estadoSeleccionado.equals("Finalizado")) {
                filtroEstado = "Finalizado";
            } else if (estadoSeleccionado.equals("Programado")) {
                filtroEstado = "Programado";
            } else {
                JOptionPane.showMessageDialog(this, "Filtro no válido");
                return;
            }

            CreateConection cn = new CreateConection();
            Connection cnn = cn.getConnection();

            // Cargar un solo reporte
            InputStream reportStream = getClass().getResourceAsStream("/Reportes/Partido.jrxml");

            if (reportStream == null) {
                JOptionPane.showMessageDialog(this, "No se encontró el archivo del reporte");
                return;
            }

            // Crear parámetros para el reporte
            Map<String, Object> parametros = new HashMap<>();
            parametros.put("estado_parametro", filtroEstado);

            // Compilar y mostrar el reporte CON parámetros
            JasperReport jr = JasperCompileManager.compileReport(reportStream);
            JasperPrint jp = JasperFillManager.fillReport(jr, parametros, cnn);
            JasperViewer.viewReport(jp, false);

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error cargando reporte: " + ex.getMessage());
            ex.printStackTrace();
        }

        
    }//GEN-LAST:event_btnImprimirActionPerformed

    public static void main(String args[]) {

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new PartidoA().setVisible(true);
            }
        });
    }
    
public void tabla() {
    modeloTabla = new DefaultTableModel(
        new String[]{"Id", "Visitante", "Local", "Fecha", "Estadio", "Estado"}, 0
    );
    tablaPartidos.setModel(modeloTabla);

    try {
        modeloTabla.setRowCount(0);
        List<PartidoModel> lista = service.getPartido();
        SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy");

        for (PartidoModel c : lista) {
            String fechaFormateada = c.getFecha() != null ? formato.format(c.getFecha()) : "";
            modeloTabla.addRow(new Object[]{
                c.getId_partido(),
                c.getVisitante(),
                c.getLocal(),
                fechaFormateada,
                c.getEstadio(),
                c.getEstado()
            });
        }

        tablaPartidos.getColumnModel().getColumn(0).setPreferredWidth(1);

    } catch (Exception ex) {
        JOptionPane.showMessageDialog(this, "Error cargando partidos: " + ex.getMessage());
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
        List<PartidoModel> lista = service.getPartido();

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
        txtVisitante.setText("");
        txtLocal.setText("");
        txtEstadio.setText("");
        cmbFecha.setDate(null);
        cmbEstado.setSelectedIndex(-1);
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel LbmF;
    private javax.swing.JLabel LbmF2;
    private javax.swing.JButton btnActualizar;
    private javax.swing.JButton btnBuscar;
    private javax.swing.JButton btnBuscar1;
    private javax.swing.JButton btnCrear;
    private javax.swing.JButton btnImprimir;
    private javax.swing.JComboBox<String> cmbEstado;
    private com.toedter.calendar.JDateChooser cmbFecha;
    private javax.swing.JComboBox<String> cmbMes;
    private javax.swing.JComboBox<String> cmbYear;
    private javax.swing.JComboBox<String> cmbYear1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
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
    private javax.swing.JSeparator jSeparator8;
    private javax.swing.JLabel lblBoleto;
    private javax.swing.JLabel lblLocalidad;
    private javax.swing.JLabel lblPartido;
    private javax.swing.JLabel lblSalir;
    private javax.swing.JLabel lblUser;
    private javax.swing.JLabel lblUsuario;
    private javax.swing.JLabel lblVenta;
    private javax.swing.JTable tablaPartidos;
    private javax.swing.JTextField txtEstadio;
    private javax.swing.JTextField txtLocal;
    private javax.swing.JPanel txtName;
    private javax.swing.JTextField txtVisitante;
    // End of variables declaration//GEN-END:variables
}
