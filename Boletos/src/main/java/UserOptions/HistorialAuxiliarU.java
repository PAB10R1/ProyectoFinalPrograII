
package UserOptions;

import AdminOptions.*;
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

public class HistorialAuxiliarU extends javax.swing.JFrame {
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
    
    public HistorialAuxiliarU() {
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
        lblVenta = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        LbmF2 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel3.setBackground(new java.awt.Color(208, 235, 248));
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        jPanel2.add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 0, -1, -1));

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

        txtName.add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 400, 1230, 140));

        lblMove.setText("Moverse");
        lblMove.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblMoveMouseClicked(evt);
            }
        });
        txtName.add(lblMove, new org.netbeans.lib.awtextra.AbsoluteConstraints(1110, 30, 90, 90));

        lblVenta.setText("Venta");
        lblVenta.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblVentaMouseClicked(evt);
            }
        });
        txtName.add(lblVenta, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 600, 80, 80));

        jLabel9.setFont(new java.awt.Font("Imprint MT Shadow", 1, 60)); // NOI18N
        jLabel9.setText("Historial por Ventas");
        txtName.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 40, 550, 70));
        txtName.add(LbmF2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1230, 750));

        jPanel2.add(txtName, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1250, 750));

        getContentPane().add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1250, 750));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtNameMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txtNameMouseEntered

    }//GEN-LAST:event_txtNameMouseEntered

    private void btnBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarActionPerformed
tablaFiltradaPorFecha();
    }//GEN-LAST:event_btnBuscarActionPerformed

    private void btnBuscar1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscar1ActionPerformed
        tabla();
    }//GEN-LAST:event_btnBuscar1ActionPerformed

    private void cmbYearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbYearActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cmbYearActionPerformed

    private void tablaDetallesMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tablaDetallesMouseClicked

    }//GEN-LAST:event_tablaDetallesMouseClicked

    private void tablaVentasMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tablaVentasMouseClicked
        int fila = tablaVentas.getSelectedRow(); // Obtiene la fila seleccionada
        if (fila != -1) {
            // Obtiene el ID de la primera columna (columna 0)
            idVenta = (int) tablaVentas.getValueAt(fila, 0);

            // Llama a la función tablaBoletos y le pasa el ID
            tablaDetalle(idVenta);
        }
    }//GEN-LAST:event_tablaVentasMouseClicked

    private void lblMoveMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblMoveMouseClicked
        new HistorialU().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_lblMoveMouseClicked

    private void lblVentaMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblVentaMouseClicked
        new VentaU().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_lblVentaMouseClicked

    public static void main(String args[]) {

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new HistorialAuxiliarU().setVisible(true);
            }
        });
    }
    
public void tabla() {
    modeloTabla = new DefaultTableModel(new String[]{"Id_Venta", "Usuario", "Fecha", "Total"}, 0);
    tablaVentas.setModel(modeloTabla);

    try {
        modeloTabla.setRowCount(0);
        List<VentaModel> lista = ventaService.getVenta();
        listaUsuarios = usuarioService.getUsuario();

        SimpleDateFormat formatoFecha = new SimpleDateFormat("dd/MM/yyyy");

        for (VentaModel c : lista) {
            for (UsuarioModel loc : listaUsuarios) {
                if (c.getId_usuario() == loc.getId_usuario()) {
                    String fechaFormateada = formatoFecha.format(c.getFecha_venta());

                    modeloTabla.addRow(new Object[]{
                        c.getId_venta(),
                        loc.getNombre(),
                        fechaFormateada,
                        "Q " + String.format("%.2f", c.getTotal_venta())
                    });
                }
            }
        }
        
        tablaVentas.getColumnModel().getColumn(0).setPreferredWidth(1);   
    } catch (Exception ex) {
        JOptionPane.showMessageDialog(this, "Error cargando ventas: " + ex.getMessage());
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
    
    
//public void mostrarDetalleVenta(int id_venta) {
//    try {
//        // Obtener todas las ventas desde el servicio
//        List<VentaDetalleModel> lista = detalleService.getDetalle();
//        listaUsuarios = usuarioService.getUsuario();
//
//        for (VentaDetalleModel detalle : lista) {
//            if (detalle.getId_venta() == id_venta) {
//
//                    
//                
//
//            }
//        }
//
//        // Si no se encontró la venta
//        JOptionPane.showMessageDialog(this,
//            "No se encontró la venta con ID: " + id_venta,
//            "Venta no encontrada",
//            JOptionPane.WARNING_MESSAGE
//        );
//
//    } catch (Exception ex) {
//        JOptionPane.showMessageDialog(this,
//            "Error al obtener el detalle de venta: " + ex.getMessage(),
//            "Error",
//            JOptionPane.ERROR_MESSAGE
//        );
//        ex.printStackTrace();
//    }
//}
    

    
    
    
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
    "Q " + String.format("%.2f", venta.getTotal_venta())
});
                }
            }
        }

    } catch (Exception ex) {
        ex.printStackTrace();
        // No usamos JOptionPane porque no quieres cuadros de diálogo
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
    this.Imagen(this.lblVenta, "/Img/carro.png");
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
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JLabel lblMove;
    private javax.swing.JLabel lblVenta;
    private javax.swing.JTable tablaDetalles;
    private javax.swing.JTable tablaVentas;
    private javax.swing.JPanel txtName;
    // End of variables declaration//GEN-END:variables
}
