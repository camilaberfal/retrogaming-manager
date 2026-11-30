package retrogamingmanager;


/**
 *
 * @author LENOVO
 */

import javax.swing.table.DefaultTableModel;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JOptionPane;

public class VentanaNuevaOrden extends javax.swing.JFrame {
    private DefaultTableModel modelo;

    

    
    private GestionJuguetes gestionJuguetes;
    private GestionServicios gestionServicios;
    private GestionPaquetes gestionPaquetes;
    private GestionClientes gestionClientes;
    private GestionOrdenVenta gestionOrdenVenta;
    private DetalleVenta[] detalles = new DetalleVenta[100];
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

        cargarCombos();

        txtNumeroOrden.setText("" + (gestionOrdenVenta.getContador() + 1));
        txtTotal.setText("0.00");
    }
    
    public VentanaNuevaOrden(GestionJuguetes gj, GestionServicios gs, GestionPaquetes gp, GestionClientes gc, GestionOrdenVenta go, String dniVendedor) {
        this(gj, gs, gp, gc, go);
        this.dniVendedor = dniVendedor;
    }
    
    private void cargarCombos() {
        String[] tipos = {"Seleccione...", "Juguete", "Servicio", "Paquete"};
        cboTipoProducto.setModel(new DefaultComboBoxModel<>(tipos));
    }

    private void cargarProductos() {
        DefaultComboBoxModel<String> opciones = new DefaultComboBoxModel<>();
        opciones.addElement("Seleccione...");

        String tipo = (String) cboTipoProducto.getSelectedItem();

        if ("Juguete".equals(tipo)) {
            for (int i = 0; i < gestionJuguetes.getContador(); i++) {
                Juguete j = gestionJuguetes.getJuguete(i);
                opciones.addElement(j.getCodigo() + " - " + j.getNombre());
            }

        } else if ("Servicio".equals(tipo)) {
            for (int i = 0; i < gestionServicios.getContador(); i++) {
                ServicioAdicional s = gestionServicios.getServicio(i);
                opciones.addElement(s.getCodigo() + " - " + s.getNombre());
            }
        } else if ("Paquete".equals(tipo)) {
            for (int i = 0; i < gestionPaquetes.getContador(); i++) {
                PaquetePromocional p = gestionPaquetes.getPaquete(i);
                opciones.addElement(p.getNombre());
            }
        }

        cboProducto.setModel(opciones);
    }

    private void actualizarTabla() {

        modelo.setNumRows(0);
        double total = 0;

        for (int i = 0; i < contadorDetalles; i++) {
            DetalleVenta d = detalles[i];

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
        lblFondo = new javax.swing.JLabel();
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
        cboProducto = new javax.swing.JComboBox<>();
        cboTipoOrden = new javax.swing.JComboBox<>();
        cboTipoEntrega = new javax.swing.JComboBox<>();
        txtCantidad = new javax.swing.JTextField();
        lblCantidad = new javax.swing.JLabel();
        lblTotal = new javax.swing.JLabel();
        txtTotal = new javax.swing.JTextField();
        lblSelleccionarProducto = new javax.swing.JLabel();
        lblTitulo.setForeground(new java.awt.Color(255, 255, 255));
        lblNumeroOrden.setForeground(new java.awt.Color(255, 255, 255));
        lblNumeroOrden.setFont(new java.awt.Font("Century Gothic", 0, 13));
        txtNumeroOrden.setBackground(new java.awt.Color(251, 237, 197));
        txtNumeroOrden.setForeground(new java.awt.Color(23, 20, 13));
        txtNumeroOrden.setFont(new java.awt.Font("Century Gothic", 0, 13));
        txtNumeroOrden.setDisabledTextColor(new java.awt.Color(23, 20, 13));
        txtDniCliente.setBackground(new java.awt.Color(251, 237, 197));
        txtDniCliente.setForeground(new java.awt.Color(23, 20, 13));
        txtDniCliente.setFont(new java.awt.Font("Century Gothic", 0, 13));
        txtDniCliente.setDisabledTextColor(new java.awt.Color(23, 20, 13));
        lblDniCliente.setForeground(new java.awt.Color(255, 255, 255));
        lblDniCliente.setFont(new java.awt.Font("Century Gothic", 0, 13));
        lblTipoOrden.setForeground(new java.awt.Color(255, 255, 255));
        lblTipoOrden.setFont(new java.awt.Font("Century Gothic", 0, 13));
        lblTipoEntrega.setForeground(new java.awt.Color(255, 255, 255));
        lblTipoEntrega.setFont(new java.awt.Font("Century Gothic", 0, 13));
        lblFechaHora.setForeground(new java.awt.Color(255, 255, 255));
        lblFechaHora.setFont(new java.awt.Font("Century Gothic", 0, 13));
        txtDiaEntrega.setBackground(new java.awt.Color(251, 237, 197));
        txtDiaEntrega.setForeground(new java.awt.Color(23, 20, 13));
        txtDiaEntrega.setFont(new java.awt.Font("Century Gothic", 0, 13));
        txtDiaEntrega.setDisabledTextColor(new java.awt.Color(23, 20, 13));
        txtMesEntrega.setBackground(new java.awt.Color(251, 237, 197));
        txtMesEntrega.setForeground(new java.awt.Color(23, 20, 13));
        txtMesEntrega.setFont(new java.awt.Font("Century Gothic", 0, 13));
        txtMesEntrega.setDisabledTextColor(new java.awt.Color(23, 20, 13));
        txtAnioEntrega.setBackground(new java.awt.Color(251, 237, 197));
        txtAnioEntrega.setForeground(new java.awt.Color(23, 20, 13));
        txtAnioEntrega.setFont(new java.awt.Font("Century Gothic", 0, 13));
        txtAnioEntrega.setDisabledTextColor(new java.awt.Color(23, 20, 13));
        txtHoraEntrega.setBackground(new java.awt.Color(251, 237, 197));
        txtHoraEntrega.setForeground(new java.awt.Color(23, 20, 13));
        txtHoraEntrega.setFont(new java.awt.Font("Century Gothic", 0, 13));
        txtHoraEntrega.setDisabledTextColor(new java.awt.Color(23, 20, 13));
        txtMinutoEntrega.setBackground(new java.awt.Color(251, 237, 197));
        txtMinutoEntrega.setForeground(new java.awt.Color(23, 20, 13));
        txtMinutoEntrega.setFont(new java.awt.Font("Century Gothic", 0, 13));
        txtMinutoEntrega.setDisabledTextColor(new java.awt.Color(23, 20, 13));
        lblAgregarProducto.setForeground(new java.awt.Color(255, 255, 255));
        lblTipoProducto.setForeground(new java.awt.Color(255, 255, 255));
        lblTipoProducto.setFont(new java.awt.Font("Century Gothic", 0, 13));
        cboTipoProducto.setBackground(new java.awt.Color(251, 237, 197));
        cboTipoProducto.setForeground(new java.awt.Color(23, 20, 13));
        cboTipoProducto.setFont(new java.awt.Font("Century Gothic", 0, 13));
        btnAgregarProducto.setBackground(new java.awt.Color(25, 24, 22));
        btnAgregarProducto.setFont(new java.awt.Font("Century Gothic", 1, 13));
        btnAgregarProducto.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnAgregarProducto.setContentAreaFilled(false);
        btnAgregarProducto.setOpaque(true);
        btnAgregarProducto.setForeground(new java.awt.Color(255, 255, 255));
        tblDetalleOrden.setForeground(new java.awt.Color(255, 255, 255));
        tblDetalleOrden.setBackground(new java.awt.Color(25, 24, 22));
        tblDetalleOrden.setGridColor(new java.awt.Color(57, 49, 38));
        tblDetalleOrden.setSelectionBackground(new java.awt.Color(253, 216, 24));
        tblDetalleOrden.setSelectionForeground(new java.awt.Color(23, 20, 13));
        tblDetalleOrden.setFont(new java.awt.Font("Century Gothic", 0, 12));
        tblDetalleOrden.setFillsViewportHeight(true);
        tblDetalleOrden.setRowHeight(24);
        lblCodigoQuitar.setForeground(new java.awt.Color(255, 255, 255));
        lblCodigoQuitar.setFont(new java.awt.Font("Century Gothic", 0, 13));
        txtCodigoQuitar.setBackground(new java.awt.Color(251, 237, 197));
        txtCodigoQuitar.setForeground(new java.awt.Color(23, 20, 13));
        txtCodigoQuitar.setFont(new java.awt.Font("Century Gothic", 0, 13));
        txtCodigoQuitar.setDisabledTextColor(new java.awt.Color(23, 20, 13));
        btnQuitarComponente.setBackground(new java.awt.Color(25, 24, 22));
        btnQuitarComponente.setFont(new java.awt.Font("Century Gothic", 1, 13));
        btnQuitarComponente.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnQuitarComponente.setContentAreaFilled(false);
        btnQuitarComponente.setOpaque(true);
        btnQuitarComponente.setForeground(new java.awt.Color(255, 255, 255));
        btnRegistrarOrden.setBackground(new java.awt.Color(253, 216, 24));
        btnRegistrarOrden.setFont(new java.awt.Font("Century Gothic", 1, 13));
        btnRegistrarOrden.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnRegistrarOrden.setContentAreaFilled(false);
        btnRegistrarOrden.setOpaque(true);
        btnRegistrarOrden.setForeground(new java.awt.Color(23, 20, 13));
        btnLimpiar.setBackground(new java.awt.Color(25, 24, 22));
        btnLimpiar.setFont(new java.awt.Font("Century Gothic", 1, 13));
        btnLimpiar.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnLimpiar.setContentAreaFilled(false);
        btnLimpiar.setOpaque(true);
        btnLimpiar.setForeground(new java.awt.Color(255, 255, 255));
        cboProducto.setBackground(new java.awt.Color(251, 237, 197));
        cboProducto.setForeground(new java.awt.Color(23, 20, 13));
        cboProducto.setFont(new java.awt.Font("Century Gothic", 0, 13));
        cboTipoOrden.setBackground(new java.awt.Color(251, 237, 197));
        cboTipoOrden.setForeground(new java.awt.Color(23, 20, 13));
        cboTipoOrden.setFont(new java.awt.Font("Century Gothic", 0, 13));
        cboTipoEntrega.setBackground(new java.awt.Color(251, 237, 197));
        cboTipoEntrega.setForeground(new java.awt.Color(23, 20, 13));
        cboTipoEntrega.setFont(new java.awt.Font("Century Gothic", 0, 13));
        txtCantidad.setBackground(new java.awt.Color(251, 237, 197));
        txtCantidad.setForeground(new java.awt.Color(23, 20, 13));
        txtCantidad.setFont(new java.awt.Font("Century Gothic", 0, 13));
        txtCantidad.setDisabledTextColor(new java.awt.Color(23, 20, 13));
        lblCantidad.setForeground(new java.awt.Color(255, 255, 255));
        lblCantidad.setFont(new java.awt.Font("Century Gothic", 0, 13));
        lblTotal.setForeground(new java.awt.Color(255, 255, 255));
        lblTotal.setFont(new java.awt.Font("Century Gothic", 0, 13));
        txtTotal.setBackground(new java.awt.Color(251, 237, 197));
        txtTotal.setForeground(new java.awt.Color(23, 20, 13));
        txtTotal.setFont(new java.awt.Font("Century Gothic", 0, 13));
        txtTotal.setDisabledTextColor(new java.awt.Color(23, 20, 13));
        lblSelleccionarProducto.setForeground(new java.awt.Color(255, 255, 255));
        lblSelleccionarProducto.setFont(new java.awt.Font("Century Gothic", 0, 13));
        jScrollPane1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(87, 74, 55)));

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setResizable(false);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        pnlContenido.setOpaque(false);

        btnVolver.setBackground(new java.awt.Color(46, 38, 12));
        btnVolver.setFont(new java.awt.Font("Century Gothic", 1, 13)); // NOI18N
        btnVolver.setForeground(new java.awt.Color(255, 255, 255));
        btnVolver.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnVolver.setContentAreaFilled(false);
        btnVolver.setOpaque(true);
        btnVolver.setText("Volver");
        btnVolver.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnVolverActionPerformed(evt);
            }
        });

        lblTitulo.setFont(new java.awt.Font("Century Gothic", 1, 18));
        lblTitulo.setText("NUEVA ORDEN DE VENTA / APARTADO");

        lblNumeroOrden.setText("N.° de orden");

        txtNumeroOrden.setEditable(false);

        lblDniCliente.setText("DNI del cliente");

        lblTipoOrden.setText("Tipo de orden");

        lblTipoEntrega.setText("Tipo de entrega");

        lblFechaHora.setText("Entrega: día, mes, año / hora, minuto");

        txtDiaEntrega.setText("DD");
        txtMesEntrega.setText("MM");
        txtAnioEntrega.setText("AAAA");

        txtHoraEntrega.setText("HH");
        txtMinutoEntrega.setText("MM");

        lblAgregarProducto.setFont(new java.awt.Font("Century Gothic", 0, 13));
        lblAgregarProducto.setText("Agregar productos a la orden");

        lblTipoProducto.setText("Tipo de producto");

        cboTipoProducto.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Seleccione..." }));
        cboTipoProducto.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cboTipoProductoActionPerformed(evt);
            }
        });

        btnAgregarProducto.setText("Agregar producto");
        btnAgregarProducto.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAgregarProductoActionPerformed(evt);
            }
        });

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

        lblCodigoQuitar.setText("Código a quitar");

        btnQuitarComponente.setText("Quitar componente");
        btnQuitarComponente.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnQuitarComponenteActionPerformed(evt);
            }
        });

        btnRegistrarOrden.setText("Registrar orden");
        btnRegistrarOrden.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegistrarOrdenActionPerformed(evt);
            }
        });

        btnLimpiar.setText("Limpiar");
        btnLimpiar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimpiarActionPerformed(evt);
            }
        });

        cboProducto.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Seleccione..." }));

        cboTipoOrden.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Seleccione...", "Venta", "Apartado" }));

        cboTipoEntrega.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Seleccione...", "Tienda", "Delivery" }));


        lblCantidad.setText("Cantidad");

        lblTotal.setText("Productos (S/):");

        txtTotal.setEditable(false);

        lblSelleccionarProducto.setText("Seleccionar producto");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(pnlContenido);
        pnlContenido.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(130, 130, 130)
                .addComponent(lblTitulo, javax.swing.GroupLayout.PREFERRED_SIZE, 360, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addGap(171, 171, 171)
                .addComponent(btnRegistrarOrden)
                .addGap(18, 18, 18)
                .addComponent(btnLimpiar, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addGap(39, 39, 39)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblCantidad, javax.swing.GroupLayout.PREFERRED_SIZE, 65, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtCantidad)
                            .addComponent(btnAgregarProducto, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jScrollPane1)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(lblCodigoQuitar)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtCodigoQuitar, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnQuitarComponente)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(lblTotal)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtTotal, javax.swing.GroupLayout.PREFERRED_SIZE, 86, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(txtDiaEntrega, javax.swing.GroupLayout.PREFERRED_SIZE, 65, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtMesEntrega, javax.swing.GroupLayout.PREFERRED_SIZE, 65, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtAnioEntrega, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(txtHoraEntrega, javax.swing.GroupLayout.PREFERRED_SIZE, 65, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtMinutoEntrega, javax.swing.GroupLayout.PREFERRED_SIZE, 65, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addGap(0, 0, Short.MAX_VALUE)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                    .addGroup(layout.createSequentialGroup()
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(lblNumeroOrden, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(txtNumeroOrden, javax.swing.GroupLayout.PREFERRED_SIZE, 240, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addGap(30, 30, 30)
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(lblDniCliente, javax.swing.GroupLayout.PREFERRED_SIZE, 93, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(txtDniCliente, javax.swing.GroupLayout.PREFERRED_SIZE, 240, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(cboTipoProducto, javax.swing.GroupLayout.PREFERRED_SIZE, 240, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(30, 30, 30)
                                        .addComponent(cboProducto, javax.swing.GroupLayout.PREFERRED_SIZE, 240, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(lblTipoProducto, javax.swing.GroupLayout.PREFERRED_SIZE, 129, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(lblSelleccionarProducto, javax.swing.GroupLayout.PREFERRED_SIZE, 147, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(107, 107, 107))))
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(lblAgregarProducto, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 196, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                                .addComponent(lblTipoOrden, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addComponent(cboTipoOrden, 0, 240, Short.MAX_VALUE))
                                            .addComponent(lblFechaHora, javax.swing.GroupLayout.PREFERRED_SIZE, 255, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addGap(30, 30, 30)
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(lblTipoEntrega, javax.swing.GroupLayout.PREFERRED_SIZE, 111, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(cboTipoEntrega, javax.swing.GroupLayout.PREFERRED_SIZE, 240, javax.swing.GroupLayout.PREFERRED_SIZE))))
                                .addGap(0, 0, Short.MAX_VALUE)))
                        .addGap(42, 42, 42))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addComponent(lblTitulo)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblNumeroOrden)
                    .addComponent(lblDniCliente))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtNumeroOrden, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtDniCliente, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblTipoOrden)
                    .addComponent(lblTipoEntrega))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cboTipoOrden, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cboTipoEntrega, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(lblFechaHora)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtDiaEntrega, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(txtMesEntrega, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(txtAnioEntrega, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtHoraEntrega, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(txtMinutoEntrega, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(lblAgregarProducto)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblTipoProducto)
                    .addComponent(lblSelleccionarProducto))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cboTipoProducto, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cboProducto, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblCantidad)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtCantidad, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnAgregarProducto)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 37, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblCodigoQuitar)
                    .addComponent(txtCodigoQuitar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnQuitarComponente)
                    .addComponent(lblTotal)
                    .addComponent(txtTotal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnRegistrarOrden)
                    .addComponent(btnLimpiar))
                .addGap(15, 15, 15))
        );

        getContentPane().add(btnVolver, new org.netbeans.lib.awtextra.AbsoluteConstraints(38, 760, 110, 28));
        getContentPane().add(pnlContenido, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 705, 752));

        lblFondo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/bg-vertical.png"))); // NOI18N
        getContentPane().add(lblFondo, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 705, 808));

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

    private void cboTipoProductoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cboTipoProductoActionPerformed
        if (gestionJuguetes != null && gestionServicios != null && gestionPaquetes != null) {
            cargarProductos();
        }
    }//GEN-LAST:event_cboTipoProductoActionPerformed

    private void btnAgregarProductoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgregarProductoActionPerformed
        String tipo = (String) cboTipoProducto.getSelectedItem();
        int indice = cboProducto.getSelectedIndex() - 1;
        if (indice < 0) {
            JOptionPane.showMessageDialog(this, "Debe seleccionar un producto.");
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

        DetalleVenta detalle = leerProducto(tipo, indice, cantidad);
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
        txtCantidad.setText("");
    }//GEN-LAST:event_btnAgregarProductoActionPerformed

    private DetalleVenta leerProducto(String tipo, int indice, int cantidad) {
        if ("Juguete".equals(tipo)) {
            Juguete juguete = gestionJuguetes.getJuguete(indice);
            if (juguete != null && "Disponible".equals(juguete.getEstado()) && cantidad <= juguete.getStock()) {
                return new DetalleVenta(tipo, juguete.getCodigo(), juguete.getNombre(),
                        juguete.calcularPrecioVenta(), cantidad, juguete.getCategoria());
            }
            JOptionPane.showMessageDialog(this, "El juguete no está disponible en la cantidad solicitada.");
        } else if ("Servicio".equals(tipo)) {
            ServicioAdicional servicio = gestionServicios.getServicio(indice);
            if (servicio != null && cantidad <= servicio.getStock()) {
                return new DetalleVenta(tipo, servicio.getCodigo(), servicio.getNombre(),
                        servicio.getPrecioUnitario(), cantidad, "Sin categoría");
            }
            JOptionPane.showMessageDialog(this, "Stock insuficiente del servicio.");
        } else if ("Paquete".equals(tipo)) {
            PaquetePromocional paquete = gestionPaquetes.getPaquete(indice);
            if (paquete != null) {
                return new DetalleVenta(tipo, paquete.getNombre(), paquete.getNombre(),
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

        DetalleVenta[] productos = new DetalleVenta[contadorDetalles];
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
            CuentaVenta cuenta = gestionOrdenVenta.obtener(indice).getCuenta();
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
    private javax.swing.JButton btnVolver;
    private javax.swing.JLabel lblFondo;
    private javax.swing.JPanel pnlContenido;
    private javax.swing.JButton btnAgregarProducto;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JButton btnQuitarComponente;
    private javax.swing.JLabel lblCodigoQuitar;
    private javax.swing.JTextField txtCodigoQuitar;
    private javax.swing.JButton btnRegistrarOrden;
    private javax.swing.JComboBox<String> cboProducto;
    private javax.swing.JComboBox<String> cboTipoEntrega;
    private javax.swing.JComboBox<String> cboTipoOrden;
    private javax.swing.JComboBox<String> cboTipoProducto;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblAgregarProducto;
    private javax.swing.JLabel lblCantidad;
    private javax.swing.JLabel lblDniCliente;
    private javax.swing.JLabel lblFechaHora;
    private javax.swing.JLabel lblNumeroOrden;
    private javax.swing.JLabel lblSelleccionarProducto;
    private javax.swing.JLabel lblTipoEntrega;
    private javax.swing.JLabel lblTipoOrden;
    private javax.swing.JLabel lblTipoProducto;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JLabel lblTotal;
    private javax.swing.JTable tblDetalleOrden;
    private javax.swing.JTextField txtCantidad;
    private javax.swing.JTextField txtDniCliente;
    private javax.swing.JTextField txtDiaEntrega;
    private javax.swing.JTextField txtMesEntrega;
    private javax.swing.JTextField txtAnioEntrega;
    private javax.swing.JTextField txtHoraEntrega;
    private javax.swing.JTextField txtMinutoEntrega;
    private javax.swing.JTextField txtNumeroOrden;
    private javax.swing.JTextField txtTotal;
    // End of variables declaration//GEN-END:variables


    public Fecha leerFecha(String dia, String mes, String anio) {
        return new Fecha(Integer.parseInt(anio), Integer.parseInt(mes), Integer.parseInt(dia));
    }

    public Hora leerHora(String hora, String minuto) {
        return new Hora(Integer.parseInt(hora), Integer.parseInt(minuto));
    }
}
