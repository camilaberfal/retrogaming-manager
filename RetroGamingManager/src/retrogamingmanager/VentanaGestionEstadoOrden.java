package retrogamingmanager;


import javax.swing.JFrame;

import java.time.LocalDateTime;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author camila
 */
public class VentanaGestionEstadoOrden extends javax.swing.JFrame {

    private MenuPrincipal menuPrincipal;

    private GestionEstadoOrden gestion;
    private Empleados empleado;
    private DefaultTableModel modeloOrdenes;
    private DefaultTableModel modeloHistorial;

    private void mostrarComprobante(JFrame ventana) {
        if (menuPrincipal == null) {
            ventana.setVisible(true);
        } else {
            menuPrincipal.abrirVentana(ventana);
        }
    }

    public void setMenuPrincipal(MenuPrincipal menuPrincipal) {
        this.menuPrincipal = menuPrincipal;
    }

    public VentanaGestionEstadoOrden(GestionEstadoOrden gestion, Empleados empleado) {
        this.gestion = gestion;
        this.empleado = empleado;
        initComponents();
        modeloOrdenes = (DefaultTableModel) tblOrdenes.getModel();
        modeloHistorial = (DefaultTableModel) tblHistorial.getModel();

        actualizarAcciones();
        mostrarOrdenes();
        setLocationRelativeTo(null);
    }

    private Object accionElegida;

    private void actualizarAcciones() {
        boolean vendedor = "Vendedor".equals(empleado.getRol());
        boolean almacenero = "Almacenero".equals(empleado.getRol());

        btnAdelanto.setVisible(vendedor);
        btnCancelacion.setVisible(vendedor);
        btnVerificar.setVisible(almacenero);
        btnFinalizacion.setVisible(almacenero);
        btnHistorial.setVisible(true);
        btnEjecutar.setEnabled(true);
    }

    private void mostrarOrdenes() {
        scrEstadoOrden.setVisible(true);
        scrHistorial.setVisible(false);
        modeloOrdenes.setNumRows(0);

        for (int i = 0; i < gestion.getContador(); i++) {
            OrdenVenta orden = gestion.obtener(i);
            Object[] fila = {
                orden.getNumero(),
                orden.getEstado(),
                orden.getEstadoJuguetes(),
                orden.getFechaEntrega().mostrarFecha(),
                orden.getHoraEntrega().mostrarHora(),
                String.format("%.2f", orden.getTotal()),
                String.format("%.2f", orden.getAdelanto()),
                orden.getResultadoAdelanto()
            };
            modeloOrdenes.addRow(fila);
        }
    }

    private void mostrarHistorial(int numero) {
        scrEstadoOrden.setVisible(false);
        scrHistorial.setVisible(true);
        modeloHistorial.setNumRows(0);

        Object[] inicio = {numero, "Pendiente", "", ""};
        modeloHistorial.addRow(inicio);
        Cambio[] cambios = gestion.verHistorial(numero);
        for (int i = 0; i < cambios.length; i++) {
            Object[] fila = {
                numero,
                cambios[i].getEstado(),
                cambios[i].getEmpleado(),
                cambios[i].getAccion()
            };
            modeloHistorial.addRow(fila);
        }
    }

    private void ejecutar() {
        int numero = Integer.parseInt(txtNumeroCorrelativo.getText());
        if (numero <= 0) {
            JOptionPane.showMessageDialog(this, "Ingresa un número de orden válido.");
            return;
        }

        int indice = gestion.buscar(numero);
        if (indice == -1) {
            JOptionPane.showMessageDialog(this, "No se encontró la orden.");
            return;
        }

        if (accionElegida == btnHistorial) {
            mostrarHistorial(numero);
            return;
        }
        if (accionElegida == btnComprobante) {
            mostrarComprobante(gestion.obtener(indice));
            return;
        }
        if (accionElegida == btnCancelacion) {
            cancelar(gestion.obtener(indice));
            return;
        }

        String mensaje;
        if (accionElegida == btnAdelanto) {
            mensaje = gestion.confirmarAdelanto(numero, empleado);
        } else if (accionElegida == btnVerificar) {
            mensaje = gestion.verificarProducto(numero, empleado);
            actualizarInventario();
        } else if (accionElegida == btnFinalizacion) {
            finalizarYFacturar(gestion.obtener(indice));
            return;
        } else {
            JOptionPane.showMessageDialog(this, "Selecciona una acción.");
            return;
        }

        mostrarOrdenes();
        JOptionPane.showMessageDialog(this, mensaje);
    }

    private void mostrarComprobante(OrdenVenta orden) {
        Comprobante comprobante = gestion.getFacturacion().buscarComprobante(orden.getNumero());
        if (comprobante != null) {
            mostrarComprobante(new VentanaFacturacion(comprobante.getTipo(), comprobante.obtenerResumenParaPantalla()));
        } else if ("Cancelada".equals(orden.getEstado())) {
            String[] resumen = {"Orden N.° " + orden.getNumero(), "Estado: Cancelada",
                String.format("Adelanto registrado: S/ %.2f", orden.getAdelanto()), orden.getResultadoAdelanto()};
            mostrarComprobante(new VentanaFacturacion("Constancia de cancelación", resumen));
        } else {
            JOptionPane.showMessageDialog(this, "La orden todavía no tiene un comprobante emitido.");
        }
    }

    private void finalizarYFacturar(OrdenVenta orden) {
        if (!"Almacenero".equals(empleado.getRol())) {
            return;
        }
        if (!"Finalizada".equals(orden.getEstado())) {
            String mensaje = gestion.registrarFinalizacion(orden.getNumero(), empleado);
            if (!"Finalizada".equals(orden.getEstado())) {
                JOptionPane.showMessageDialog(this, mensaje);
                return;
            }
        }

        mostrarOrdenes();
        actualizarInventario();
        FacturacionAutomatica facturacion = gestion.getFacturacion();
        if (facturacion.tieneComprobante(orden.getNumero())) {
            mostrarComprobante(orden);
            return;
        }
        CuentaVenta cuenta = orden.getCuenta();
        mostrarComprobante(new VentanaFacturacion(facturacion, cuenta));
    }

    private void actualizarInventario() {
        if (menuPrincipal != null) {
            menuPrincipal.actualizarInventario();
        }
    }

    private void cancelar(OrdenVenta orden) {
        if (orden.getEstado().equals("Cancelada") || orden.getEstado().equals("Finalizada")) {
            JOptionPane.showMessageDialog(this, "La orden ya está cerrada.");
            return;
        }

        LocalDateTime ahora = LocalDateTime.now();
        Fecha fecha = new Fecha(ahora.toLocalDate());
        Hora hora = new Hora(ahora.getHour(), ahora.getMinute());
        String mensaje = gestion.registrarCancelacion(orden.getNumero(), empleado, fecha, hora);
        mostrarOrdenes();
        actualizarInventario();
        JOptionPane.showMessageDialog(this, mensaje, "Cancelación", JOptionPane.INFORMATION_MESSAGE);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jCheckBoxMenuItem1 = new javax.swing.JCheckBoxMenuItem();
        buttonGroup1 = new javax.swing.ButtonGroup();
        tblHistorial = new javax.swing.JTable();
        pnlOrdenes = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        pnlTabla = new javax.swing.JPanel();
        scrEstadoOrden = new javax.swing.JScrollPane();
        scrHistorial = new javax.swing.JScrollPane();
        tblOrdenes = new javax.swing.JTable();
        pnlFormulario = new javax.swing.JPanel();
        jLabel8 = new javax.swing.JLabel();
        btnVerificar = new javax.swing.JRadioButton();
        btnFinalizacion = new javax.swing.JRadioButton();
        btnHistorial = new javax.swing.JRadioButton();
        btnComprobante = new javax.swing.JRadioButton();
        jSeparator1 = new javax.swing.JSeparator();
        btnEjecutar = new javax.swing.JButton();
        txtNumeroCorrelativo = new javax.swing.JTextField();
        txtNumeroCorrelativo.setBackground(new java.awt.Color(251, 237, 197));
        txtNumeroCorrelativo.setFont(new java.awt.Font("Century Gothic", 0, 13)); // NOI18N
        txtNumeroCorrelativo.setForeground(new java.awt.Color(23, 20, 13));
        btnAdelanto = new javax.swing.JRadioButton();
        btnCancelacion = new javax.swing.JRadioButton();
        jLabel2 = new javax.swing.JLabel();
        btnVolver = new javax.swing.JButton();
        lblFondo = new javax.swing.JLabel();
        txtNumeroCorrelativo.setDisabledTextColor(new java.awt.Color(23, 20, 13));

        jCheckBoxMenuItem1.setSelected(true);
        jCheckBoxMenuItem1.setText("jCheckBoxMenuItem1");

        tblHistorial.setBackground(new java.awt.Color(25, 24, 22));
        tblHistorial.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        tblHistorial.setForeground(new java.awt.Color(255, 255, 255));
        tblHistorial.setFillsViewportHeight(true);
        tblHistorial.setGridColor(new java.awt.Color(57, 49, 38));
        tblHistorial.setRowHeight(24);
        tblHistorial.setSelectionBackground(new java.awt.Color(253, 216, 24));
        tblHistorial.setSelectionForeground(new java.awt.Color(23, 20, 13));
        tblHistorial.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "N.º", "Estado", "Empleado", "Acción"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblHistorial.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_ALL_COLUMNS);

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Gestión del estado de la orden");
        setResizable(false);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        pnlOrdenes.setOpaque(false);

        jLabel1.setFont(new java.awt.Font("Century Gothic", 1, 23)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("Gestión del estado de la orden");

        tblOrdenes.setBackground(new java.awt.Color(25, 24, 22));
        tblOrdenes.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        tblOrdenes.setForeground(new java.awt.Color(255, 255, 255));
        tblOrdenes.setFillsViewportHeight(true);
        tblOrdenes.setGridColor(new java.awt.Color(57, 49, 38));
        tblOrdenes.setRowHeight(24);
        tblOrdenes.setSelectionBackground(new java.awt.Color(253, 216, 24));
        tblOrdenes.setSelectionForeground(new java.awt.Color(23, 20, 13));
        tblOrdenes.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "N.º", "Estado", "Estado de juguetes", "Fecha de entrega", "Hora", "Total (S/)", "Adelanto (S/)", "Situación del adelanto"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblOrdenes.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);
        scrEstadoOrden.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(87, 74, 55)));
        tblOrdenes.getTableHeader().setBackground(new java.awt.Color(25, 24, 22));
        tblOrdenes.getTableHeader().setForeground(new java.awt.Color(255, 255, 255));
        tblOrdenes.getTableHeader().setFont(new java.awt.Font("Century Gothic", 1, 12));
        scrEstadoOrden.setViewportView(tblOrdenes);
        scrHistorial.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(87, 74, 55)));
        tblHistorial.getTableHeader().setBackground(new java.awt.Color(25, 24, 22));
        tblHistorial.getTableHeader().setForeground(new java.awt.Color(255, 255, 255));
        tblHistorial.getTableHeader().setFont(new java.awt.Font("Century Gothic", 1, 12));
        scrHistorial.setViewportView(tblHistorial);
        if (tblOrdenes.getColumnModel().getColumnCount() > 0) {
            tblOrdenes.getColumnModel().getColumn(0).setPreferredWidth(50);
            tblOrdenes.getColumnModel().getColumn(1).setPreferredWidth(105);
            tblOrdenes.getColumnModel().getColumn(2).setPreferredWidth(115);
            tblOrdenes.getColumnModel().getColumn(3).setPreferredWidth(120);
            tblOrdenes.getColumnModel().getColumn(4).setPreferredWidth(55);
            tblOrdenes.getColumnModel().getColumn(5).setPreferredWidth(80);
            tblOrdenes.getColumnModel().getColumn(6).setPreferredWidth(95);
            tblOrdenes.getColumnModel().getColumn(7).setPreferredWidth(360);
        }

        javax.swing.GroupLayout pnlTablaLayout = new javax.swing.GroupLayout(pnlTabla);
        pnlTabla.setOpaque(false);
        pnlTabla.setLayout(pnlTablaLayout);
        pnlTablaLayout.setHorizontalGroup(
            pnlTablaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlTablaLayout.createSequentialGroup()
                .addContainerGap(15, Short.MAX_VALUE)
                .addGroup(pnlTablaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(scrEstadoOrden, javax.swing.GroupLayout.PREFERRED_SIZE, 576, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(scrHistorial, javax.swing.GroupLayout.PREFERRED_SIZE, 576, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );
        pnlTablaLayout.setVerticalGroup(
            pnlTablaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlTablaLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlTablaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(scrEstadoOrden, javax.swing.GroupLayout.DEFAULT_SIZE, 543, Short.MAX_VALUE)
                    .addComponent(scrHistorial, javax.swing.GroupLayout.DEFAULT_SIZE, 543, Short.MAX_VALUE))
                .addContainerGap())
        );

        jLabel8.setFont(new java.awt.Font("Century Gothic", 1, 16)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(255, 255, 255));
        jLabel8.setText("¿Qué realizarás?");

        buttonGroup1.add(btnVerificar);
        btnVerificar.setFont(new java.awt.Font("Century Gothic", 0, 13)); // NOI18N
        btnVerificar.setForeground(new java.awt.Color(255, 255, 255));
        btnVerificar.setOpaque(false);
        btnVerificar.setText("Verificar el producto");
        btnVerificar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnVerificarActionPerformed(evt);
            }
        });

        buttonGroup1.add(btnFinalizacion);
        btnFinalizacion.setFont(new java.awt.Font("Century Gothic", 0, 13)); // NOI18N
        btnFinalizacion.setForeground(new java.awt.Color(255, 255, 255));
        btnFinalizacion.setOpaque(false);
        btnFinalizacion.setText("Registrar finalización");
        btnFinalizacion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnFinalizacionActionPerformed(evt);
            }
        });

        buttonGroup1.add(btnHistorial);
        btnHistorial.setFont(new java.awt.Font("Century Gothic", 0, 13)); // NOI18N
        btnHistorial.setForeground(new java.awt.Color(255, 255, 255));
        btnHistorial.setOpaque(false);
        btnHistorial.setText("Ver historial de cambios");
        btnHistorial.setToolTipText("");
        btnHistorial.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnHistorialActionPerformed(evt);
            }
        });

        buttonGroup1.add(btnComprobante);
        btnComprobante.setFont(new java.awt.Font("Century Gothic", 0, 13)); // NOI18N
        btnComprobante.setForeground(new java.awt.Color(255, 255, 255));
        btnComprobante.setOpaque(false);
        btnComprobante.setText("Ver comprobante");
        btnComprobante.setToolTipText("");
        btnComprobante.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnComprobanteActionPerformed(evt);
            }
        });

        btnEjecutar.setBackground(new java.awt.Color(253, 216, 24));
        btnEjecutar.setFont(new java.awt.Font("Century Gothic", 1, 13)); // NOI18N
        btnEjecutar.setForeground(new java.awt.Color(23, 20, 13));
        btnEjecutar.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnEjecutar.setContentAreaFilled(false);
        btnEjecutar.setOpaque(true);
        btnEjecutar.setText("Ejecutar");
        btnEjecutar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEjecutarActionPerformed(evt);
            }
        });

        buttonGroup1.add(btnAdelanto);
        btnAdelanto.setFont(new java.awt.Font("Century Gothic", 0, 13)); // NOI18N
        btnAdelanto.setForeground(new java.awt.Color(255, 255, 255));
        btnAdelanto.setOpaque(false);
        btnAdelanto.setText("Confirmar adelanto");
        btnAdelanto.setToolTipText("");
        btnAdelanto.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAdelantoActionPerformed(evt);
            }
        });

        buttonGroup1.add(btnCancelacion);
        btnCancelacion.setFont(new java.awt.Font("Century Gothic", 0, 13)); // NOI18N
        btnCancelacion.setForeground(new java.awt.Color(255, 255, 255));
        btnCancelacion.setOpaque(false);
        btnCancelacion.setText("Registrar cancelación");
        btnCancelacion.setToolTipText("");
        btnCancelacion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCancelacionActionPerformed(evt);
            }
        });

        jLabel2.setFont(new java.awt.Font("Century Gothic", 0, 13)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("Número correlativo");

        javax.swing.GroupLayout pnlFormularioLayout = new javax.swing.GroupLayout(pnlFormulario);
        pnlFormulario.setBackground(new java.awt.Color(33, 29, 24));
        pnlFormulario.setLayout(pnlFormularioLayout);
        pnlFormularioLayout.setHorizontalGroup(
            pnlFormularioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlFormularioLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlFormularioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlFormularioLayout.createSequentialGroup()
                        .addGroup(pnlFormularioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btnFinalizacion, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(pnlFormularioLayout.createSequentialGroup()
                                .addGroup(pnlFormularioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 164, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(btnVerificar, javax.swing.GroupLayout.PREFERRED_SIZE, 144, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(0, 0, Short.MAX_VALUE)))
                        .addGap(2, 2, 2))
                    .addGroup(pnlFormularioLayout.createSequentialGroup()
                        .addComponent(btnHistorial, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addContainerGap())
                    .addComponent(btnComprobante, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnAdelanto, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnCancelacion, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(pnlFormularioLayout.createSequentialGroup()
                        .addGroup(pnlFormularioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(pnlFormularioLayout.createSequentialGroup()
                                .addGap(10, 10, 10)
                                .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(pnlFormularioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addComponent(btnEjecutar, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 184, Short.MAX_VALUE)
                                .addComponent(txtNumeroCorrelativo, javax.swing.GroupLayout.Alignment.LEADING))
                            .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 129, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(0, 10, Short.MAX_VALUE))))
        );
        pnlFormularioLayout.setVerticalGroup(
            pnlFormularioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlFormularioLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel8)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnVerificar)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnFinalizacion)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnHistorial)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnComprobante)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnAdelanto)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnCancelacion)
                .addGap(18, 18, 18)
                .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 6, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtNumeroCorrelativo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnEjecutar)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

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

        javax.swing.GroupLayout pnlOrdenesLayout = new javax.swing.GroupLayout(pnlOrdenes);
        pnlOrdenes.setLayout(pnlOrdenesLayout);
        pnlOrdenesLayout.setHorizontalGroup(
            pnlOrdenesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlOrdenesLayout.createSequentialGroup()
                .addGroup(pnlOrdenesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel1, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(pnlOrdenesLayout.createSequentialGroup()
                        .addGroup(pnlOrdenesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(pnlOrdenesLayout.createSequentialGroup()
                                .addGap(0, 41, Short.MAX_VALUE)
                                .addComponent(pnlTabla, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(12, 12, 12))
                            .addGroup(pnlOrdenesLayout.createSequentialGroup()
                                .addGap(17, 17, 17)
                                .addComponent(btnVolver)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                        .addComponent(pnlFormulario, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(12, 12, 12))
        );
        pnlOrdenesLayout.setVerticalGroup(
            pnlOrdenesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlOrdenesLayout.createSequentialGroup()
                .addContainerGap(14, Short.MAX_VALUE)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 86, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlOrdenesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlOrdenesLayout.createSequentialGroup()
                        .addComponent(pnlFormulario, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(pnlOrdenesLayout.createSequentialGroup()
                        .addComponent(pnlTabla, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 15, Short.MAX_VALUE)
                        .addComponent(btnVolver)
                        .addGap(14, 14, 14))))
        );

        getContentPane().add(pnlOrdenes, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 862, 717));

        lblFondo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/fondos/ordenes.png"))); // NOI18N
        getContentPane().add(lblFondo, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnHistorialActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHistorialActionPerformed
        accionElegida = btnHistorial;
    }//GEN-LAST:event_btnHistorialActionPerformed

    private void btnComprobanteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnComprobanteActionPerformed
        accionElegida = btnComprobante;
    }//GEN-LAST:event_btnComprobanteActionPerformed

    private void btnVerificarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVerificarActionPerformed
        accionElegida = btnVerificar;
        mostrarOrdenes();
    }//GEN-LAST:event_btnVerificarActionPerformed

    private void btnFinalizacionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnFinalizacionActionPerformed
        accionElegida = btnFinalizacion;
        mostrarOrdenes();
    }//GEN-LAST:event_btnFinalizacionActionPerformed

    private void btnEjecutarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEjecutarActionPerformed
        ejecutar();
    }//GEN-LAST:event_btnEjecutarActionPerformed

    private void btnAdelantoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAdelantoActionPerformed
        accionElegida = btnAdelanto;
        mostrarOrdenes();
    }//GEN-LAST:event_btnAdelantoActionPerformed

    private void btnCancelacionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelacionActionPerformed
        accionElegida = btnCancelacion;
        mostrarOrdenes();
    }//GEN-LAST:event_btnCancelacionActionPerformed

    private void btnVolverActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVolverActionPerformed
        setVisible(false);
    }//GEN-LAST:event_btnVolverActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JRadioButton btnAdelanto;
    private javax.swing.JRadioButton btnCancelacion;
    private javax.swing.JRadioButton btnComprobante;
    private javax.swing.JButton btnEjecutar;
    private javax.swing.JRadioButton btnFinalizacion;
    private javax.swing.JRadioButton btnHistorial;
    private javax.swing.JRadioButton btnVerificar;
    private javax.swing.JButton btnVolver;
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.JCheckBoxMenuItem jCheckBoxMenuItem1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JLabel lblFondo;
    private javax.swing.JPanel pnlFormulario;
    private javax.swing.JPanel pnlOrdenes;
    private javax.swing.JPanel pnlTabla;
    private javax.swing.JScrollPane scrEstadoOrden;
    private javax.swing.JScrollPane scrHistorial;
    private javax.swing.JTable tblHistorial;
    private javax.swing.JTable tblOrdenes;
    private javax.swing.JTextField txtNumeroCorrelativo;
    // End of variables declaration//GEN-END:variables

}
