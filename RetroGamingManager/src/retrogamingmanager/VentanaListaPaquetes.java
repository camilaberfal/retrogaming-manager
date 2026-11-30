package retrogamingmanager;

import javax.swing.table.DefaultTableModel;

public class VentanaListaPaquetes extends javax.swing.JFrame {
    private DefaultTableModel modelo;
    

    
    private GestionPaquetes gestionPaquetes;
    
    
    public VentanaListaPaquetes() {
        initComponents();
        modelo = (DefaultTableModel) tblPaquetes.getModel();
    }
    
    public VentanaListaPaquetes(GestionPaquetes gestionPaquetes) {
        initComponents();
        modelo = (DefaultTableModel) tblPaquetes.getModel();
        this.gestionPaquetes = gestionPaquetes;
        cargarTabla();
    }
    
    
    private void cargarTabla() {

        modelo.setNumRows(0);

        for (int i = 0; i < gestionPaquetes.getContador(); i++) {

            PaquetePromocional p = gestionPaquetes.getPaquete(i);

            String juguetes = "";
            String servicios = "";

            for (int j = 0; j < p.getContadorJuguetes(); j++) {

                if (j > 0) {
                    juguetes += ", ";
                }

                juguetes += p.getJuguete(j).getNombre();
            }

            for (int j = 0; j < p.getContadorServicios(); j++) {

                if (j > 0) {
                    servicios += ", ";
                }

                servicios += p.getServicio(j).getNombre();
            }

            Object[] fila = {
                p.getNombre(),
                String.format("%.2f", p.getPrecioPromocional()),
                juguetes,
                servicios
            };
            modelo.addRow(fila);
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlContenido = new javax.swing.JPanel();
        lblFondo = new javax.swing.JLabel();
        lblTitulo = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblPaquetes = new javax.swing.JTable();
        btnCerrar = new javax.swing.JButton();
        lblTitulo.setForeground(new java.awt.Color(255, 255, 255));
        tblPaquetes.setForeground(new java.awt.Color(255, 255, 255));
        tblPaquetes.setBackground(new java.awt.Color(25, 24, 22));
        tblPaquetes.setGridColor(new java.awt.Color(57, 49, 38));
        tblPaquetes.setSelectionBackground(new java.awt.Color(253, 216, 24));
        tblPaquetes.setSelectionForeground(new java.awt.Color(23, 20, 13));
        tblPaquetes.setFont(new java.awt.Font("Century Gothic", 0, 12));
        tblPaquetes.setFillsViewportHeight(true);
        tblPaquetes.setRowHeight(24);
        btnCerrar.setBackground(new java.awt.Color(25, 24, 22));
        btnCerrar.setFont(new java.awt.Font("Century Gothic", 1, 13));
        btnCerrar.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnCerrar.setContentAreaFilled(false);
        btnCerrar.setOpaque(true);
        btnCerrar.setForeground(new java.awt.Color(255, 255, 255));
        jScrollPane1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(87, 74, 55)));

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setResizable(false);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        pnlContenido.setOpaque(false);



        lblTitulo.setFont(new java.awt.Font("Century Gothic", 1, 18));
        lblTitulo.setText("PAQUETES PROMOCIONALES REGISTRADOS");

        tblPaquetes.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Nombre", "Precio promo. (S/)", "Juguetes", "Servicios"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblPaquetes.getTableHeader().setBackground(new java.awt.Color(25, 24, 22));
        tblPaquetes.getTableHeader().setForeground(new java.awt.Color(255, 255, 255));
        tblPaquetes.getTableHeader().setFont(new java.awt.Font("Century Gothic", 1, 12));
        jScrollPane1.setViewportView(tblPaquetes);

        btnCerrar.setText("Volver");
        btnCerrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCerrarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(pnlContenido);
        pnlContenido.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(143, 143, 143)
                        .addComponent(lblTitulo))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(37, 37, 37)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 574, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(274, 274, 274)
                        .addComponent(btnCerrar)))
                .addContainerGap(37, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(69, 69, 69)
                .addComponent(lblTitulo)
                .addGap(36, 36, 36)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 35, Short.MAX_VALUE)
                .addComponent(btnCerrar)
                .addGap(33, 33, 33))
        );

        getContentPane().add(pnlContenido, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 680, 670));

        lblFondo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/bg-vertical.png"))); // NOI18N
        getContentPane().add(lblFondo, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 680, 670));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnCerrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCerrarActionPerformed
        setVisible(false);
    }//GEN-LAST:event_btnCerrarActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel lblFondo;
    private javax.swing.JPanel pnlContenido;
    private javax.swing.JButton btnCerrar;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JTable tblPaquetes;
    // End of variables declaration//GEN-END:variables
}
