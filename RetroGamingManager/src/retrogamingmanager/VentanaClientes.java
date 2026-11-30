package retrogamingmanager;

import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author emmanuel
 */
public class VentanaClientes extends javax.swing.JFrame {

    private GestionClientes gestion;
    private DefaultTableModel modelo;

    public VentanaClientes(GestionClientes gestion) {
        this.gestion = gestion;
        initComponents();
        modelo = (DefaultTableModel) tblClientes.getModel();
        actualizarTabla();
        setLocationRelativeTo(null);
    }

    private void actualizarTabla() {
        modelo.setNumRows(0);
        for (int i = 0; i < gestion.getContador(); i++) {
            Clientes c = gestion.obtener(i);
            int descuento = (int) (c.calcularDescuento() * 100);
            Object[] fila = {c.getDNI(), c.getNombres(), c.getApellidos(), c.getTelefono(),
                c.getCorreo(), c.getTipo(), c.getComprasFinalizadas(), descuento + "%"};
            modelo.addRow(fila);
        }
    }

    private void limpiar() {
        txtDni.setText("");
        txtNombres.setText("");
        txtApellidos.setText("");
        txtTelefono.setText("");
        txtCorreo.setText("");
        txtDni.setEnabled(true);
    }


    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        btnVolver = new javax.swing.JButton();
        lblDni = new javax.swing.JLabel();
        txtDni = new javax.swing.JTextField();
        txtDni.setBackground(new java.awt.Color(251, 237, 197));
        txtDni.setFont(new java.awt.Font("Century Gothic", 0, 13)); // NOI18N
        txtDni.setForeground(new java.awt.Color(23, 20, 13));
        lblNombres = new javax.swing.JLabel();
        txtNombres = new javax.swing.JTextField();
        txtNombres.setBackground(new java.awt.Color(251, 237, 197));
        txtNombres.setFont(new java.awt.Font("Century Gothic", 0, 13)); // NOI18N
        txtNombres.setForeground(new java.awt.Color(23, 20, 13));
        lblApellidos = new javax.swing.JLabel();
        txtApellidos = new javax.swing.JTextField();
        txtApellidos.setBackground(new java.awt.Color(251, 237, 197));
        txtApellidos.setFont(new java.awt.Font("Century Gothic", 0, 13)); // NOI18N
        txtApellidos.setForeground(new java.awt.Color(23, 20, 13));
        lblTelefono = new javax.swing.JLabel();
        txtTelefono = new javax.swing.JTextField();
        txtTelefono.setBackground(new java.awt.Color(251, 237, 197));
        txtTelefono.setFont(new java.awt.Font("Century Gothic", 0, 13)); // NOI18N
        txtTelefono.setForeground(new java.awt.Color(23, 20, 13));
        lblCorreo = new javax.swing.JLabel();
        txtCorreo = new javax.swing.JTextField();
        txtCorreo.setBackground(new java.awt.Color(251, 237, 197));
        txtCorreo.setFont(new java.awt.Font("Century Gothic", 0, 13)); // NOI18N
        txtCorreo.setForeground(new java.awt.Color(23, 20, 13));
        btnRegistrar = new javax.swing.JButton();
        btnModificar = new javax.swing.JButton();
        btnEliminar = new javax.swing.JButton();
        btnLimpiar = new javax.swing.JButton();
        btnCargar = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblClientes = new javax.swing.JTable();
        lblFondo = new javax.swing.JLabel();
        txtDni.setDisabledTextColor(new java.awt.Color(23, 20, 13));
        txtNombres.setDisabledTextColor(new java.awt.Color(23, 20, 13));
        txtApellidos.setDisabledTextColor(new java.awt.Color(23, 20, 13));
        txtTelefono.setDisabledTextColor(new java.awt.Color(23, 20, 13));
        txtCorreo.setDisabledTextColor(new java.awt.Color(23, 20, 13));

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setResizable(false);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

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

        getContentPane().add(btnVolver, new org.netbeans.lib.awtextra.AbsoluteConstraints(756, 135, 110, 28));

        lblDni.setFont(new java.awt.Font("Century Gothic", 0, 13)); // NOI18N
        lblDni.setForeground(new java.awt.Color(255, 255, 255));
        lblDni.setText("DNI:");
        getContentPane().add(lblDni, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 20, 100, 25));
        getContentPane().add(txtDni, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 20, 175, 25));

        lblNombres.setFont(new java.awt.Font("Century Gothic", 0, 13)); // NOI18N
        lblNombres.setForeground(new java.awt.Color(255, 255, 255));
        lblNombres.setText("Nombres:");
        getContentPane().add(lblNombres, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 55, 100, 25));
        getContentPane().add(txtNombres, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 55, 200, 25));

        lblApellidos.setFont(new java.awt.Font("Century Gothic", 0, 13)); // NOI18N
        lblApellidos.setForeground(new java.awt.Color(255, 255, 255));
        lblApellidos.setText("Apellidos:");
        getContentPane().add(lblApellidos, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 90, 100, 25));
        getContentPane().add(txtApellidos, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 90, 200, 25));

        lblTelefono.setFont(new java.awt.Font("Century Gothic", 0, 13)); // NOI18N
        lblTelefono.setForeground(new java.awt.Color(255, 255, 255));
        lblTelefono.setText("Teléfono:");
        getContentPane().add(lblTelefono, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 20, 100, 25));
        getContentPane().add(txtTelefono, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 20, 200, 25));

        lblCorreo.setFont(new java.awt.Font("Century Gothic", 0, 13)); // NOI18N
        lblCorreo.setForeground(new java.awt.Color(255, 255, 255));
        lblCorreo.setText("Correo:");
        getContentPane().add(lblCorreo, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 55, 100, 25));
        getContentPane().add(txtCorreo, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 55, 200, 25));

        btnRegistrar.setBackground(new java.awt.Color(253, 216, 24));
        btnRegistrar.setFont(new java.awt.Font("Century Gothic", 1, 13)); // NOI18N
        btnRegistrar.setForeground(new java.awt.Color(23, 20, 13));
        btnRegistrar.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnRegistrar.setContentAreaFilled(false);
        btnRegistrar.setOpaque(true);
        btnRegistrar.setText("Registrar");
        btnRegistrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegistrarActionPerformed(evt);
            }
        });
        getContentPane().add(btnRegistrar, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 135, 110, 30));

        btnModificar.setBackground(new java.awt.Color(25, 24, 22));
        btnModificar.setFont(new java.awt.Font("Century Gothic", 1, 13)); // NOI18N
        btnModificar.setForeground(new java.awt.Color(255, 255, 255));
        btnModificar.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnModificar.setContentAreaFilled(false);
        btnModificar.setOpaque(true);
        btnModificar.setText("Modificar");
        btnModificar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnModificarActionPerformed(evt);
            }
        });
        getContentPane().add(btnModificar, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 135, 110, 30));

        btnEliminar.setBackground(new java.awt.Color(25, 24, 22));
        btnEliminar.setFont(new java.awt.Font("Century Gothic", 1, 13)); // NOI18N
        btnEliminar.setForeground(new java.awt.Color(255, 255, 255));
        btnEliminar.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnEliminar.setContentAreaFilled(false);
        btnEliminar.setOpaque(true);
        btnEliminar.setText("Eliminar");
        btnEliminar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarActionPerformed(evt);
            }
        });
        getContentPane().add(btnEliminar, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 135, 110, 30));

        btnLimpiar.setBackground(new java.awt.Color(25, 24, 22));
        btnLimpiar.setFont(new java.awt.Font("Century Gothic", 1, 13)); // NOI18N
        btnLimpiar.setForeground(new java.awt.Color(255, 255, 255));
        btnLimpiar.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnLimpiar.setContentAreaFilled(false);
        btnLimpiar.setOpaque(true);
        btnLimpiar.setText("Limpiar");
        btnLimpiar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimpiarActionPerformed(evt);
            }
        });
        getContentPane().add(btnLimpiar, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 135, 110, 30));

        btnCargar.setBackground(new java.awt.Color(25, 24, 22));
        btnCargar.setFont(new java.awt.Font("Century Gothic", 1, 13)); // NOI18N
        btnCargar.setForeground(new java.awt.Color(255, 255, 255));
        btnCargar.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnCargar.setContentAreaFilled(false);
        btnCargar.setOpaque(true);
        btnCargar.setText("Cargar");
        btnCargar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCargarActionPerformed(evt);
            }
        });
        getContentPane().add(btnCargar, new org.netbeans.lib.awtextra.AbsoluteConstraints(315, 20, 75, 25));

        tblClientes.setBackground(new java.awt.Color(25, 24, 22));
        tblClientes.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        tblClientes.setForeground(new java.awt.Color(255, 255, 255));
        tblClientes.setFillsViewportHeight(true);
        tblClientes.setGridColor(new java.awt.Color(57, 49, 38));
        tblClientes.setRowHeight(24);
        tblClientes.setSelectionBackground(new java.awt.Color(253, 216, 24));
        tblClientes.setSelectionForeground(new java.awt.Color(23, 20, 13));
        tblClientes.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "DNI", "Nombres", "Apellidos", "Teléfono", "Correo", "Tipo", "Compras", "Desc."
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(87, 74, 55)));
        tblClientes.getTableHeader().setBackground(new java.awt.Color(25, 24, 22));
        tblClientes.getTableHeader().setForeground(new java.awt.Color(255, 255, 255));
        tblClientes.getTableHeader().setFont(new java.awt.Font("Century Gothic", 1, 12));
        jScrollPane1.setViewportView(tblClientes);

        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 185, 840, 300));

        lblFondo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/fondos/empleados-clientes.png"))); // NOI18N
        getContentPane().add(lblFondo, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnRegistrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegistrarActionPerformed
        Clientes nuevo = new ClienteRegular(txtDni.getText(), txtNombres.getText(),
                txtApellidos.getText(), txtTelefono.getText(), txtCorreo.getText());
        String error = gestion.registrar(nuevo);
        if (error != null) {
            JOptionPane.showMessageDialog(this, error);
            return;
        }
        JOptionPane.showMessageDialog(this, "Cliente registrado");
        actualizarTabla();
        limpiar();
    }//GEN-LAST:event_btnRegistrarActionPerformed

    private void btnModificarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnModificarActionPerformed
        String error = gestion.modificar(txtDni.getText(), txtNombres.getText(),
                txtApellidos.getText(), txtTelefono.getText(), txtCorreo.getText());
        if (error != null) {
            JOptionPane.showMessageDialog(this, error);
            return;
        }
        JOptionPane.showMessageDialog(this, "Cliente modificado");
        actualizarTabla();
        limpiar();
    }//GEN-LAST:event_btnModificarActionPerformed

    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarActionPerformed
        String dni = txtDni.getText();
        if (dni.equals("")) {
            JOptionPane.showMessageDialog(this, "Seleccione un cliente de la tabla");
            return;
        }
        gestion.eliminar(dni);
        actualizarTabla();
        limpiar();
    }//GEN-LAST:event_btnEliminarActionPerformed

    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarActionPerformed
        limpiar();
    }//GEN-LAST:event_btnLimpiarActionPerformed

    private void btnCargarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCargarActionPerformed
        Clientes c = gestion.buscarPorDni(txtDni.getText());
        if (c != null) {
            txtDni.setText(c.getDNI());
            txtNombres.setText(c.getNombres());
            txtApellidos.setText(c.getApellidos());
            txtTelefono.setText(c.getTelefono());
            txtCorreo.setText(c.getCorreo());
            txtDni.setEnabled(false);
        }
    }//GEN-LAST:event_btnCargarActionPerformed



    private void btnVolverActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVolverActionPerformed
        setVisible(false);
    }//GEN-LAST:event_btnVolverActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnVolver;
    private javax.swing.JButton btnEliminar;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JButton btnCargar;
    private javax.swing.JButton btnModificar;
    private javax.swing.JButton btnRegistrar;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblApellidos;
    private javax.swing.JLabel lblCorreo;
    private javax.swing.JLabel lblDni;
    private javax.swing.JLabel lblFondo;
    private javax.swing.JLabel lblNombres;
    private javax.swing.JLabel lblTelefono;
    private javax.swing.JTable tblClientes;
    private javax.swing.JTextField txtApellidos;
    private javax.swing.JTextField txtCorreo;
    private javax.swing.JTextField txtDni;
    private javax.swing.JTextField txtNombres;
    private javax.swing.JTextField txtTelefono;
    // End of variables declaration//GEN-END:variables
}
