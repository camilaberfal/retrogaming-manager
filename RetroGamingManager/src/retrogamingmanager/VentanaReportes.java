package retrogamingmanager;


import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author camila
 */
public class VentanaReportes extends javax.swing.JFrame {

    private GestionReportesGerenciales gestion;
    private DefaultTableModel modeloRotacion;
    private DefaultTableModel modeloProductividad;
    private DefaultTableModel modeloClientes;
    private DefaultTableModel modeloIngresos;

    public VentanaReportes(GestionReportesGerenciales gestion) {
        this.gestion = gestion;
        initComponents();
        modeloRotacion = (DefaultTableModel) tablaRotacion.getModel();
        modeloProductividad = (DefaultTableModel) tablaProductividad.getModel();
        modeloClientes = (DefaultTableModel) tablaClientes.getModel();
        modeloIngresos = (DefaultTableModel) tablaIngresos.getModel();

        java.time.LocalDate hoy = java.time.LocalDate.now();
        txtDesdeDia.setText("" + hoy.getDayOfMonth());
        txtDesdeMes.setText("" + hoy.getMonthValue());
        txtDesdeAnio.setText("" + hoy.getYear());
        txtHastaDia.setText("" + hoy.getDayOfMonth());
        txtHastaMes.setText("" + hoy.getMonthValue());
        txtHastaAnio.setText("" + hoy.getYear());
        mostrarReportes();
        setLocationRelativeTo(null);
    }

    private void mostrarReportes() {
        Fecha desde = leerFecha(txtDesdeDia.getText(), txtDesdeMes.getText(), txtDesdeAnio.getText());
        Fecha hasta = leerFecha(txtHastaDia.getText(), txtHastaMes.getText(), txtHastaAnio.getText());
        String error = gestion.validarPeriodo(desde, hasta);
        if (error != null) {
            JOptionPane.showMessageDialog(this, error);
            return;
        }

        mostrarRotacion(gestion.generarRotacion(desde, hasta));
        mostrarProductividad(gestion.generarProductividad());
        mostrarClientes(gestion.generarClientesConMasCompras());
        mostrarIngresos(gestion.generarIngresos(desde, hasta));
    }

    private void mostrarRotacion(ReporteRotacion reporte) {
        modeloRotacion.setNumRows(0);
        for (int i = 0; i < reporte.getCantidadCategorias(); i++) {
            Object[] fila = {reporte.getCategoria(i), reporte.getUnidades(i), String.format("%.2f", reporte.getPorcentaje(i))};
            modeloRotacion.addRow(fila);
        }
    }

    private void mostrarProductividad(ReporteProductividad reporte) {
        modeloProductividad.setNumRows(0);
        for (int i = 0; i < reporte.getCantidadEmpleados(); i++) {
            Empleados empleado = reporte.obtenerEmpleado(i);
            String rol = empleado.getRol();
            if ("Vendedor".equals(rol) || "Almacenero".equals(rol)) {
                String dni = empleado.getDNI();
                String nombre = empleado.getNombres() + " " + empleado.getApellidos();
                Object[] fila = {nombre, rol, reporte.contarOrdenesRegistradas(dni),
                    reporte.contarPaquetesVerificados(dni)};
                modeloProductividad.addRow(fila);
            }
        }
    }

    private void mostrarClientes(ReporteClientes reporte) {
        modeloClientes.setNumRows(0);
        Clientes[] clientes = reporte.obtenerClientesOrdenados();
        for (int i = 0; i < clientes.length; i++) {
            Clientes cliente = clientes[i];
            String nombre = cliente.getNombres() + " " + cliente.getApellidos();
            Object[] fila = {cliente.getDNI(), nombre, cliente.getComprasFinalizadas()};
            modeloClientes.addRow(fila);
        }
    }

    private void mostrarIngresos(ReporteIngresos reporte) {
        modeloIngresos.setNumRows(0);
        String[] conceptos = {"Juguetes", "Servicios adicionales", "Paquetes promocionales", "Total"};
        double[] importes = {reporte.getJuguetes(), reporte.getServicios(), reporte.getPaquetes(), reporte.getTotal()};
        for (int i = 0; i < conceptos.length; i++) {
            Object[] fila = {conceptos[i], String.format("%.2f", importes[i])};
            modeloIngresos.addRow(fila);
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblDesde = new javax.swing.JLabel();
        txtDesdeDia = new javax.swing.JTextField();
        txtDesdeDia.setBackground(new java.awt.Color(251, 237, 197));
        txtDesdeDia.setFont(new java.awt.Font("Century Gothic", 0, 13)); // NOI18N
        txtDesdeDia.setForeground(new java.awt.Color(23, 20, 13));
        txtDesdeMes = new javax.swing.JTextField();
        txtDesdeMes.setBackground(new java.awt.Color(251, 237, 197));
        txtDesdeMes.setFont(new java.awt.Font("Century Gothic", 0, 13)); // NOI18N
        txtDesdeMes.setForeground(new java.awt.Color(23, 20, 13));
        txtDesdeAnio = new javax.swing.JTextField();
        txtDesdeAnio.setBackground(new java.awt.Color(251, 237, 197));
        txtDesdeAnio.setFont(new java.awt.Font("Century Gothic", 0, 13)); // NOI18N
        txtDesdeAnio.setForeground(new java.awt.Color(23, 20, 13));
        lblHasta = new javax.swing.JLabel();
        txtHastaDia = new javax.swing.JTextField();
        txtHastaDia.setBackground(new java.awt.Color(251, 237, 197));
        txtHastaDia.setFont(new java.awt.Font("Century Gothic", 0, 13)); // NOI18N
        txtHastaDia.setForeground(new java.awt.Color(23, 20, 13));
        txtHastaMes = new javax.swing.JTextField();
        txtHastaMes.setBackground(new java.awt.Color(251, 237, 197));
        txtHastaMes.setFont(new java.awt.Font("Century Gothic", 0, 13)); // NOI18N
        txtHastaMes.setForeground(new java.awt.Color(23, 20, 13));
        txtHastaAnio = new javax.swing.JTextField();
        txtHastaAnio.setBackground(new java.awt.Color(251, 237, 197));
        txtHastaAnio.setFont(new java.awt.Font("Century Gothic", 0, 13)); // NOI18N
        txtHastaAnio.setForeground(new java.awt.Color(23, 20, 13));
        btnGenerar = new javax.swing.JButton();
        btnCerrar = new javax.swing.JButton();
        scrollReportes = new javax.swing.JScrollPane();
        panelReportes = new javax.swing.JPanel();
        lblRotacion = new javax.swing.JLabel();
        scrollRotacion = new javax.swing.JScrollPane();
        tablaRotacion = new javax.swing.JTable();
        lblProductividad = new javax.swing.JLabel();
        scrollProductividad = new javax.swing.JScrollPane();
        tablaProductividad = new javax.swing.JTable();
        lblClientes = new javax.swing.JLabel();
        scrollClientes = new javax.swing.JScrollPane();
        tablaClientes = new javax.swing.JTable();
        lblIngresos = new javax.swing.JLabel();
        scrollIngresos = new javax.swing.JScrollPane();
        tablaIngresos = new javax.swing.JTable();
        jLabel1 = new javax.swing.JLabel();
        lblFondo = new javax.swing.JLabel();
        txtDesdeDia.setDisabledTextColor(new java.awt.Color(23, 20, 13));
        txtDesdeMes.setDisabledTextColor(new java.awt.Color(23, 20, 13));
        txtDesdeAnio.setDisabledTextColor(new java.awt.Color(23, 20, 13));
        txtHastaDia.setDisabledTextColor(new java.awt.Color(23, 20, 13));
        txtHastaMes.setDisabledTextColor(new java.awt.Color(23, 20, 13));
        txtHastaAnio.setDisabledTextColor(new java.awt.Color(23, 20, 13));

        setTitle("Reportes gerenciales");
        setResizable(false);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblDesde.setFont(new java.awt.Font("Century Gothic", 0, 11)); // NOI18N
        lblDesde.setForeground(new java.awt.Color(255, 255, 255));
        lblDesde.setText("Desde (día, mes, año)");
        getContentPane().add(lblDesde, new org.netbeans.lib.awtextra.AbsoluteConstraints(27, 100, 130, 26));
        getContentPane().add(txtDesdeDia, new org.netbeans.lib.awtextra.AbsoluteConstraints(147, 100, 29, 26));
        getContentPane().add(txtDesdeMes, new org.netbeans.lib.awtextra.AbsoluteConstraints(181, 100, 29, 26));
        getContentPane().add(txtDesdeAnio, new org.netbeans.lib.awtextra.AbsoluteConstraints(215, 100, 51, 26));

        lblHasta.setFont(new java.awt.Font("Century Gothic", 0, 11)); // NOI18N
        lblHasta.setForeground(new java.awt.Color(255, 255, 255));
        lblHasta.setText("Hasta (día, mes, año)");
        getContentPane().add(lblHasta, new org.netbeans.lib.awtextra.AbsoluteConstraints(257, 100, 130, 26));
        getContentPane().add(txtHastaDia, new org.netbeans.lib.awtextra.AbsoluteConstraints(377, 100, 29, 26));
        getContentPane().add(txtHastaMes, new org.netbeans.lib.awtextra.AbsoluteConstraints(411, 100, 29, 26));
        getContentPane().add(txtHastaAnio, new org.netbeans.lib.awtextra.AbsoluteConstraints(445, 100, 51, 26));

        btnGenerar.setBackground(new java.awt.Color(253, 216, 24));
        btnGenerar.setFont(new java.awt.Font("Century Gothic", 1, 13)); // NOI18N
        btnGenerar.setForeground(new java.awt.Color(23, 20, 13));
        btnGenerar.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnGenerar.setContentAreaFilled(false);
        btnGenerar.setOpaque(true);
        btnGenerar.setText("Generar reportes");
        btnGenerar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                generarActionPerformed(evt);
            }
        });
        getContentPane().add(btnGenerar, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 100, 145, 26));

        btnCerrar.setBackground(new java.awt.Color(46, 38, 12));
        btnCerrar.setFont(new java.awt.Font("Century Gothic", 1, 13)); // NOI18N
        btnCerrar.setForeground(new java.awt.Color(255, 255, 255));
        btnCerrar.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnCerrar.setContentAreaFilled(false);
        btnCerrar.setOpaque(true);
        btnCerrar.setText("Volver");
        btnCerrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cerrarActionPerformed(evt);
            }
        });
        getContentPane().add(btnCerrar, new org.netbeans.lib.awtextra.AbsoluteConstraints(570, 570, 80, 28));

        panelReportes.setBackground(new java.awt.Color(33, 29, 24));
        panelReportes.setPreferredSize(new java.awt.Dimension(590, 880));
        panelReportes.setLayout(null);

        lblRotacion.setFont(new java.awt.Font("Century Gothic", 1, 14)); // NOI18N
        lblRotacion.setForeground(new java.awt.Color(255, 255, 255));
        lblRotacion.setText("Rotación por categoría");
        panelReportes.add(lblRotacion);
        lblRotacion.setBounds(10, 10, 570, 25);

        tablaRotacion.setBackground(new java.awt.Color(25, 24, 22));
        tablaRotacion.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        tablaRotacion.setForeground(new java.awt.Color(255, 255, 255));
        tablaRotacion.setFillsViewportHeight(true);
        tablaRotacion.setGridColor(new java.awt.Color(57, 49, 38));
        tablaRotacion.setRowHeight(24);
        tablaRotacion.setSelectionBackground(new java.awt.Color(253, 216, 24));
        tablaRotacion.setSelectionForeground(new java.awt.Color(23, 20, 13));
        tablaRotacion.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Categoría", "Unidades vendidas", "Porcentaje de salida (%)"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        scrollRotacion.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(87, 74, 55)));
        tablaRotacion.getTableHeader().setBackground(new java.awt.Color(25, 24, 22));
        tablaRotacion.getTableHeader().setForeground(new java.awt.Color(255, 255, 255));
        tablaRotacion.getTableHeader().setFont(new java.awt.Font("Century Gothic", 1, 12));
        scrollRotacion.setViewportView(tablaRotacion);

        panelReportes.add(scrollRotacion);
        scrollRotacion.setBounds(10, 38, 565, 180);

        lblProductividad.setFont(new java.awt.Font("Century Gothic", 1, 14)); // NOI18N
        lblProductividad.setForeground(new java.awt.Color(255, 255, 255));
        lblProductividad.setText("Productividad del personal");
        panelReportes.add(lblProductividad);
        lblProductividad.setBounds(10, 228, 570, 25);

        tablaProductividad.setBackground(new java.awt.Color(25, 24, 22));
        tablaProductividad.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        tablaProductividad.setForeground(new java.awt.Color(255, 255, 255));
        tablaProductividad.setFillsViewportHeight(true);
        tablaProductividad.setGridColor(new java.awt.Color(57, 49, 38));
        tablaProductividad.setRowHeight(24);
        tablaProductividad.setSelectionBackground(new java.awt.Color(253, 216, 24));
        tablaProductividad.setSelectionForeground(new java.awt.Color(23, 20, 13));
        tablaProductividad.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Empleado", "Rol", "Órdenes registradas", "Paquetes verificados"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        scrollProductividad.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(87, 74, 55)));
        tablaProductividad.getTableHeader().setBackground(new java.awt.Color(25, 24, 22));
        tablaProductividad.getTableHeader().setForeground(new java.awt.Color(255, 255, 255));
        tablaProductividad.getTableHeader().setFont(new java.awt.Font("Century Gothic", 1, 12));
        scrollProductividad.setViewportView(tablaProductividad);

        panelReportes.add(scrollProductividad);
        scrollProductividad.setBounds(10, 256, 565, 180);

        lblClientes.setFont(new java.awt.Font("Century Gothic", 1, 14)); // NOI18N
        lblClientes.setForeground(new java.awt.Color(255, 255, 255));
        lblClientes.setText("Clientes con más compras");
        panelReportes.add(lblClientes);
        lblClientes.setBounds(10, 446, 570, 25);

        tablaClientes.setBackground(new java.awt.Color(25, 24, 22));
        tablaClientes.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        tablaClientes.setForeground(new java.awt.Color(255, 255, 255));
        tablaClientes.setFillsViewportHeight(true);
        tablaClientes.setGridColor(new java.awt.Color(57, 49, 38));
        tablaClientes.setRowHeight(24);
        tablaClientes.setSelectionBackground(new java.awt.Color(253, 216, 24));
        tablaClientes.setSelectionForeground(new java.awt.Color(23, 20, 13));
        tablaClientes.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "DNI", "Cliente", "Compras finalizadas"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        scrollClientes.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(87, 74, 55)));
        tablaClientes.getTableHeader().setBackground(new java.awt.Color(25, 24, 22));
        tablaClientes.getTableHeader().setForeground(new java.awt.Color(255, 255, 255));
        tablaClientes.getTableHeader().setFont(new java.awt.Font("Century Gothic", 1, 12));
        scrollClientes.setViewportView(tablaClientes);

        panelReportes.add(scrollClientes);
        scrollClientes.setBounds(10, 474, 565, 180);

        lblIngresos.setFont(new java.awt.Font("Century Gothic", 1, 14)); // NOI18N
        lblIngresos.setForeground(new java.awt.Color(255, 255, 255));
        lblIngresos.setText("Ingresos por concepto");
        panelReportes.add(lblIngresos);
        lblIngresos.setBounds(10, 664, 570, 25);

        tablaIngresos.setBackground(new java.awt.Color(25, 24, 22));
        tablaIngresos.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        tablaIngresos.setForeground(new java.awt.Color(255, 255, 255));
        tablaIngresos.setFillsViewportHeight(true);
        tablaIngresos.setGridColor(new java.awt.Color(57, 49, 38));
        tablaIngresos.setRowHeight(24);
        tablaIngresos.setSelectionBackground(new java.awt.Color(253, 216, 24));
        tablaIngresos.setSelectionForeground(new java.awt.Color(23, 20, 13));
        tablaIngresos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Concepto", "Ingreso neto (S/)"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        scrollIngresos.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(87, 74, 55)));
        tablaIngresos.getTableHeader().setBackground(new java.awt.Color(25, 24, 22));
        tablaIngresos.getTableHeader().setForeground(new java.awt.Color(255, 255, 255));
        tablaIngresos.getTableHeader().setFont(new java.awt.Font("Century Gothic", 1, 12));
        scrollIngresos.setViewportView(tablaIngresos);

        panelReportes.add(scrollIngresos);
        scrollIngresos.setBounds(10, 692, 565, 180);

        scrollReportes.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(87, 74, 55)));
        scrollReportes.setViewportView(panelReportes);

        getContentPane().add(scrollReportes, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 130, 615, 423));

        jLabel1.setFont(new java.awt.Font("Century Gothic", 1, 23)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("Reportes Gerenciales");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 20, 700, 50));

        lblFondo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/fondos/reportes.png"))); // NOI18N
        getContentPane().add(lblFondo, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void generarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_generarActionPerformed
        mostrarReportes();
    }//GEN-LAST:event_generarActionPerformed

    private void cerrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cerrarActionPerformed
        setVisible(false);
    }//GEN-LAST:event_cerrarActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCerrar;
    private javax.swing.JButton btnGenerar;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel lblClientes;
    private javax.swing.JLabel lblDesde;
    private javax.swing.JLabel lblFondo;
    private javax.swing.JLabel lblHasta;
    private javax.swing.JLabel lblIngresos;
    private javax.swing.JLabel lblProductividad;
    private javax.swing.JLabel lblRotacion;
    private javax.swing.JPanel panelReportes;
    private javax.swing.JScrollPane scrollClientes;
    private javax.swing.JScrollPane scrollIngresos;
    private javax.swing.JScrollPane scrollProductividad;
    private javax.swing.JScrollPane scrollReportes;
    private javax.swing.JScrollPane scrollRotacion;
    private javax.swing.JTable tablaClientes;
    private javax.swing.JTable tablaIngresos;
    private javax.swing.JTable tablaProductividad;
    private javax.swing.JTable tablaRotacion;
    private javax.swing.JTextField txtDesdeDia;
    private javax.swing.JTextField txtDesdeMes;
    private javax.swing.JTextField txtDesdeAnio;
    private javax.swing.JTextField txtHastaDia;
    private javax.swing.JTextField txtHastaMes;
    private javax.swing.JTextField txtHastaAnio;
    // End of variables declaration//GEN-END:variables


    public Fecha leerFecha(String dia, String mes, String anio) {
        return new Fecha(Integer.parseInt(anio), Integer.parseInt(mes), Integer.parseInt(dia));
    }
}
