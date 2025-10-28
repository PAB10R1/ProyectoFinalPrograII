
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
import Models.UsuarioModel;
import Services.UsuarioService;



import com.mycompany.boletos.*;
import java.awt.Image;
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

public class HistorialAuxiliarA extends javax.swing.JFrame {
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
    private UsuarioService usuarioService = new UsuarioService();
    private List<UsuarioModel> listaUsuarios;
    
    int idPartido;
    int idVenta;
    
    public HistorialAuxiliarA() {
        initComponents();
        poneImagenes();
        tabla();

    }
    
    private ImageIcon imagen;
    private Icon icono; 


    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel2 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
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
        txtName = new javax.swing.JPanel();
        btnBuscar = new javax.swing.JButton();
        cmbMes = new javax.swing.JComboBox<>();
        cmbYear = new javax.swing.JComboBox<>();
        btnBuscar1 = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tablaVentas = new javax.swing.JTable();
        jScrollPane2 = new javax.swing.JScrollPane();
        tablaDetalles = new javax.swing.JTable();
        lblMove = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        LbmF2 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel3.setBackground(new java.awt.Color(208, 235, 248));
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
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

        txtName.setBackground(new java.awt.Color(255, 255, 255));
        txtName.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                txtNameMouseEntered(evt);
            }
        });
        txtName.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        btnBuscar.setBackground(new java.awt.Color(165, 190, 0));
        btnBuscar.setFont(new java.awt.Font("Roboto", 1, 18)); // NOI18N
        btnBuscar.setForeground(new java.awt.Color(255, 255, 255));
        btnBuscar.setText("BUSCAR");
        btnBuscar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscarActionPerformed(evt);
            }
        });
        txtName.add(btnBuscar, new org.netbeans.lib.awtextra.AbsoluteConstraints(710, 230, 120, 40));

        cmbMes.setBackground(new java.awt.Color(235, 242, 250));
        cmbMes.setFont(new java.awt.Font("Roboto", 0, 14)); // NOI18N
        cmbMes.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Enero", "Febrero", "Marzo", "Abril", "Mayo", "Junio", "Julio", "Agosto", "Septiembre", "Octubre", "Noviembre", "Diciembre" }));
        txtName.add(cmbMes, new org.netbeans.lib.awtextra.AbsoluteConstraints(710, 170, 116, 41));

        cmbYear.setBackground(new java.awt.Color(235, 242, 250));
        cmbYear.setFont(new java.awt.Font("Roboto", 0, 14)); // NOI18N
        cmbYear.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "2025", "2026", "2027", "2028", "2029", "2030", "2031", "2032", "2033", "2034", "2035" }));
        cmbYear.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbYearActionPerformed(evt);
            }
        });
        txtName.add(cmbYear, new org.netbeans.lib.awtextra.AbsoluteConstraints(850, 170, 116, 41));

        btnBuscar1.setBackground(new java.awt.Color(103, 148, 54));
        btnBuscar1.setFont(new java.awt.Font("Roboto", 1, 18)); // NOI18N
        btnBuscar1.setForeground(new java.awt.Color(255, 255, 255));
        btnBuscar1.setText("Todos");
        btnBuscar1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscar1ActionPerformed(evt);
            }
        });
        txtName.add(btnBuscar1, new org.netbeans.lib.awtextra.AbsoluteConstraints(850, 230, 120, 40));

        tablaVentas.setBackground(new java.awt.Color(235, 242, 250));
        tablaVentas.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Informacion Ventas"
            }
        ));
        tablaVentas.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tablaVentasMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tablaVentas);

        txtName.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 150, 640, 240));

        tablaDetalles.setBackground(new java.awt.Color(235, 242, 250));
        tablaDetalles.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Informacion Detalles"
            }
        ));
        tablaDetalles.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tablaDetallesMouseClicked(evt);
            }
        });
        jScrollPane2.setViewportView(tablaDetalles);

        txtName.add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 400, 1130, 140));

        lblMove.setText("Moverse");
        lblMove.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblMoveMouseClicked(evt);
            }
        });
        txtName.add(lblMove, new org.netbeans.lib.awtextra.AbsoluteConstraints(1030, 30, 90, 90));

        jLabel9.setFont(new java.awt.Font("Imprint MT Shadow", 1, 60)); // NOI18N
        jLabel9.setText("Historial por Ventas");
        txtName.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 40, 550, 70));
        txtName.add(LbmF2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1160, 750));

        jPanel2.add(txtName, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 0, 1160, 750));

        getContentPane().add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1250, 750));

        pack();
    }// </editor-fold>//GEN-END:initComponents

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

    private void btnBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarActionPerformed
        tablaFiltradaPorFecha();
    }//GEN-LAST:event_btnBuscarActionPerformed

    private void cmbYearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbYearActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cmbYearActionPerformed

    private void btnBuscar1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscar1ActionPerformed
        tabla();
    }//GEN-LAST:event_btnBuscar1ActionPerformed

    private void tablaVentasMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tablaVentasMouseClicked
        int fila = tablaVentas.getSelectedRow(); // Obtiene la fila seleccionada
        if (fila != -1) {
            // Obtiene el ID de la primera columna (columna 0)
            idVenta = (int) tablaVentas.getValueAt(fila, 0);

            // Llama a la función tablaBoletos y le pasa el ID
            tablaDetalle(idVenta);
        }
    }//GEN-LAST:event_tablaVentasMouseClicked

    private void tablaDetallesMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tablaDetallesMouseClicked

    }//GEN-LAST:event_tablaDetallesMouseClicked

    private void lblMoveMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblMoveMouseClicked
        new HistorialA().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_lblMoveMouseClicked

    private void txtNameMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txtNameMouseEntered

    }//GEN-LAST:event_txtNameMouseEntered

    public static void main(String args[]) {

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new HistorialAuxiliarA().setVisible(true);
            }
        });
    }
    
    public void tabla() {
        modeloTabla = new DefaultTableModel(new String[]{"Id_Venta", "Usuario", "Fecha", "Total"}, 0); // solo lo del modelo
        tablaVentas.setModel(modeloTabla);

        try {
            modeloTabla.setRowCount(0);
            List<VentaModel> lista = ventaService.getVenta();
            listaUsuarios = usuarioService.getUsuario();
            
            for (VentaModel c : lista) {
                for(UsuarioModel loc: listaUsuarios){
                    if(c.getId_usuario()==loc.getId_usuario()){
                        modeloTabla.addRow(new Object[]{
                        c.getId_venta(),
                        loc.getNombre(),
                        c.getFecha_venta(),
                        "Q " + String.format("%.2f", c.getTotal_venta())
});
                    }
                }
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "error cargando clientes " + ex.getMessage());
        }
    }
    
    public void tablaDetalle(int idVenta) {
        modeloTablaDetalle = new DefaultTableModel(new String[]{"Id_Detalle", "localidad", "Local", "Visitante","Estadio", "cantidad", "Precio", "SubTotal"}, 0); // solo lo del modelo
        tablaDetalles.setModel(modeloTablaDetalle);

        try {
            modeloTablaDetalle.setRowCount(0);
            
            List<VentaDetalleModel> listaDetalle = detalleService.getDetalle();
            listaLocalidades = Localidadservice.getLocalidad();
            listaPartidos = Partidoservice.getPartido();

            for (VentaDetalleModel c : listaDetalle) {
                if(c.getId_venta()==idVenta){
                    for(LocalidadModel loc: listaLocalidades){
                        if(loc.getId_localidad()==c.getId_localidad()){
                            for(PartidoModel par: listaPartidos){
                                if(par.getId_partido()==c.getId_partido()){
                                    modeloTablaDetalle.addRow(new Object[]{
                                    c.getId_detalle(),
                                    loc.getNombre(),
                                    par.getLocal(),
                                    par.getVisitante(),
                                    par.getEstadio(),
                                    c.getCantidad(),
                                    "Q " + String.format("%.2f", c.getPrecio_unitario()),
                                    "Q " + String.format("%.2f", c.getPrecio_unitario() * c.getCantidad())
});
                                }
                            }               
                    }
                }
}
}
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "error cargando clientes " + ex.getMessage());
            System.out.println( ex.getMessage());
        }
    }
    
    
    
public void tablaFiltradaPorFecha() {
    // Formato para mostrar la fecha
    SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy HH:mm");

    // Columnas de la tabla
    modeloTabla = new DefaultTableModel(
        new String[]{"Id_Venta", "Usuario", "Fecha", "Total"}, 0
    );
    tablaVentas.setModel(modeloTabla);

    try {
        modeloTabla.setRowCount(0);

        // Obtener lista de ventas y usuarios
        List<VentaModel> listaVentas = ventaService.getVenta();
        List<UsuarioModel> listaUsuarios = usuarioService.getUsuario();

        // Obtener mes y año seleccionados
        int mesSeleccionado = cmbMes.getSelectedIndex(); // 0 = Enero
        int anoSeleccionado = Integer.parseInt((String) cmbYear.getSelectedItem());

        // Instancia para comparar fechas
        Calendar cal = Calendar.getInstance();

        // Recorrer todas las ventas
        for (VentaModel venta : listaVentas) {
            if (venta.getFecha_venta() != null) {
                cal.setTime(venta.getFecha_venta());
                int mes = cal.get(Calendar.MONTH);
                int ano = cal.get(Calendar.YEAR);

                // Filtrar por mes y año seleccionados
                if (mes == mesSeleccionado && ano == anoSeleccionado) {
                    // Buscar el nombre del usuario
                    String nombreUsuario = "";
                    for (UsuarioModel user : listaUsuarios) {
                        if (user.getId_usuario() == venta.getId_usuario()) {
                            nombreUsuario = user.getNombre();
                            break;
                        }
                    }

                    // Formatear la fecha y agregar la fila
                    String fechaFormateada = formato.format(venta.getFecha_venta());
                    modeloTabla.addRow(new Object[]{
                        venta.getId_venta(),
                        nombreUsuario,
                        fechaFormateada,
                        venta.getTotal_venta()
                    });
                }
            }
        }

    } catch (Exception ex) {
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
    this.Imagen(this.lblMove, "/Img/move.png");
    this.Imagen(this.LbmF2, "/Img/Difu2.png");

    setIconImage(new ImageIcon(getClass().getResource("/Img/logo.png")).getImage());
}        
     
        

    


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel LbmF2;
    private javax.swing.JButton btnBuscar;
    private javax.swing.JButton btnBuscar1;
    private javax.swing.JComboBox<String> cmbMes;
    private javax.swing.JComboBox<String> cmbYear;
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
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JLabel lblBoleto;
    private javax.swing.JLabel lblLocalidad;
    private javax.swing.JLabel lblMove;
    private javax.swing.JLabel lblPartido;
    private javax.swing.JLabel lblSalir;
    private javax.swing.JLabel lblUsuario;
    private javax.swing.JLabel lblVenta;
    private javax.swing.JTable tablaDetalles;
    private javax.swing.JTable tablaVentas;
    private javax.swing.JPanel txtName;
    // End of variables declaration//GEN-END:variables
}
