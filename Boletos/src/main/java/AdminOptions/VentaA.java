
package AdminOptions;

import Models.InventarioModel;
import Services.InventarioService;
import Models.PartidoModel;
import Services.PartidoService;
import Models.LocalidadModel;
import Services.LocalidadService;

import Models.VentaModel;
import Services.VentaService;
import Models.VentaDetalleModel;
import Services.VentaDetalleService;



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

import java.util.Properties;
import javax.mail.*;
import javax.mail.internet.*;
import javax.activation.*;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.view.JasperViewer;

public class VentaA extends javax.swing.JFrame {
    private DefaultTableModel modeloTabla;
    private DefaultTableModel modeloTablaBoletos;
    private DefaultTableModel modeloTablaDetalle;
    private PartidoService Partidoservice = new PartidoService();
    private List<PartidoModel> listaPartidos;
    private InventarioService Inventarioservice = new InventarioService();
    private List<InventarioModel> listaInventario;
    private LocalidadService Localidadservice = new LocalidadService();
    private List<LocalidadModel> listaLocalidades;
    
    private VentaDetalleService detalleService = new VentaDetalleService();
    private List<VentaDetalleModel> listaDetalles;
    private VentaService ventaService = new VentaService();
    private List<VentaModel> listaServices;
    
    int idPartido;
    
    public VentaA() {
        initComponents();
        poneImagenes();
        tabla();
        tablaDetalle();
    }
    
    private ImageIcon imagen;
    private Icon icono; 


    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel2 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        jPanel4 = new javax.swing.JPanel();
        jScrollPane3 = new javax.swing.JScrollPane();
        tablaBoletos = new javax.swing.JTable();
        jScrollPane4 = new javax.swing.JScrollPane();
        tablaPartidos = new javax.swing.JTable();
        cmbMes = new javax.swing.JComboBox<>();
        cmbYear = new javax.swing.JComboBox<>();
        btnBuscar = new javax.swing.JButton();
        btnAgregar = new javax.swing.JButton();
        btnBuscar1 = new javax.swing.JButton();
        LbmF = new javax.swing.JLabel();
        txtName = new javax.swing.JPanel();
        btnCrear = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tablaDetalle = new javax.swing.JTable();
        jLabel10 = new javax.swing.JLabel();
        lblTotal = new javax.swing.JLabel();
        lblHistorial = new javax.swing.JLabel();
        cmbReporte = new javax.swing.JComboBox<>();
        jLabel1 = new javax.swing.JLabel();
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

        jPanel4.setBackground(new java.awt.Color(204, 255, 204));
        jPanel4.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        tablaBoletos.setBackground(new java.awt.Color(235, 242, 250));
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

        jPanel4.add(jScrollPane3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 470, 420, 140));

        tablaPartidos.setBackground(new java.awt.Color(235, 242, 250));
        tablaPartidos.setModel(new javax.swing.table.DefaultTableModel(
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
                "Informacion Partidos"
            }
        ));
        tablaPartidos.setRowHeight(30);
        tablaPartidos.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tablaPartidosMouseClicked(evt);
            }
        });
        jScrollPane4.setViewportView(tablaPartidos);

        jPanel4.add(jScrollPane4, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 420, 340));

        cmbMes.setBackground(new java.awt.Color(235, 242, 250));
        cmbMes.setFont(new java.awt.Font("Roboto", 0, 14)); // NOI18N
        cmbMes.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Enero", "Febrero", "Marzo", "Abril", "Mayo", "Junio", "Julio", "Agosto", "Septiembre", "Octubre", "Noviembre", "Diciembre" }));
        jPanel4.add(cmbMes, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 360, 116, 41));

        cmbYear.setBackground(new java.awt.Color(235, 242, 250));
        cmbYear.setFont(new java.awt.Font("Roboto", 0, 14)); // NOI18N
        cmbYear.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "2025", "2026", "2027", "2028", "2029", "2030", "2031", "2032", "2033", "2034", "2035" }));
        cmbYear.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbYearActionPerformed(evt);
            }
        });
        jPanel4.add(cmbYear, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 360, 116, 41));

        btnBuscar.setBackground(new java.awt.Color(165, 190, 0));
        btnBuscar.setFont(new java.awt.Font("Roboto", 1, 18)); // NOI18N
        btnBuscar.setForeground(new java.awt.Color(255, 255, 255));
        btnBuscar.setText("BUSCAR");
        btnBuscar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscarActionPerformed(evt);
            }
        });
        jPanel4.add(btnBuscar, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 360, 120, 40));

        btnAgregar.setBackground(new java.awt.Color(103, 148, 54));
        btnAgregar.setFont(new java.awt.Font("Roboto", 1, 18)); // NOI18N
        btnAgregar.setForeground(new java.awt.Color(255, 255, 255));
        btnAgregar.setText("AGREGAR");
        btnAgregar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAgregarActionPerformed(evt);
            }
        });
        jPanel4.add(btnAgregar, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 620, 126, 41));

        btnBuscar1.setBackground(new java.awt.Color(103, 148, 54));
        btnBuscar1.setFont(new java.awt.Font("Roboto", 1, 18)); // NOI18N
        btnBuscar1.setForeground(new java.awt.Color(255, 255, 255));
        btnBuscar1.setText("Todos");
        btnBuscar1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscar1ActionPerformed(evt);
            }
        });
        jPanel4.add(btnBuscar1, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 410, 120, 40));
        jPanel4.add(LbmF, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 420, 750));

        jPanel3.add(jPanel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 420, 750));

        jPanel2.add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 0, -1, -1));

        txtName.setBackground(new java.awt.Color(255, 255, 255));
        txtName.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                txtNameMouseEntered(evt);
            }
        });
        txtName.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        btnCrear.setBackground(new java.awt.Color(0, 102, 0));
        btnCrear.setFont(new java.awt.Font("Roboto", 1, 18)); // NOI18N
        btnCrear.setForeground(new java.awt.Color(255, 255, 255));
        btnCrear.setText("VENTA");
        btnCrear.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCrearActionPerformed(evt);
            }
        });
        txtName.add(btnCrear, new org.netbeans.lib.awtextra.AbsoluteConstraints(570, 250, 131, 41));

        tablaDetalle.setBackground(new java.awt.Color(235, 242, 250));
        tablaDetalle.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Informacion detalle"
            }
        ));
        jScrollPane1.setViewportView(tablaDetalle);

        txtName.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 10, 690, 210));

        jLabel10.setFont(new java.awt.Font("Roboto", 1, 48)); // NOI18N
        jLabel10.setText("Total: ");
        txtName.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 240, -1, -1));

        lblTotal.setFont(new java.awt.Font("Roboto", 1, 48)); // NOI18N
        txtName.add(lblTotal, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 240, 234, 57));

        lblHistorial.setBackground(new java.awt.Color(255, 204, 204));
        lblHistorial.setText("Historial xd");
        lblHistorial.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblHistorialMouseClicked(evt);
            }
        });
        txtName.add(lblHistorial, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 600, 110, 110));

        cmbReporte.setBackground(new java.awt.Color(65, 118, 7));
        cmbReporte.setFont(new java.awt.Font("Roboto", 1, 18)); // NOI18N
        cmbReporte.setForeground(new java.awt.Color(255, 255, 255));
        cmbReporte.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Ventas por día", "Ventas totales" }));
        cmbReporte.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                cmbReporteMouseClicked(evt);
            }
        });
        cmbReporte.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbReporteActionPerformed(evt);
            }
        });
        txtName.add(cmbReporte, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 340, 210, 40));

        jLabel1.setFont(new java.awt.Font("Roboto", 1, 18)); // NOI18N
        jLabel1.setText("Reportes:");
        txtName.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 310, -1, -1));
        txtName.add(LbmF2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 740, 750));

        jPanel2.add(txtName, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 0, 740, 750));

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

    private void txtNameMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txtNameMouseEntered

    }//GEN-LAST:event_txtNameMouseEntered

    private void btnCrearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCrearActionPerformed
    try {

        VentaModel nuevaVenta = new VentaModel();
        nuevaVenta.setId_usuario(Constante.id_Usuario);//esto depende quien hizo el login ajajjaja
        nuevaVenta.setFecha_venta(new java.util.Date());
        double totalVenta = 0;

        // Calcular el total de la venta sumando los subtotales de la tabla
        for (int i = 0; i < tablaDetalle.getRowCount(); i++) {
            String subtotalStr = tablaDetalle.getValueAt(i, 5).toString().replace("Q", "").trim();
            double subtotal = Double.parseDouble(subtotalStr);
            totalVenta += subtotal;
        }
        nuevaVenta.setTotal_venta(totalVenta);

        // Crear la venta y obtener la respuesta con el id_venta generado
        VentaModel ventaCreada = ventaService.createVenta(nuevaVenta);
        int idVentaGenerada = ventaCreada.getId_venta();

        for (int i = 0; i < tablaDetalle.getRowCount(); i++) {
            VentaDetalleModel detalle = new VentaDetalleModel();
            detalle.setId_venta(idVentaGenerada);

            detalle.setId_localidad(1); // ← reemplazá esto con tu método para obtenerlo

            detalle.setId_inventario(Integer.parseInt(tablaDetalle.getValueAt(i, 0).toString()));
            detalle.setCantidad(Integer.parseInt(tablaDetalle.getValueAt(i, 4).toString()));
            String precioStr = tablaDetalle.getValueAt(i, 2).toString().replace("Q", "").trim();
            detalle.setPrecio_unitario(Double.parseDouble(precioStr));
            
            // si tu modelo tiene subtotal puedes setearlo o calcularlo
            detalleService.createDetalle(detalle);
        }

        JOptionPane.showMessageDialog(this, "Venta generada con éxito ✅");
        //esto de acá reinicio el ciclo jajaja
        DefaultTableModel modeloTablaDetalle = (DefaultTableModel) tablaDetalle.getModel();
        modeloTablaDetalle.setRowCount(0);
        DefaultTableModel modeloTablaBoletos = (DefaultTableModel) tablaBoletos.getModel();
        modeloTablaBoletos.setRowCount(0);
        lblTotal.setText(" ");

    } catch (Exception ex) {
        ex.printStackTrace();
        JOptionPane.showMessageDialog(this, "Error al generar la venta: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    }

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

    private void btnAgregarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgregarActionPerformed
        int fila = tablaBoletos.getSelectedRow();


        if(fila == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione un producto.");
            return;
        }

        int idInventario = (int) tablaBoletos.getValueAt(fila, 0);
        String localidad = (String) tablaBoletos.getValueAt(fila, 1);
        double precio = (double) tablaBoletos.getValueAt(fila, 2);
        int disponibles = (int) tablaBoletos.getValueAt(fila, 4);

        // Preguntar cantidad
        String input = JOptionPane.showInputDialog(this, "Cantidad a vender:");
        if(input == null || input.isEmpty()) return;
        int cantidad;
        try {
            cantidad = Integer.parseInt(input);
            if(cantidad <= 0 || cantidad > disponibles) {
                JOptionPane.showMessageDialog(this, "Cantidad inválida.");
                return;
            }
        } catch(NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Ingrese un número válido.");
            return;
        }

        // Agregar a tablaVenta
        DefaultTableModel modelVenta = (DefaultTableModel) tablaDetalle.getModel();
        modelVenta.addRow(new Object[]{
    idInventario,
    localidad,
    "Q " + String.format("%.2f", precio),
    disponibles,
    cantidad,
    "Q " + String.format("%.2f", precio * cantidad)
});
        
        
        actualizarTotal();
    }//GEN-LAST:event_btnAgregarActionPerformed

    private void cmbYearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbYearActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cmbYearActionPerformed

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

    private void lblHistorialMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblHistorialMouseClicked
        new HistorialA().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_lblHistorialMouseClicked

    private void cmbReporteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbReporteActionPerformed
        int indice = cmbReporte.getSelectedIndex();

        // Evita ejecutar si no se seleccionó ninguna opción válida
        if (indice < 0) return;

        String nombreReporte = "";

        // Selección según el índice
        if (indice == 0) {
            nombreReporte = "Ventas.jrxml";
        } else if (indice == 1) {
            nombreReporte = "Ventas2.jrxml";
        } else {
            return; // si hay más opciones, no hacer nada
        }

        try {
            CreateConection cn = new CreateConection();
            Connection cnn = cn.getConnection();

            InputStream reportStream = getClass().getResourceAsStream("/Reportes/" + nombreReporte);

            if (reportStream == null) {
                JOptionPane.showMessageDialog(this, "No se encontró el archivo del reporte: " + nombreReporte);
                return;
            }

            JasperReport jr = JasperCompileManager.compileReport(reportStream);
            JasperPrint jp = JasperFillManager.fillReport(jr, null, cnn);
            JasperViewer.viewReport(jp, false);

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error cargando reporte: " + ex.getMessage());
            ex.printStackTrace();
        }

    }//GEN-LAST:event_cmbReporteActionPerformed

    private void cmbReporteMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_cmbReporteMouseClicked

    }//GEN-LAST:event_cmbReporteMouseClicked

    public static void main(String args[]) {

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new VentaA().setVisible(true);
            }
        });
    }
    
    public void enviarCorreoConFactura(String correoDestino, String rutaPDF) {
    final String correoRemitente = "tucorreo@gmail.com";  // Tu correo
    final String clave = "tu_contraseña_o_clave_de_aplicación"; // Clave de aplicación

    Properties props = new Properties();
    props.put("mail.smtp.host", "smtp.gmail.com");
    props.put("mail.smtp.port", "587");
    props.put("mail.smtp.auth", "true");
    props.put("mail.smtp.starttls.enable", "true");

    Session session = Session.getInstance(props, new javax.mail.Authenticator() {
        protected PasswordAuthentication getPasswordAuthentication() {
            return new PasswordAuthentication(correoRemitente, clave);
        }
    });

    try {
        Message mensaje = new MimeMessage(session);
        mensaje.setFrom(new InternetAddress(correoRemitente));
        mensaje.setRecipients(Message.RecipientType.TO, InternetAddress.parse(correoDestino));
        mensaje.setSubject("Factura de compra");

        MimeBodyPart mensajeTexto = new MimeBodyPart();
        mensajeTexto.setText("Gracias por su compra. Adjuntamos su factura.");

        MimeBodyPart adjunto = new MimeBodyPart();
        adjunto.attachFile(new java.io.File(rutaPDF));

        Multipart contenido = new MimeMultipart();
        contenido.addBodyPart(mensajeTexto);
        contenido.addBodyPart(adjunto);

        mensaje.setContent(contenido);
        Transport.send(mensaje);

    } catch (Exception e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(null, "Error al enviar el correo: " + e.getMessage());
    }
}
    
    

    public void tabla() {
        modeloTabla = new DefaultTableModel(new String[]{"Id", "Visitante", "Local", "Fecha"}, 0);
        tablaPartidos.setModel(modeloTabla);

        try {
            modeloTabla.setRowCount(0);
            List<PartidoModel> lista = Partidoservice.getPartido();
            SimpleDateFormat formatoFecha = new SimpleDateFormat("dd/MM/yyyy");

            for (PartidoModel c : lista) {
                String fechaFormateada = formatoFecha.format(c.getFecha());
                modeloTabla.addRow(new Object[]{
                    c.getId_partido(),
                    c.getVisitante(),
                    c.getLocal(),
                    fechaFormateada
                });
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error cargando clientes " + ex.getMessage());
        }
    }
    
    public void tablaDetalle() {
        modeloTablaDetalle = new DefaultTableModel(new String[]{"Id_Inv", "Localidad", "Precio", "Disponibles", "Cantidad", "SubTotal"}, 0); // solo lo del modelo
        tablaDetalle.setModel(modeloTablaDetalle);

        try {
            modeloTablaDetalle.setRowCount(0);
            List<PartidoModel> lista = Partidoservice.getPartido();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "error cargando clientes " + ex.getMessage());
        }
    }
    
    
public void tablaBoletos(int idPartido) {
    System.out.println("El id del partido es: " + idPartido);

    modeloTablaBoletos = new DefaultTableModel(
        new String[]{ "id_Inv", "Localidad", "Precio", "Total", "Disponibles" }, 0
    ) {
        // Esto es opcional pero recomendado para evitar edición directa
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };

    tablaBoletos.setModel(modeloTablaBoletos);

    // Ajuste de anchos de columna (si lo necesitas)
    tablaBoletos.getColumnModel().getColumn(0).setPreferredWidth(50);
    tablaBoletos.getColumnModel().getColumn(1).setPreferredWidth(200);
    tablaBoletos.getColumnModel().getColumn(2).setPreferredWidth(70);
    tablaBoletos.getColumnModel().getColumn(3).setPreferredWidth(70);
    tablaBoletos.getColumnModel().getColumn(4).setPreferredWidth(70);

    // Renderizador para mostrar la "Q" en la columna de Precio
    tablaBoletos.getColumnModel().getColumn(2).setCellRenderer(new DefaultTableCellRenderer() {
        @Override
        public void setValue(Object value) {
            if (value instanceof Number) {
                setText("Q " + String.format("%.2f", ((Number) value).doubleValue()));
            } else {
                setText(value == null ? "" : value.toString());
            }
        }
    });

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
                            loc.getPrecio(), // <── aquí va el número directo
                            inv.getCantidad_total(),
                            inv.getCantidad_disponible()
                        });
                    }
                }
            }
        }
    } catch (Exception ex) {
        JOptionPane.showMessageDialog(this, "Error cargando boletos: " + ex.getMessage());
    }
}

    
    
    
    public void tablaFiltradaPorFecha() {
        // Formato de fecha
        SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy HH:mm");

        // Columnas
        modeloTabla = new DefaultTableModel(
            new String[]{"Id", "Visitante", "Local", "Fecha", "Estadio", "Estado"}, 0
        );
        tablaPartidos.setModel(modeloTabla);

        try {
            modeloTabla.setRowCount(0);

            // Obtener lista de partidos
            List<PartidoModel> lista = Partidoservice.getPartido();

            // Mes y año seleccionados en los comboBox
            int mesSeleccionado = cmbMes.getSelectedIndex(); // 0 = Enero
            int anoSeleccionado = Integer.parseInt((String) cmbYear.getSelectedItem());

            // Filtrar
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

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error cargando partidos: " + ex.getMessage());
            ex.printStackTrace();
        }
    } 
        
        
   private void actualizarTotal() {
    double total = 0;
    for (int i = 0; i < tablaDetalle.getRowCount(); i++) {
        // Quitar la Q si ya está en la tabla
        String precioStr = tablaDetalle.getValueAt(i, 2).toString().replace("Q ", "");
        double precio = Double.parseDouble(precioStr);
        int cantidad = Integer.parseInt(tablaDetalle.getValueAt(i, 4).toString());
        total += precio * cantidad;
    }
    lblTotal.setText("Q " +String.format("%.2f", total));
}
    
     
        
private void Imagen(JLabel lbl, String ruta) {

    java.net.URL imgURL = getClass().getResource(ruta);
    if (imgURL != null) {
        this.imagen = new ImageIcon(imgURL);
        this.icono = new ImageIcon(
                this.imagen.getImage().getScaledInstance(lbl.getWidth(),
                        lbl.getHeight(),
                        Image.SCALE_SMOOTH)
        );
        lbl.setIcon(this.icono);
    } else {
        System.err.println("No se encontró la imagen: " + ruta);
    }
}
    
    private void poneImagenes(){
        this.Imagen(this.lblUsuario, "/Img/Inicio.png");
        this.Imagen(this.lblPartido, "/Img/P.png");
        this.Imagen(this.lblLocalidad, "/Img/L.png");
        this.Imagen(this.lblBoleto, "/Img/B.png");
        this.Imagen(this.lblVenta, "/Img/V.png");
        this.Imagen(this.lblSalir, "/Img/CS.png");
        this.Imagen(this.lblHistorial, "/Img/historial.png");
        this.Imagen(this.LbmF, "/Img/Difu.png");
        this.Imagen(this.LbmF2, "/Img/Difu3.png");
        setIconImage(new ImageIcon(getClass().getResource("/Img/logo.png")).getImage());
    }
    


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel LbmF;
    private javax.swing.JLabel LbmF2;
    private javax.swing.JButton btnAgregar;
    private javax.swing.JButton btnBuscar;
    private javax.swing.JButton btnBuscar1;
    private javax.swing.JButton btnCrear;
    private javax.swing.JComboBox<String> cmbMes;
    private javax.swing.JComboBox<String> cmbReporte;
    private javax.swing.JComboBox<String> cmbYear;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JLabel lblBoleto;
    private javax.swing.JLabel lblHistorial;
    private javax.swing.JLabel lblLocalidad;
    private javax.swing.JLabel lblPartido;
    private javax.swing.JLabel lblSalir;
    private javax.swing.JLabel lblTotal;
    private javax.swing.JLabel lblUsuario;
    private javax.swing.JLabel lblVenta;
    private javax.swing.JTable tablaBoletos;
    private javax.swing.JTable tablaDetalle;
    private javax.swing.JTable tablaPartidos;
    private javax.swing.JPanel txtName;
    // End of variables declaration//GEN-END:variables
}
