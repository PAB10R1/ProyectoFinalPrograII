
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


import java.util.Properties;
import javax.mail.*;
import javax.mail.internet.*;
import javax.activation.*;

public class VentaU extends javax.swing.JFrame {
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
    
    public VentaU() {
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
        btnBuscar1 = new javax.swing.JButton();
        btnAgregar = new javax.swing.JButton();
        lblSalir = new javax.swing.JLabel();
        LbmF = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        txtName = new javax.swing.JPanel();
        btnCrear = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tablaDetalle = new javax.swing.JTable();
        jLabel10 = new javax.swing.JLabel();
        lblTotal = new javax.swing.JLabel();
        lblHistorial1 = new javax.swing.JLabel();
        LbmF2 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel3.setBackground(new java.awt.Color(208, 235, 248));
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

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

        jPanel4.add(jScrollPane3, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 450, 460, 120));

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

        jPanel4.add(jScrollPane4, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 460, 330));

        cmbMes.setBackground(new java.awt.Color(235, 242, 250));
        cmbMes.setFont(new java.awt.Font("Roboto", 0, 14)); // NOI18N
        cmbMes.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Enero", "Febrero", "Marzo", "Abril", "Mayo", "Junio", "Julio", "Agosto", "Septiembre", "Octubre", "Noviembre", "Diciembre" }));
        jPanel4.add(cmbMes, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 350, 116, 41));

        cmbYear.setBackground(new java.awt.Color(235, 242, 250));
        cmbYear.setFont(new java.awt.Font("Roboto", 0, 14)); // NOI18N
        cmbYear.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "2025", "2026", "2027", "2028", "2029", "2030", "2031", "2032", "2033", "2034", "2035" }));
        cmbYear.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbYearActionPerformed(evt);
            }
        });
        jPanel4.add(cmbYear, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 350, 116, 41));

        btnBuscar.setBackground(new java.awt.Color(165, 190, 0));
        btnBuscar.setFont(new java.awt.Font("Roboto", 1, 18)); // NOI18N
        btnBuscar.setForeground(new java.awt.Color(255, 255, 255));
        btnBuscar.setText("BUSCAR");
        btnBuscar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscarActionPerformed(evt);
            }
        });
        jPanel4.add(btnBuscar, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 350, 120, 40));

        btnBuscar1.setBackground(new java.awt.Color(103, 148, 54));
        btnBuscar1.setFont(new java.awt.Font("Roboto", 1, 18)); // NOI18N
        btnBuscar1.setForeground(new java.awt.Color(255, 255, 255));
        btnBuscar1.setText("Todos");
        btnBuscar1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscar1ActionPerformed(evt);
            }
        });
        jPanel4.add(btnBuscar1, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 400, 120, 40));

        btnAgregar.setBackground(new java.awt.Color(103, 148, 54));
        btnAgregar.setFont(new java.awt.Font("Roboto", 1, 18)); // NOI18N
        btnAgregar.setForeground(new java.awt.Color(255, 255, 255));
        btnAgregar.setText("AGREGAR");
        btnAgregar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAgregarActionPerformed(evt);
            }
        });
        jPanel4.add(btnAgregar, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 580, 126, 41));

        lblSalir.setBackground(new java.awt.Color(255, 204, 204));
        lblSalir.setText("Salir");
        lblSalir.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblSalirMouseClicked(evt);
            }
        });
        jPanel4.add(lblSalir, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 630, 80, 90));
        jPanel4.add(LbmF, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 480, 750));
        jPanel4.add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 620, -1, -1));

        jPanel3.add(jPanel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 480, 750));

        jPanel2.add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, 750));

        txtName.setBackground(new java.awt.Color(235, 242, 250));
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
        txtName.add(btnCrear, new org.netbeans.lib.awtextra.AbsoluteConstraints(620, 280, 131, 41));

        tablaDetalle.setBackground(new java.awt.Color(235, 242, 250));
        tablaDetalle.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Informacion detalle"
            }
        ));
        jScrollPane1.setViewportView(tablaDetalle);

        txtName.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 20, 740, 240));

        jLabel10.setFont(new java.awt.Font("Roboto", 1, 48)); // NOI18N
        jLabel10.setText("Total: ");
        txtName.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 270, -1, -1));

        lblTotal.setFont(new java.awt.Font("Roboto", 1, 48)); // NOI18N
        txtName.add(lblTotal, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 270, 234, 57));

        lblHistorial1.setBackground(new java.awt.Color(255, 204, 204));
        lblHistorial1.setText("Historial xd");
        lblHistorial1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblHistorial1MouseClicked(evt);
            }
        });
        txtName.add(lblHistorial1, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 610, 110, 110));
        txtName.add(LbmF2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 770, 750));

        jPanel2.add(txtName, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 0, 770, 750));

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

    private void lblHistorial1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblHistorial1MouseClicked
        new HistorialAuxiliarU().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_lblHistorial1MouseClicked

    public static void main(String args[]) {

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new VentaU().setVisible(true);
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
        this.Imagen(this.lblHistorial1, "/Img/historial.png");
        this.Imagen(this.lblSalir, "/Img/salir.png");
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
    private javax.swing.JComboBox<String> cmbYear;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JLabel lblHistorial1;
    private javax.swing.JLabel lblSalir;
    private javax.swing.JLabel lblTotal;
    private javax.swing.JTable tablaBoletos;
    private javax.swing.JTable tablaDetalle;
    private javax.swing.JTable tablaPartidos;
    private javax.swing.JPanel txtName;
    // End of variables declaration//GEN-END:variables
}
