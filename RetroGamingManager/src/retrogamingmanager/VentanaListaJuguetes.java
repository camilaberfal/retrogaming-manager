package retrogamingmanager;

import javax.swing.table.DefaultTableModel;

public class VentanaListaJuguetes extends javax.swing.JFrame {
    private DefaultTableModel modelo;
    
        

    
    private GestionJuguetes gestion;
    private GestionOrdenVenta ordenes;
    
    public VentanaListaJuguetes() {
        initComponents();
        modelo = (DefaultTableModel) tblJuguetes.getModel();
    }
    
    public VentanaListaJuguetes(GestionJuguetes gestion) {
        this();
        this.gestion = gestion;
        cargarTabla();
    }

    public void setGestionOrdenVenta(GestionOrdenVenta ordenes) {
        this.ordenes = ordenes;
        cargarTabla();
    }

    public void cargarTabla() {
        modelo.setNumRows(0);
        for (int i = 0; i < gestion.getContador(); i++) {
            Juguete juguete = gestion.getJuguete(i);
            int apartadas = 0;
            if (ordenes != null) {
                apartadas = ordenes.contarJuguetesApartados(juguete.getCodigo());
            }
            int disponibles = 0;
            if ("Disponible".equals(juguete.getEstado()) && juguete.getStock() > apartadas) {
                disponibles = juguete.getStock() - apartadas;
            }
            Object[] fila = {juguete.getCodigo(), juguete.getNombre(), juguete.getCategoria(),
                juguete.getAnioFabricacion(), String.format("%.2f", juguete.getPrecioBase()), String.format("%.2f", juguete.calcularPrecioVenta()),
                juguete.getStock(), disponibles, apartadas, juguete.getEstado()};
            modelo.addRow(fila);
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlContenido = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblJuguetes = new javax.swing.JTable();
        lblTitulo = new javax.swing.JLabel();
        btnVolver = new javax.swing.JButton();
        lblFondo = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Jueguetes Registrados");
        setResizable(false);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        pnlContenido.setOpaque(false);

        jScrollPane1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(87, 74, 55)));

        tblJuguetes.setBackground(new java.awt.Color(25, 24, 22));
        tblJuguetes.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        tblJuguetes.setForeground(new java.awt.Color(255, 255, 255));
        tblJuguetes.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Código", "Nombre", "Categoría", "Año", "Precio base", "Venta (S/)", "Stock", "Disponibles", "Apartadas", "Estado"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblJuguetes.setFillsViewportHeight(true);
        tblJuguetes.setGridColor(new java.awt.Color(57, 49, 38));
        tblJuguetes.setRowHeight(24);
        tblJuguetes.setSelectionBackground(new java.awt.Color(253, 216, 24));
        tblJuguetes.setSelectionForeground(new java.awt.Color(23, 20, 13));
        tblJuguetes.getTableHeader().setBackground(new java.awt.Color(25, 24, 22));
        tblJuguetes.getTableHeader().setForeground(new java.awt.Color(255, 255, 255));
        tblJuguetes.getTableHeader().setFont(new java.awt.Font("Century Gothic", 1, 12));
        jScrollPane1.setViewportView(tblJuguetes);

        lblTitulo.setFont(new java.awt.Font("Century Gothic", 1, 23)); // NOI18N
        lblTitulo.setForeground(new java.awt.Color(255, 255, 255));
        lblTitulo.setText("Juguetes registrados");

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

        javax.swing.GroupLayout pnlContenidoLayout = new javax.swing.GroupLayout(pnlContenido);
        pnlContenido.setLayout(pnlContenidoLayout);
        pnlContenidoLayout.setHorizontalGroup(
            pnlContenidoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlContenidoLayout.createSequentialGroup()
                .addGroup(pnlContenidoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlContenidoLayout.createSequentialGroup()
                        .addGap(250, 250, 250)
                        .addComponent(lblTitulo))
                    .addGroup(pnlContenidoLayout.createSequentialGroup()
                        .addGap(24, 24, 24)
                        .addGroup(pnlContenidoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btnVolver, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 753, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(39, Short.MAX_VALUE))
        );
        pnlContenidoLayout.setVerticalGroup(
            pnlContenidoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlContenidoLayout.createSequentialGroup()
                .addGap(65, 65, 65)
                .addComponent(lblTitulo)
                .addGap(45, 45, 45)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 445, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnVolver, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(33, Short.MAX_VALUE))
        );

        getContentPane().add(pnlContenido, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 816, 664));

        lblFondo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/fondos/lista-juguetes.png"))); // NOI18N
        getContentPane().add(lblFondo, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnVolverActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVolverActionPerformed
        setVisible(false);
    }//GEN-LAST:event_btnVolverActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnVolver;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblFondo;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JPanel pnlContenido;
    private javax.swing.JTable tblJuguetes;
    // End of variables declaration//GEN-END:variables
}
