package retrogamingmanager;


/**
 *
 * @author LENOVO
 */

import javax.swing.table.DefaultTableModel;
import javax.swing.JOptionPane;

public class VentanaNuevaOrden extends javax.swing.JFrame {
    private DefaultTableModel modelo;

    

    
    private GestionJuguetes gestionJuguetes;
    private GestionServicios gestionServicios;
    private GestionPaquetes gestionPaquetes;
    private GestionClientes gestionClientes;
    private GestionOrdenVenta gestionOrdenVenta;
    private LineaDeOrden[] detalles = new LineaDeOrden[100];
    private int contadorDetalles = 0;
    private String dniVendedor = "";

    public VentanaNuevaOrden() {
        initComponents();
        modelo = (DefaultTableModel) tblDetalleOrden.getModel();
    }

    
    public VentanaNuevaOrden(GestionJuguetes gj, GestionServicios gs, GestionPaquetes gp, GestionClientes gc, GestionOrdenVenta go) {
        this();

        gestionJuguetes = gj;
        gestionServicios = gs;
        gestionPaquetes = gp;
        gestionClientes = gc;
        gestionOrdenVenta = go;


        txtNumeroOrden.setText("" + (gestionOrdenVenta.getContador() + 1));
        txtTotal.setText("0.00");
    }
    
    public VentanaNuevaOrden(GestionJuguetes gj, GestionServicios gs, GestionPaquetes gp, GestionClientes gc, GestionOrdenVenta go, String dniVendedor) {
        this(gj, gs, gp, gc, go);
        this.dniVendedor = dniVendedor;
    }
    
    private void actualizarTabla() {

        modelo.setNumRows(0);
        double total = 0;

        for (int i = 0; i < contadorDetalles; i++) {
            LineaDeOrden d = detalles[i];

            Object[] fila = {
                d.getTipo(),
                d.getCodigo(),
                d.getNombre(),
                d.getCantidad(),
                String.format("%.2f", d.getImporte())
            };
            modelo.addRow(fila);

            total += d.getImporte();
        }

        txtCodigoQuitar.setText("");
        txtTotal.setText(String.format("%.2f", total));
    }
    
    private void limpiarCampos() {

        txtDniCliente.setText("");


        txtDiaEntrega.setText("DD");
        txtMesEntrega.setText("MM");
        txtAnioEntrega.setText("AAAA");
        txtHoraEntrega.setText("HH");
        txtMinutoEntrega.setText("MM");


        txtProducto.setText("");
        txtCantidad.setText("");

        for (int i = 0; i < contadorDetalles; i++) {
            detalles[i] = null;
        }

        contadorDetalles = 0;

        actualizarTabla();

        if (gestionOrdenVenta != null) {
            txtNumeroOrden.setText("" + (gestionOrdenVenta.getContador() + 1));
        }

    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        btnVolver = new javax.swing.JButton();
        pnlContenido = new javax.swing.JPanel();
        lblTitulo = new javax.swing.JLabel();
        lblNumeroOrden = new javax.swing.JLabel();
        txtNumeroOrden = new javax.swing.JTextField();
        txtDniCliente = new javax.swing.JTextField();
        lblDniCliente = new javax.swing.JLabel();
        lblTipoOrden = new javax.swing.JLabel();
        lblTipoEntrega = new javax.swing.JLabel();
        lblFechaHora = new javax.swing.JLabel();
        txtDiaEntrega = new javax.swing.JTextField();
        txtMesEntrega = new javax.swing.JTextField();
        txtAnioEntrega = new javax.swing.JTextField();
        txtHoraEntrega = new javax.swing.JTextField();
        txtMinutoEntrega = new javax.swing.JTextField();
        lblAgregarProducto = new javax.swing.JLabel();
        lblTipoProducto = new javax.swing.JLabel();
        cboTipoProducto = new javax.swing.JComboBox<>();
        btnAgregarProducto = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblDetalleOrden = new javax.swing.JTable();
        lblCodigoQuitar = new javax.swing.JLabel();
        txtCodigoQuitar = new javax.swing.JTextField();
        btnQuitarComponente = new javax.swing.JButton();
        btnRegistrarOrden = new javax.swing.JButton();
        btnLimpiar = new javax.swing.JButton();
        txtProducto = new javax.swing.JTextField();
        cboTipoOrden = new javax.swing.JComboBox<>();
        cboTipoEntrega = new javax.swing.JComboBox<>();
        txtCantidad = new javax.swing.JTextField();
        lblCantidad = new javax.swing.JLabel();
        lblTotal = new javax.swing.JLabel();
        txtTotal = new javax.swing.JTextField();
        lblSelleccionarProducto = new javax.swing.JLabel();
        lblFondo = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setResizable(false);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        btnVolver.setBackground(new java.awt.Color(46, 38, 12));
        btnVolver.setFont(new java.awt.Font("Century Gothic", 1, 13)); // NOI18N
        btnVolver.setForeground(new java.awt.Color(255, 255, 255));
        btnVolver.setText("Volver");
        btnVolver.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnVolver.setOpaque(true);
        btnVolver.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnVolverActionPerformed(evt);
            }
        });
        getContentPane().add(btnVolver, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 660, 110, 28));

        pnlContenido.setOpaque(false);
        pnlContenido.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblTitulo.setFont(new java.awt.Font("Century Gothic", 1, 18)); // NOI18N
        lblTitulo.setForeground(new java.awt.Color(255, 255, 255));
        lblTitulo.setText("Nueva orden de venta / apartado");
        pnlContenido.add(lblTitulo, new org.netbeans.lib.awtextra.AbsoluteConstraints(36, 22, 633, 26));

        lblNumeroOrden.setFont(new java.awt.Font("Century Gothic", 0, 13)); // NOI18N
        lblNumeroOrden.setForeground(new java.awt.Color(255, 255, 255));
        lblNumeroOrden.setText("N.° de orden");
        pnlContenido.add(lblNumeroOrden, new org.netbeans.lib.awtextra.AbsoluteConstraints(207, 63, 136, 20));

        txtNumeroOrden.setEditable(false);
        txtNumeroOrden.setBackground(new java.awt.Color(251, 237, 197));
        txtNumeroOrden.setFont(new java.awt.Font("Century Gothic", 0, 13)); // NOI18N
        txtNumeroOrden.setForeground(new java.awt.Color(23, 20, 13));
        txtNumeroOrden.setDisabledTextColor(new java.awt.Color(23, 20, 13));
        pnlContenido.add(txtNumeroOrden, new org.netbeans.lib.awtextra.AbsoluteConstraints(207, 86, 136, 28));

        txtDniCliente.setBackground(new java.awt.Color(251, 237, 197));
        txtDniCliente.setFont(new java.awt.Font("Century Gothic", 0, 13)); // NOI18N
        txtDniCliente.setForeground(new java.awt.Color(23, 20, 13));
        txtDniCliente.setDisabledTextColor(new java.awt.Color(23, 20, 13));
        pnlContenido.add(txtDniCliente, new org.netbeans.lib.awtextra.AbsoluteConstraints(36, 86, 157, 28));

        lblDniCliente.setFont(new java.awt.Font("Century Gothic", 0, 13)); // NOI18N
        lblDniCliente.setForeground(new java.awt.Color(255, 255, 255));
        lblDniCliente.setText("DNI del cliente");
        pnlContenido.add(lblDniCliente, new org.netbeans.lib.awtextra.AbsoluteConstraints(36, 63, 157, 20));

        lblTipoOrden.setFont(new java.awt.Font("Century Gothic", 0, 13)); // NOI18N
        lblTipoOrden.setForeground(new java.awt.Color(255, 255, 255));
        lblTipoOrden.setText("Tipo de orden");
        pnlContenido.add(lblTipoOrden, new org.netbeans.lib.awtextra.AbsoluteConstraints(36, 127, 157, 20));

        lblTipoEntrega.setFont(new java.awt.Font("Century Gothic", 0, 13)); // NOI18N
        lblTipoEntrega.setForeground(new java.awt.Color(255, 255, 255));
        lblTipoEntrega.setText("Tipo de entrega");
        pnlContenido.add(lblTipoEntrega, new org.netbeans.lib.awtextra.AbsoluteConstraints(207, 127, 136, 20));

        lblFechaHora.setFont(new java.awt.Font("Century Gothic", 0, 13)); // NOI18N
        lblFechaHora.setForeground(new java.awt.Color(255, 255, 255));
        lblFechaHora.setText("Entrega: día, mes, año / hora, minuto");
        pnlContenido.add(lblFechaHora, new org.netbeans.lib.awtextra.AbsoluteConstraints(379, 63, 290, 20));

        txtDiaEntrega.setBackground(new java.awt.Color(251, 237, 197));
        txtDiaEntrega.setFont(new java.awt.Font("Century Gothic", 0, 13)); // NOI18N
        txtDiaEntrega.setForeground(new java.awt.Color(23, 20, 13));
        txtDiaEntrega.setText("DD");
        txtDiaEntrega.setDisabledTextColor(new java.awt.Color(23, 20, 13));
        pnlContenido.add(txtDiaEntrega, new org.netbeans.lib.awtextra.AbsoluteConstraints(379, 86, 55, 28));

        txtMesEntrega.setBackground(new java.awt.Color(251, 237, 197));
        txtMesEntrega.setFont(new java.awt.Font("Century Gothic", 0, 13)); // NOI18N
        txtMesEntrega.setForeground(new java.awt.Color(23, 20, 13));
        txtMesEntrega.setText("MM");
        txtMesEntrega.setDisabledTextColor(new java.awt.Color(23, 20, 13));
        pnlContenido.add(txtMesEntrega, new org.netbeans.lib.awtextra.AbsoluteConstraints(443, 86, 55, 28));

        txtAnioEntrega.setBackground(new java.awt.Color(251, 237, 197));
        txtAnioEntrega.setFont(new java.awt.Font("Century Gothic", 0, 13)); // NOI18N
        txtAnioEntrega.setForeground(new java.awt.Color(23, 20, 13));
        txtAnioEntrega.setText("AAAA");
        txtAnioEntrega.setDisabledTextColor(new java.awt.Color(23, 20, 13));
        pnlContenido.add(txtAnioEntrega, new org.netbeans.lib.awtextra.AbsoluteConstraints(507, 86, 81, 28));

        txtHoraEntrega.setBackground(new java.awt.Color(251, 237, 197));
        txtHoraEntrega.setFont(new java.awt.Font("Century Gothic", 0, 13)); // NOI18N
        txtHoraEntrega.setForeground(new java.awt.Color(23, 20, 13));
        txtHoraEntrega.setText("HH");
        txtHoraEntrega.setDisabledTextColor(new java.awt.Color(23, 20, 13));
        pnlContenido.add(txtHoraEntrega, new org.netbeans.lib.awtextra.AbsoluteConstraints(470, 120, 55, 28));

        txtMinutoEntrega.setBackground(new java.awt.Color(251, 237, 197));
        txtMinutoEntrega.setFont(new java.awt.Font("Century Gothic", 0, 13)); // NOI18N
        txtMinutoEntrega.setForeground(new java.awt.Color(23, 20, 13));
        txtMinutoEntrega.setText("MM");
        txtMinutoEntrega.setDisabledTextColor(new java.awt.Color(23, 20, 13));
        pnlContenido.add(txtMinutoEntrega, new org.netbeans.lib.awtextra.AbsoluteConstraints(530, 120, 55, 28));

        lblAgregarProducto.setFont(new java.awt.Font("Century Gothic", 0, 13)); // NOI18N
        lblAgregarProducto.setForeground(new java.awt.Color(255, 255, 255));
        lblAgregarProducto.setText("Agregar productos a la orden");
        pnlContenido.add(lblAgregarProducto, new org.netbeans.lib.awtextra.AbsoluteConstraints(36, 211, 633, 22));

        lblTipoProducto.setFont(new java.awt.Font("Century Gothic", 0, 13)); // NOI18N
        lblTipoProducto.setForeground(new java.awt.Color(255, 255, 255));
        lblTipoProducto.setText("Tipo de producto");
        pnlContenido.add(lblTipoProducto, new org.netbeans.lib.awtextra.AbsoluteConstraints(36, 241, 140, 20));

        cboTipoProducto.setBackground(new java.awt.Color(251, 237, 197));
        cboTipoProducto.setFont(new java.awt.Font("Century Gothic", 0, 13)); // NOI18N
        cboTipoProducto.setForeground(new java.awt.Color(23, 20, 13));
        cboTipoProducto.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Seleccione...", "Juguete", "Servicio", "Paquete" }));
        pnlContenido.add(cboTipoProducto, new org.netbeans.lib.awtextra.AbsoluteConstraints(36, 264, 140, 28));

        btnAgregarProducto.setBackground(new java.awt.Color(25, 24, 22));
        btnAgregarProducto.setFont(new java.awt.Font("Century Gothic", 1, 13)); // NOI18N
        btnAgregarProducto.setForeground(new java.awt.Color(255, 255, 255));
        btnAgregarProducto.setText("Agregar producto");
        btnAgregarProducto.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnAgregarProducto.setOpaque(true);
        btnAgregarProducto.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAgregarProductoActionPerformed(evt);
            }
        });
        pnlContenido.add(btnAgregarProducto, new org.netbeans.lib.awtextra.AbsoluteConstraints(535, 264, 134, 28));

        tblDetalleOrden.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(87, 74, 55)));
        tblDetalleOrden.setRowHeight(24);
        tblDetalleOrden.setFillsViewportHeight(true);
        tblDetalleOrden.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        tblDetalleOrden.setSelectionForeground(new java.awt.Color(23, 20, 13));
        tblDetalleOrden.setSelectionBackground(new java.awt.Color(253, 216, 24));
        tblDetalleOrden.setGridColor(new java.awt.Color(57, 49, 38));
        tblDetalleOrden.setBackground(new java.awt.Color(25, 24, 22));
        tblDetalleOrden.setForeground(new java.awt.Color(255, 255, 255));
        tblDetalleOrden.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Tipo", "Código", "Nombre", "Cantidad", "Importe"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblDetalleOrden.getTableHeader().setBackground(new java.awt.Color(25, 24, 22));
        tblDetalleOrden.getTableHeader().setForeground(new java.awt.Color(255, 255, 255));
        tblDetalleOrden.getTableHeader().setFont(new java.awt.Font("Century Gothic", 1, 12));
        jScrollPane1.setViewportView(tblDetalleOrden);

        pnlContenido.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(36, 309, 633, 208));

        lblCodigoQuitar.setFont(new java.awt.Font("Century Gothic", 0, 13)); // NOI18N
        lblCodigoQuitar.setForeground(new java.awt.Color(255, 255, 255));
        lblCodigoQuitar.setText("Código a quitar");
        pnlContenido.add(lblCodigoQuitar, new org.netbeans.lib.awtextra.AbsoluteConstraints(36, 530, 103, 28));

        txtCodigoQuitar.setBackground(new java.awt.Color(251, 237, 197));
        txtCodigoQuitar.setFont(new java.awt.Font("Century Gothic", 0, 13)); // NOI18N
        txtCodigoQuitar.setForeground(new java.awt.Color(23, 20, 13));
        txtCodigoQuitar.setDisabledTextColor(new java.awt.Color(23, 20, 13));
        pnlContenido.add(txtCodigoQuitar, new org.netbeans.lib.awtextra.AbsoluteConstraints(145, 530, 94, 28));

        btnQuitarComponente.setBackground(new java.awt.Color(25, 24, 22));
        btnQuitarComponente.setFont(new java.awt.Font("Century Gothic", 1, 13)); // NOI18N
        btnQuitarComponente.setForeground(new java.awt.Color(255, 255, 255));
        btnQuitarComponente.setText("Quitar componente");
        btnQuitarComponente.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnQuitarComponente.setOpaque(true);
        btnQuitarComponente.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnQuitarComponenteActionPerformed(evt);
            }
        });
        pnlContenido.add(btnQuitarComponente, new org.netbeans.lib.awtextra.AbsoluteConstraints(253, 530, 151, 28));

        btnRegistrarOrden.setBackground(new java.awt.Color(253, 216, 24));
        btnRegistrarOrden.setFont(new java.awt.Font("Century Gothic", 1, 13)); // NOI18N
        btnRegistrarOrden.setForeground(new java.awt.Color(23, 20, 13));
        btnRegistrarOrden.setText("Registrar orden");
        btnRegistrarOrden.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnRegistrarOrden.setOpaque(true);
        btnRegistrarOrden.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegistrarOrdenActionPerformed(evt);
            }
        });
        pnlContenido.add(btnRegistrarOrden, new org.netbeans.lib.awtextra.AbsoluteConstraints(219, 586, 128, 30));

        btnLimpiar.setBackground(new java.awt.Color(25, 24, 22));
        btnLimpiar.setFont(new java.awt.Font("Century Gothic", 1, 13)); // NOI18N
        btnLimpiar.setForeground(new java.awt.Color(255, 255, 255));
        btnLimpiar.setText("Limpiar");
        btnLimpiar.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnLimpiar.setOpaque(true);
        btnLimpiar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimpiarActionPerformed(evt);
            }
        });
        pnlContenido.add(btnLimpiar, new org.netbeans.lib.awtextra.AbsoluteConstraints(359, 586, 128, 30));

        txtProducto.setBackground(new java.awt.Color(251, 237, 197));
        txtProducto.setFont(new java.awt.Font("Century Gothic", 0, 13)); // NOI18N
        txtProducto.setForeground(new java.awt.Color(23, 20, 13));
        pnlContenido.add(txtProducto, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 264, 245, 28));

        cboTipoOrden.setBackground(new java.awt.Color(251, 237, 197));
        cboTipoOrden.setFont(new java.awt.Font("Century Gothic", 0, 13)); // NOI18N
        cboTipoOrden.setForeground(new java.awt.Color(23, 20, 13));
        cboTipoOrden.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Seleccione...", "Venta", "Apartado" }));
        pnlContenido.add(cboTipoOrden, new org.netbeans.lib.awtextra.AbsoluteConstraints(36, 150, 157, 28));

        cboTipoEntrega.setBackground(new java.awt.Color(251, 237, 197));
        cboTipoEntrega.setFont(new java.awt.Font("Century Gothic", 0, 13)); // NOI18N
        cboTipoEntrega.setForeground(new java.awt.Color(23, 20, 13));
        cboTipoEntrega.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Seleccione...", "Tienda", "Delivery" }));
        pnlContenido.add(cboTipoEntrega, new org.netbeans.lib.awtextra.AbsoluteConstraints(207, 150, 136, 28));

        txtCantidad.setBackground(new java.awt.Color(251, 237, 197));
        txtCantidad.setFont(new java.awt.Font("Century Gothic", 0, 13)); // NOI18N
        txtCantidad.setForeground(new java.awt.Color(23, 20, 13));
        txtCantidad.setDisabledTextColor(new java.awt.Color(23, 20, 13));
        pnlContenido.add(txtCantidad, new org.netbeans.lib.awtextra.AbsoluteConstraints(449, 264, 72, 28));

        lblCantidad.setFont(new java.awt.Font("Century Gothic", 0, 13)); // NOI18N
        lblCantidad.setForeground(new java.awt.Color(255, 255, 255));
        lblCantidad.setText("Cantidad");
        pnlContenido.add(lblCantidad, new org.netbeans.lib.awtextra.AbsoluteConstraints(449, 241, 72, 20));

        lblTotal.setFont(new java.awt.Font("Century Gothic", 0, 13)); // NOI18N
        lblTotal.setForeground(new java.awt.Color(255, 255, 255));
        lblTotal.setText("Productos (S/):");
        pnlContenido.add(lblTotal, new org.netbeans.lib.awtextra.AbsoluteConstraints(448, 530, 110, 28));

        txtTotal.setEditable(false);
        txtTotal.setBackground(new java.awt.Color(251, 237, 197));
        txtTotal.setFont(new java.awt.Font("Century Gothic", 0, 13)); // NOI18N
        txtTotal.setForeground(new java.awt.Color(23, 20, 13));
        txtTotal.setDisabledTextColor(new java.awt.Color(23, 20, 13));
        pnlContenido.add(txtTotal, new org.netbeans.lib.awtextra.AbsoluteConstraints(564, 530, 105, 28));

        lblSelleccionarProducto.setFont(new java.awt.Font("Century Gothic", 0, 13)); // NOI18N
        lblSelleccionarProducto.setForeground(new java.awt.Color(255, 255, 255));
        lblSelleccionarProducto.setText("Código o nombre del paquete");
        pnlContenido.add(lblSelleccionarProducto, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 241, 245, 20));

        getContentPane().add(pnlContenido, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 705, 660));

        lblFondo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/bg-vertical.png"))); // NOI18N
        getContentPane().add(lblFondo, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 705, 710));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnQuitarComponenteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnQuitarComponenteActionPerformed
        int cantidadFilas = contadorDetalles;
        if (cantidadFilas == 0) {
            JOptionPane.showMessageDialog(this, "No hay componentes para quitar.");
            return;
        }
        String entrada = txtCodigoQuitar.getText();
        if (entrada.equals("")) {
            JOptionPane.showMessageDialog(this, "Ingresa el código del componente.");
            return;
        }

        int fila = -1;
        for (int i = 0; i < cantidadFilas; i++) {
            String tipo = detalles[i].getTipo();
            String codigo = detalles[i].getCodigo();
            if (entrada.equals(codigo) || entrada.equals(tipo + ": " + codigo)) {
                if (fila >= 0) {
                    JOptionPane.showMessageDialog(this,
                            "El código coincide con varios componentes. Escribe el tipo y el código. Ejemplo: Servicio: X01.");
                    return;
                }
                fila = i;
            }
        }

        if (fila < 0) {
            JOptionPane.showMessageDialog(this, "No se encontró un componente con ese código.");
            return;
        }

        for (int i = fila; i < contadorDetalles - 1; i++) {
            detalles[i] = detalles[i + 1];
        }

        detalles[contadorDetalles - 1] = null;
        contadorDetalles--;

        actualizarTabla();

        JOptionPane.showMessageDialog(this, "Producto quitado correctamente.");
    }//GEN-LAST:event_btnQuitarComponenteActionPerformed

    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarActionPerformed
        limpiarCampos();
    }//GEN-LAST:event_btnLimpiarActionPerformed

    private void btnAgregarProductoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgregarProductoActionPerformed
        String tipo = (String) cboTipoProducto.getSelectedItem();
        if (gestionJuguetes == null || gestionServicios == null || gestionPaquetes == null) {
            return;
        }
        String identificador = txtProducto.getText();
        if ("Seleccione...".equals(tipo)) {
            JOptionPane.showMessageDialog(this, "Debe seleccionar un tipo de producto.");
            return;
        }
        if (identificador.equals("")) {
            JOptionPane.showMessageDialog(this, "Ingrese el código o nombre del producto.");
            return;
        }

        int cantidad = Integer.parseInt(txtCantidad.getText());
        if (cantidad <= 0) {
            JOptionPane.showMessageDialog(this, "Ingrese una cantidad entera mayor a cero.");
            return;
        }
        if (contadorDetalles == detalles.length) {
            JOptionPane.showMessageDialog(this, "No se pueden agregar más productos.");
            return;
        }

        LineaDeOrden detalle = leerProducto(tipo, identificador, cantidad);
        if (detalle == null) {
            return;
        }
        String error = detalle.validarDatos();
        if (error != null) {
            JOptionPane.showMessageDialog(this, error);
            return;
        }
        for (int i = 0; i < contadorDetalles; i++) {
            if (detalles[i].getTipo().equals(tipo) && detalles[i].getCodigo().equals(detalle.getCodigo())) {
                JOptionPane.showMessageDialog(this, "El producto ya está agregado a la orden.");
                return;
            }
        }

        detalles[contadorDetalles] = detalle;
        contadorDetalles++;
        actualizarTabla();
        txtProducto.setText("");
        txtCantidad.setText("");
    }//GEN-LAST:event_btnAgregarProductoActionPerformed

    private LineaDeOrden leerProducto(String tipo, String identificador, int cantidad) {
        if ("Juguete".equals(tipo)) {
            Juguete juguete = gestionJuguetes.buscar(identificador);
            if (juguete != null && "Disponible".equals(juguete.getEstado()) && cantidad <= juguete.getStock()) {
                return new LineaDeOrden(tipo, juguete.getCodigo(), juguete.getNombre(),
                        juguete.calcularPrecioVenta(), cantidad, juguete.getCategoria());
            }
            JOptionPane.showMessageDialog(this, "El juguete no está disponible en la cantidad solicitada.");
        } else if ("Servicio".equals(tipo)) {
            ServicioAdicional servicio = gestionServicios.buscar(identificador);
            if (servicio == null) {
                JOptionPane.showMessageDialog(this, "No se encontró el servicio.");
                return null;
            }
            if (cantidad <= servicio.getStock()) {
                return new LineaDeOrden(tipo, servicio.getCodigo(), servicio.getNombre(),
                        servicio.getPrecioUnitario(), cantidad, "Sin categoría");
            }
            JOptionPane.showMessageDialog(this, "Stock insuficiente del servicio.");
        } else if ("Paquete".equals(tipo)) {
            PaquetePromocional paquete = gestionPaquetes.buscar(identificador);
            if (paquete != null) {
                return new LineaDeOrden(tipo, paquete.getNombre(), paquete.getNombre(),
                        paquete.getPrecioPromocional(), cantidad, "Sin categoría");
            }
            JOptionPane.showMessageDialog(this, "El paquete no está disponible.");
        }
        return null;
    }

    private void btnRegistrarOrdenActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegistrarOrdenActionPerformed
        if (gestionOrdenVenta == null) {
            JOptionPane.showMessageDialog(this, "Abre Nueva orden desde el menú principal.");
            return;
        }

        Fecha fecha = leerFecha(txtDiaEntrega.getText(), txtMesEntrega.getText(), txtAnioEntrega.getText());
        Hora hora = leerHora(txtHoraEntrega.getText(), txtMinutoEntrega.getText());

        LineaDeOrden[] productos = new LineaDeOrden[contadorDetalles];
        double total = 0;
        for (int i = 0; i < contadorDetalles; i++) {
            productos[i] = detalles[i];
            total += productos[i].getImporte();
        }
        int indice = gestionOrdenVenta.getContador();
        String mensaje = gestionOrdenVenta.crearOrden(total, fecha, hora, dniVendedor,
                txtDniCliente.getText(), productos, (String) cboTipoOrden.getSelectedItem(),
                (String) cboTipoEntrega.getSelectedItem());
        if (gestionOrdenVenta.getContador() > indice) {
            CuentaDeOrden cuenta = gestionOrdenVenta.obtener(indice).getCuenta();
            mensaje += String.format("%nEnvío antes del IGV: S/ %.2f%nTotal con IGV: S/ %.2f",
                    cuenta.envio, cuenta.getTotal());
            limpiarCampos();
        }
        JOptionPane.showMessageDialog(this, mensaje);
    }//GEN-LAST:event_btnRegistrarOrdenActionPerformed

    private void btnVolverActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVolverActionPerformed
        setVisible(false);
    }//GEN-LAST:event_btnVolverActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAgregarProducto;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JButton btnQuitarComponente;
    private javax.swing.JButton btnRegistrarOrden;
    private javax.swing.JButton btnVolver;
    private javax.swing.JComboBox<String> cboTipoEntrega;
    private javax.swing.JComboBox<String> cboTipoOrden;
    private javax.swing.JComboBox<String> cboTipoProducto;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblAgregarProducto;
    private javax.swing.JLabel lblCantidad;
    private javax.swing.JLabel lblCodigoQuitar;
    private javax.swing.JLabel lblDniCliente;
    private javax.swing.JLabel lblFechaHora;
    private javax.swing.JLabel lblFondo;
    private javax.swing.JLabel lblNumeroOrden;
    private javax.swing.JLabel lblSelleccionarProducto;
    private javax.swing.JLabel lblTipoEntrega;
    private javax.swing.JLabel lblTipoOrden;
    private javax.swing.JLabel lblTipoProducto;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JLabel lblTotal;
    private javax.swing.JPanel pnlContenido;
    private javax.swing.JTable tblDetalleOrden;
    private javax.swing.JTextField txtAnioEntrega;
    private javax.swing.JTextField txtCantidad;
    private javax.swing.JTextField txtCodigoQuitar;
    private javax.swing.JTextField txtDiaEntrega;
    private javax.swing.JTextField txtDniCliente;
    private javax.swing.JTextField txtHoraEntrega;
    private javax.swing.JTextField txtMesEntrega;
    private javax.swing.JTextField txtMinutoEntrega;
    private javax.swing.JTextField txtNumeroOrden;
    private javax.swing.JTextField txtProducto;
    private javax.swing.JTextField txtTotal;
    // End of variables declaration//GEN-END:variables


    public Fecha leerFecha(String dia, String mes, String anio) {
        return new Fecha(Integer.parseInt(anio), Integer.parseInt(mes), Integer.parseInt(dia));
    }

    public Hora leerHora(String hora, String minuto) {
        return new Hora(Integer.parseInt(hora), Integer.parseInt(minuto));
    }
}
