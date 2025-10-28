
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

public class HistorialA extends javax.swing.JFrame {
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
    
    public HistorialA() {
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
        jPanel4 = new javax.swing.JPanel();
        txtName = new javax.swing.JPanel();
        btnBuscar = new javax.swing.JButton();
        cmbMes = new javax.swing.JComboBox<>();
        cmbYear = new javax.swing.JComboBox<>();
        btnBuscar1 = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tablaVentas = new javax.swing.JTable();
        jScrollPane2 = new javax.swing.JScrollPane();
        tablaPartidos = new javax.swing.JTable();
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

        jPanel4.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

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
        txtName.add(btnBuscar, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 150, 120, 40));

        cmbMes.setBackground(new java.awt.Color(235, 242, 250));
        cmbMes.setFont(new java.awt.Font("Roboto", 0, 14)); // NOI18N
        cmbMes.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Enero", "Febrero", "Marzo", "Abril", "Mayo", "Junio", "Julio", "Agosto", "Septiembre", "Octubre", "Noviembre", "Diciembre" }));
        txtName.add(cmbMes, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 150, 116, 41));

        cmbYear.setBackground(new java.awt.Color(235, 242, 250));
        cmbYear.setFont(new java.awt.Font("Roboto", 0, 14)); // NOI18N
        cmbYear.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "2025", "2026", "2027", "2028", "2029", "2030", "2031", "2032", "2033", "2034", "2035" }));
        cmbYear.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbYearActionPerformed(evt);
            }
        });
        txtName.add(cmbYear, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 150, 116, 41));

        btnBuscar1.setBackground(new java.awt.Color(103, 148, 54));
        btnBuscar1.setFont(new java.awt.Font("Roboto", 1, 18)); // NOI18N
        btnBuscar1.setForeground(new java.awt.Color(255, 255, 255));
        btnBuscar1.setText("Todos");
        btnBuscar1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscar1ActionPerformed(evt);
            }
        });
        txtName.add(btnBuscar1, new org.netbeans.lib.awtextra.AbsoluteConstraints(410, 150, 120, 40));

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

        txtName.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(590, 230, 560, 370));

        tablaPartidos.setBackground(new java.awt.Color(235, 242, 250));
        tablaPartidos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Informacion Partidos"
            }
        ));
        tablaPartidos.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tablaPartidosMouseClicked(evt);
            }
        });
        jScrollPane2.setViewportView(tablaPartidos);

        txtName.add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 230, 570, 370));

        lblMove.setText("Moverse");
        lblMove.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblMoveMouseClicked(evt);
            }
        });
        txtName.add(lblMove, new org.netbeans.lib.awtextra.AbsoluteConstraints(1030, 20, 90, 90));

        jLabel9.setFont(new java.awt.Font("Imprint MT Shadow", 1, 60)); // NOI18N
        jLabel9.setText("Historial por Partidos");
        txtName.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 40, 620, 70));
        txtName.add(LbmF2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1160, 750));

        jPanel4.add(txtName, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1160, 750));

        jPanel2.add(jPanel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 0, 1160, 750));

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
        int fila = tablaVentas.getSelectedRow();
        if (fila != -1) {
            idVenta = (int) tablaVentas.getValueAt(fila, 0);

            mostrarVenta(idVenta);
        }
    }//GEN-LAST:event_tablaVentasMouseClicked

    private void tablaPartidosMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tablaPartidosMouseClicked
        int fila = tablaPartidos.getSelectedRow(); // Obtiene la fila seleccionada
        if (fila != -1) {
            // Obtiene el ID de la primera columna (columna 0)
            idPartido = (int) tablaPartidos.getValueAt(fila, 0);

            // Llama a la función tablaBoletos y le pasa el ID
            tablaDetalle(idPartido);
        }
    }//GEN-LAST:event_tablaPartidosMouseClicked

    private void lblMoveMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblMoveMouseClicked
        new HistorialAuxiliarA().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_lblMoveMouseClicked

    private void txtNameMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txtNameMouseEntered

    }//GEN-LAST:event_txtNameMouseEntered

    public static void main(String args[]) {

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new HistorialA().setVisible(true);
            }
        });
    }
    
    public void tabla() {
        modeloTabla = new DefaultTableModel(new String[]{"Id", "Visitante", "Local", "Fecha", "Estadio", "Estado"}, 0);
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
    
    public void tablaDetalle(int idPartido) {
        modeloTablaDetalle = new DefaultTableModel(new String[]{"Id_Venta", "localidad", "cantidad", "Precio", "Total"}, 0); // solo lo del modelo
        tablaVentas.setModel(modeloTablaDetalle);

        try {
            modeloTablaDetalle.setRowCount(0);
            
            List<VentaDetalleModel> listaDetalle = detalleService.getDetalle();
            listaLocalidades = Localidadservice.getLocalidad();

            for (VentaDetalleModel c : listaDetalle) {
                if(c.getId_partido()==idPartido){
                    for(LocalidadModel loc: listaLocalidades){
                    if(loc.getId_localidad()==c.getId_localidad()){
                                    modeloTablaDetalle.addRow(new Object[]{
    c.getId_venta(),
    loc.getNombre(),
    c.getCantidad(),
    "Q " + String.format("%.2f", c.getPrecio_unitario()),
    "Q " + String.format("%.2f", c.getPrecio_unitario() * c.getCantidad())
});   
                    }
                }
}
}
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "error cargando clientes " + ex.getMessage());
            System.out.println( ex.getMessage());
        }
    }
    
    
public void mostrarVenta(int id_venta) {
    try {
        List<VentaModel> lista = ventaService.getVenta();
        listaUsuarios = usuarioService.getUsuario();
        SimpleDateFormat formatoFecha = new SimpleDateFormat("dd/MM/yyyy");

        for (VentaModel venta : lista) {
            if (venta.getId_venta() == id_venta) {
                for (UsuarioModel user : listaUsuarios) {
                    if (user.getId_usuario() == venta.getId_usuario()) {
                        String fechaFormateada = formatoFecha.format(venta.getFecha_venta());
                        JOptionPane.showMessageDialog(this,
                            "ID Usuario: " + venta.getId_usuario() +
                            "\nUsuario: " + user.getNombre() +
                            "\nTotal Venta: Q " + String.format("%.2f", venta.getTotal_venta()) +
                            "\nFecha Venta: " + fechaFormateada,
                            "Detalle de Venta",
                            JOptionPane.INFORMATION_MESSAGE
                        );
                        return;
                    }
                }
            }
        }

        JOptionPane.showMessageDialog(this,
            "No se encontró la venta con ID: " + id_venta,
            "Venta no encontrada",
            JOptionPane.WARNING_MESSAGE
        );

    } catch (Exception ex) {
        JOptionPane.showMessageDialog(this,
            "Error al obtener el detalle de venta: " + ex.getMessage(),
            "Error",
            JOptionPane.ERROR_MESSAGE
        );
        ex.printStackTrace();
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
    this.Imagen(this.lblMove, "/Img/move.png");
    this.Imagen(this.LbmF2, "/Img/Difu3.png");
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
    private javax.swing.JPanel jPanel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JLabel lblBoleto;
    private javax.swing.JLabel lblLocalidad;
    private javax.swing.JLabel lblMove;
    private javax.swing.JLabel lblPartido;
    private javax.swing.JLabel lblSalir;
    private javax.swing.JLabel lblUsuario;
    private javax.swing.JLabel lblVenta;
    private javax.swing.JTable tablaPartidos;
    private javax.swing.JTable tablaVentas;
    private javax.swing.JPanel txtName;
    // End of variables declaration//GEN-END:variables
}
