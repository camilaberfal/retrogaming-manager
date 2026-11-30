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

        lblTitulo = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblPaquetes = new javax.swing.JTable();
        btnCerrar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        lblTitulo.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblTitulo.setText("PAQUETES PROMOCIONALES REGISTRADOS");

        tblPaquetes.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Nombre", "Precio promocional (S/)", "Juguetes", "Servicios"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(tblPaquetes);

        btnCerrar.setText("Cerrar");
        btnCerrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCerrarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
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

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnCerrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCerrarActionPerformed
        setVisible(false);
    }//GEN-LAST:event_btnCerrarActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCerrar;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JTable tblPaquetes;
    // End of variables declaration//GEN-END:variables
}
