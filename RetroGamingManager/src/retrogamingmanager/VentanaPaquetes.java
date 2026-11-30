package retrogamingmanager;



import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class VentanaPaquetes extends javax.swing.JFrame {

    private MenuPrincipal menuPrincipal;
    private DefaultTableModel modelo;

    

    private GestionJuguetes gestionJuguetes;
    private GestionServicios gestionServicios;
    private GestionPaquetes gestionPaquetes;
    private PaquetePromocional paqueteActual;
    private String nombreOriginal = "";
    
    
    public void setMenuPrincipal(MenuPrincipal menuPrincipal) {
        this.menuPrincipal = menuPrincipal;
    }

    public VentanaPaquetes() {
        initComponents();
        modelo = (DefaultTableModel) tblComponentes.getModel();

        gestionJuguetes = new GestionJuguetes();
        gestionServicios = new GestionServicios();
        gestionPaquetes = new GestionPaquetes(gestionJuguetes, gestionServicios);
        paqueteActual = new PaquetePromocional("", 0);
    }

    public VentanaPaquetes(GestionJuguetes gj, GestionServicios gs, GestionPaquetes gp) {
        initComponents();
        modelo = (DefaultTableModel) tblComponentes.getModel();

        gestionJuguetes = gj;
        gestionServicios = gs;
        gestionPaquetes = gp;
        paqueteActual = new PaquetePromocional("", 0);
    }
    
    
    
    private void cargarTabla() {

        modelo.setNumRows(0);

        
        for (int i = 0; i < paqueteActual.getContadorJuguetes(); i++) {

            Juguete j = paqueteActual.getJuguete(i);

            Object[] fila = {
                "Juguete",
                j.getCodigo(),
                j.getNombre()
            };

            modelo.addRow(fila);
        }

        
        for (int i = 0; i < paqueteActual.getContadorServicios(); i++) {

            ServicioAdicional s = paqueteActual.getServicio(i);

            Object[] fila = {
                "Servicio",
                s.getCodigo(),
                s.getNombre()
            };

            modelo.addRow(fila);
        }

        txtCodigoQuitar.setText("");
    }
    
    
    private void limpiarCampos() {

        txtNombre.setText("");
        txtPrecio.setText("");


        paqueteActual = new PaquetePromocional("", 0);
        nombreOriginal = "";

        cargarTabla();

        txtCodigoJuguete.setText("");
        txtCodigoServicio.setText("");
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        btnVolver = new javax.swing.JButton();
        pnlContenido = new javax.swing.JPanel();
        txtTitulo = new javax.swing.JLabel();
        lblNombre = new javax.swing.JLabel();
        txtNombre = new javax.swing.JTextField();
        lblPrecio = new javax.swing.JLabel();
        txtPrecio = new javax.swing.JTextField();
        lblSelecJuguete = new javax.swing.JLabel();
        txtCodigoJuguete = new javax.swing.JTextField();
        txtCodigoServicio = new javax.swing.JTextField();
        lblSelecServicio = new javax.swing.JLabel();
        btnAgregarJuguete = new javax.swing.JButton();
        btnAgregarServicio = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblComponentes = new javax.swing.JTable();
        lblCodigoQuitar = new javax.swing.JLabel();
        txtCodigoQuitar = new javax.swing.JTextField();
        btnQuitarComponente = new javax.swing.JButton();
        btnRegistrar = new javax.swing.JButton();
        btnBuscar = new javax.swing.JButton();
        btnModificar = new javax.swing.JButton();
        btnEliminar = new javax.swing.JButton();
        btnLimpiar = new javax.swing.JButton();
        btnVerPaquetes = new javax.swing.JButton();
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
        getContentPane().add(btnVolver, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 640, 110, 28));

        pnlContenido.setOpaque(false);

        txtTitulo.setForeground(new java.awt.Color(255, 255, 255));
        txtTitulo.setFont(new java.awt.Font("Century Gothic", 1, 18)); // NOI18N
        txtTitulo.setText("Gestión de paquetes promocionales");

        lblNombre.setFont(new java.awt.Font("Century Gothic", 0, 13)); // NOI18N
        lblNombre.setForeground(new java.awt.Color(255, 255, 255));
        lblNombre.setText("Nombre del paquete");

        txtNombre.setDisabledTextColor(new java.awt.Color(23, 20, 13));
        txtNombre.setFont(new java.awt.Font("Century Gothic", 0, 13)); // NOI18N
        txtNombre.setForeground(new java.awt.Color(23, 20, 13));
        txtNombre.setBackground(new java.awt.Color(251, 237, 197));

        lblPrecio.setFont(new java.awt.Font("Century Gothic", 0, 13)); // NOI18N
        lblPrecio.setForeground(new java.awt.Color(255, 255, 255));
        lblPrecio.setText("Precio promocional (S/)");

        txtPrecio.setDisabledTextColor(new java.awt.Color(23, 20, 13));
        txtPrecio.setFont(new java.awt.Font("Century Gothic", 0, 13)); // NOI18N
        txtPrecio.setForeground(new java.awt.Color(23, 20, 13));
        txtPrecio.setBackground(new java.awt.Color(251, 237, 197));

        lblSelecJuguete.setFont(new java.awt.Font("Century Gothic", 0, 13)); // NOI18N
        lblSelecJuguete.setForeground(new java.awt.Color(255, 255, 255));
        lblSelecJuguete.setText("Código del juguete");

        txtCodigoJuguete.setFont(new java.awt.Font("Century Gothic", 0, 13)); // NOI18N
        txtCodigoJuguete.setForeground(new java.awt.Color(23, 20, 13));
        txtCodigoJuguete.setBackground(new java.awt.Color(251, 237, 197));

        txtCodigoServicio.setFont(new java.awt.Font("Century Gothic", 0, 13)); // NOI18N
        txtCodigoServicio.setForeground(new java.awt.Color(23, 20, 13));
        txtCodigoServicio.setBackground(new java.awt.Color(251, 237, 197));

        lblSelecServicio.setFont(new java.awt.Font("Century Gothic", 0, 13)); // NOI18N
        lblSelecServicio.setForeground(new java.awt.Color(255, 255, 255));
        lblSelecServicio.setText("Código del servicio");

        btnAgregarJuguete.setForeground(new java.awt.Color(255, 255, 255));
        btnAgregarJuguete.setOpaque(true);
        btnAgregarJuguete.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnAgregarJuguete.setFont(new java.awt.Font("Century Gothic", 1, 13)); // NOI18N
        btnAgregarJuguete.setBackground(new java.awt.Color(25, 24, 22));
        btnAgregarJuguete.setText("Agregar juguete");
        btnAgregarJuguete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAgregarJugueteActionPerformed(evt);
            }
        });

        btnAgregarServicio.setForeground(new java.awt.Color(255, 255, 255));
        btnAgregarServicio.setOpaque(true);
        btnAgregarServicio.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnAgregarServicio.setFont(new java.awt.Font("Century Gothic", 1, 13)); // NOI18N
        btnAgregarServicio.setBackground(new java.awt.Color(25, 24, 22));
        btnAgregarServicio.setText("Agregar servicio");
        btnAgregarServicio.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAgregarServicioActionPerformed(evt);
            }
        });

        jLabel2.setFont(new java.awt.Font("Century Gothic", 0, 13)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("Componentes agregados");

        tblComponentes.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(87, 74, 55)));
        tblComponentes.setRowHeight(24);
        tblComponentes.setFillsViewportHeight(true);
        tblComponentes.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        tblComponentes.setSelectionForeground(new java.awt.Color(23, 20, 13));
        tblComponentes.setSelectionBackground(new java.awt.Color(253, 216, 24));
        tblComponentes.setGridColor(new java.awt.Color(57, 49, 38));
        tblComponentes.setBackground(new java.awt.Color(25, 24, 22));
        tblComponentes.setForeground(new java.awt.Color(255, 255, 255));
        tblComponentes.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Tipo", "Código", "Nombre"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblComponentes.getTableHeader().setBackground(new java.awt.Color(25, 24, 22));
        tblComponentes.getTableHeader().setForeground(new java.awt.Color(255, 255, 255));
        tblComponentes.getTableHeader().setFont(new java.awt.Font("Century Gothic", 1, 12));
        jScrollPane1.setViewportView(tblComponentes);

        lblCodigoQuitar.setFont(new java.awt.Font("Century Gothic", 0, 13)); // NOI18N
        lblCodigoQuitar.setForeground(new java.awt.Color(255, 255, 255));
        lblCodigoQuitar.setText("Código a quitar");

        txtCodigoQuitar.setDisabledTextColor(new java.awt.Color(23, 20, 13));
        txtCodigoQuitar.setFont(new java.awt.Font("Century Gothic", 0, 13)); // NOI18N
        txtCodigoQuitar.setForeground(new java.awt.Color(23, 20, 13));
        txtCodigoQuitar.setBackground(new java.awt.Color(251, 237, 197));

        btnQuitarComponente.setForeground(new java.awt.Color(255, 255, 255));
        btnQuitarComponente.setOpaque(true);
        btnQuitarComponente.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnQuitarComponente.setFont(new java.awt.Font("Century Gothic", 1, 13)); // NOI18N
        btnQuitarComponente.setBackground(new java.awt.Color(25, 24, 22));
        btnQuitarComponente.setText("Quitar componente");
        btnQuitarComponente.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnQuitarComponenteActionPerformed(evt);
            }
        });

        btnRegistrar.setForeground(new java.awt.Color(23, 20, 13));
        btnRegistrar.setOpaque(true);
        btnRegistrar.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnRegistrar.setFont(new java.awt.Font("Century Gothic", 1, 13)); // NOI18N
        btnRegistrar.setBackground(new java.awt.Color(253, 216, 24));
        btnRegistrar.setText("Registrar");
        btnRegistrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegistrarActionPerformed(evt);
            }
        });

        btnBuscar.setForeground(new java.awt.Color(255, 255, 255));
        btnBuscar.setOpaque(true);
        btnBuscar.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnBuscar.setFont(new java.awt.Font("Century Gothic", 1, 13)); // NOI18N
        btnBuscar.setBackground(new java.awt.Color(25, 24, 22));
        btnBuscar.setText("Buscar");
        btnBuscar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscarActionPerformed(evt);
            }
        });

        btnModificar.setForeground(new java.awt.Color(255, 255, 255));
        btnModificar.setOpaque(true);
        btnModificar.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnModificar.setFont(new java.awt.Font("Century Gothic", 1, 13)); // NOI18N
        btnModificar.setBackground(new java.awt.Color(25, 24, 22));
        btnModificar.setText("Modificar");
        btnModificar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnModificarActionPerformed(evt);
            }
        });

        btnEliminar.setForeground(new java.awt.Color(255, 255, 255));
        btnEliminar.setOpaque(true);
        btnEliminar.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnEliminar.setFont(new java.awt.Font("Century Gothic", 1, 13)); // NOI18N
        btnEliminar.setBackground(new java.awt.Color(25, 24, 22));
        btnEliminar.setText("Eliminar");
        btnEliminar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarActionPerformed(evt);
            }
        });

        btnLimpiar.setForeground(new java.awt.Color(255, 255, 255));
        btnLimpiar.setOpaque(true);
        btnLimpiar.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnLimpiar.setFont(new java.awt.Font("Century Gothic", 1, 13)); // NOI18N
        btnLimpiar.setBackground(new java.awt.Color(25, 24, 22));
        btnLimpiar.setText("Limpiar");
        btnLimpiar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimpiarActionPerformed(evt);
            }
        });

        btnVerPaquetes.setForeground(new java.awt.Color(255, 255, 255));
        btnVerPaquetes.setOpaque(true);
        btnVerPaquetes.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnVerPaquetes.setFont(new java.awt.Font("Century Gothic", 1, 13)); // NOI18N
        btnVerPaquetes.setBackground(new java.awt.Color(25, 24, 22));
        btnVerPaquetes.setText("Ver paquetes");
        btnVerPaquetes.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnVerPaquetesActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout pnlContenidoLayout = new javax.swing.GroupLayout(pnlContenido);
        pnlContenido.setLayout(pnlContenidoLayout);
        pnlContenidoLayout.setHorizontalGroup(
            pnlContenidoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlContenidoLayout.createSequentialGroup()
                .addContainerGap(104, Short.MAX_VALUE)
                .addGroup(pnlContenidoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlContenidoLayout.createSequentialGroup()
                        .addComponent(txtTitulo)
                        .addGap(87, 87, 87))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlContenidoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(pnlContenidoLayout.createSequentialGroup()
                            .addComponent(lblCodigoQuitar)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(txtCodigoQuitar, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(btnQuitarComponente))
                        .addGroup(pnlContenidoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(lblNombre, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtNombre, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblPrecio, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 155, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtPrecio, javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(pnlContenidoLayout.createSequentialGroup()
                                .addGroup(pnlContenidoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(pnlContenidoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addGroup(pnlContenidoLayout.createSequentialGroup()
                                            .addComponent(txtCodigoJuguete, javax.swing.GroupLayout.PREFERRED_SIZE, 228, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlContenidoLayout.createSequentialGroup()
                                            .addComponent(lblSelecJuguete, javax.swing.GroupLayout.PREFERRED_SIZE, 127, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addGap(157, 157, 157)))
                                    .addGroup(pnlContenidoLayout.createSequentialGroup()
                                        .addComponent(btnAgregarJuguete, javax.swing.GroupLayout.PREFERRED_SIZE, 228, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(56, 56, 56)))
                                .addGroup(pnlContenidoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(btnAgregarServicio, javax.swing.GroupLayout.PREFERRED_SIZE, 228, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtCodigoServicio, javax.swing.GroupLayout.PREFERRED_SIZE, 228, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(lblSelecServicio, javax.swing.GroupLayout.PREFERRED_SIZE, 139, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addComponent(jLabel2, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 169, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(pnlContenidoLayout.createSequentialGroup()
                                .addComponent(btnRegistrar, javax.swing.GroupLayout.PREFERRED_SIZE, 114, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGroup(pnlContenidoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(pnlContenidoLayout.createSequentialGroup()
                                        .addComponent(btnVerPaquetes, javax.swing.GroupLayout.PREFERRED_SIZE, 133, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(18, 18, 18)
                                        .addComponent(btnLimpiar))
                                    .addGroup(pnlContenidoLayout.createSequentialGroup()
                                        .addComponent(btnBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, 114, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(18, 18, 18)
                                        .addComponent(btnModificar, javax.swing.GroupLayout.PREFERRED_SIZE, 114, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(18, 18, 18)
                                        .addComponent(btnEliminar, javax.swing.GroupLayout.PREFERRED_SIZE, 114, javax.swing.GroupLayout.PREFERRED_SIZE)))))))
                .addGap(59, 59, 59))
        );
        pnlContenidoLayout.setVerticalGroup(
            pnlContenidoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlContenidoLayout.createSequentialGroup()
                .addContainerGap(27, Short.MAX_VALUE)
                .addComponent(txtTitulo)
                .addGap(18, 18, 18)
                .addComponent(lblNombre)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(lblPrecio)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtPrecio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(pnlContenidoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblSelecJuguete)
                    .addComponent(lblSelecServicio))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlContenidoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtCodigoJuguete, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtCodigoServicio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(pnlContenidoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnAgregarJuguete)
                    .addComponent(btnAgregarServicio))
                .addGap(34, 34, 34)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(pnlContenidoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblCodigoQuitar)
                    .addComponent(txtCodigoQuitar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnQuitarComponente))
                .addGap(18, 18, 18)
                .addGroup(pnlContenidoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnRegistrar)
                    .addComponent(btnModificar)
                    .addComponent(btnEliminar)
                    .addComponent(btnBuscar))
                .addGap(18, 18, 18)
                .addGroup(pnlContenidoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnLimpiar)
                    .addComponent(btnVerPaquetes))
                .addGap(20, 20, 20))
        );

        getContentPane().add(pnlContenido, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 675, 638));

        lblFondo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/bg-vertical.png"))); // NOI18N
        getContentPane().add(lblFondo, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 675, 680));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnQuitarComponenteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnQuitarComponenteActionPerformed
        int cantidadJuguetes = paqueteActual.getContadorJuguetes();
        int cantidadFilas = cantidadJuguetes + paqueteActual.getContadorServicios();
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
            String tipo;
            String codigo;
            if (i < cantidadJuguetes) {
                tipo = "Juguete";
                codigo = paqueteActual.getJuguete(i).getCodigo();
            } else {
                tipo = "Servicio";
                codigo = paqueteActual.getServicio(i - cantidadJuguetes).getCodigo();
            }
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

        if (fila < cantidadJuguetes) {

            paqueteActual.quitarJuguete(fila);

        } else {

            int posicion = fila - cantidadJuguetes;

            paqueteActual.quitarServicio(posicion);
        }

        JOptionPane.showMessageDialog(this,
                paqueteActual.getMensaje());

        cargarTabla();
    }//GEN-LAST:event_btnQuitarComponenteActionPerformed

    private void btnRegistrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegistrarActionPerformed
        String nombre = txtNombre.getText();

        if (nombre.length() == 0) {
            JOptionPane.showMessageDialog(this, "Debe ingresar el nombre del paquete.");
            return;
        }

        double precio = Double.parseDouble(txtPrecio.getText());
        if (precio <= 0) {
            JOptionPane.showMessageDialog(this, "Ingrese un precio promocional mayor a cero.");
            return;
        }

        paqueteActual.setNombre(nombre);
        paqueteActual.setPrecioPromocional(precio);

        int cantidadAnterior = gestionPaquetes.getContador();

        gestionPaquetes.registrar(paqueteActual);

        JOptionPane.showMessageDialog(this, gestionPaquetes.getMensaje());

        if (gestionPaquetes.getContador() > cantidadAnterior) {
            limpiarCampos();
        }
        
        
    }//GEN-LAST:event_btnRegistrarActionPerformed

    private void btnVerPaquetesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVerPaquetesActionPerformed
        VentanaListaPaquetes ventana = new VentanaListaPaquetes(gestionPaquetes);
        if (menuPrincipal == null) {
            ventana.setVisible(true);
        } else {
            menuPrincipal.abrirVentana(ventana);
        }
    }//GEN-LAST:event_btnVerPaquetesActionPerformed

    private void btnModificarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnModificarActionPerformed
        if (nombreOriginal.equals("")) {
            JOptionPane.showMessageDialog(this, "Primero debe buscar el paquete que desea modificar.");
            return;
        }

        String nombreNuevo = txtNombre.getText();

        if (nombreNuevo.length() == 0) {
            JOptionPane.showMessageDialog(this, "Debe ingresar el nombre del paquete.");
            return;
        }

        double precio = Double.parseDouble(txtPrecio.getText());
        if (precio <= 0) {
            JOptionPane.showMessageDialog(this, "Ingrese un precio promocional mayor a cero.");
            return;
        }

        paqueteActual.setNombre(nombreNuevo);
        paqueteActual.setPrecioPromocional(precio);

        gestionPaquetes.modificar(nombreOriginal, paqueteActual);

        JOptionPane.showMessageDialog(this, gestionPaquetes.getMensaje());

        if (gestionPaquetes.buscar(nombreNuevo) == paqueteActual) {
            nombreOriginal = nombreNuevo;
        }
    }//GEN-LAST:event_btnModificarActionPerformed

    private void btnAgregarJugueteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgregarJugueteActionPerformed
        String codigo = txtCodigoJuguete.getText();
        Juguete j = gestionJuguetes.buscar(codigo);

        paqueteActual.agregarJuguete(j);

        JOptionPane.showMessageDialog(this,
                paqueteActual.getMensaje());

        cargarTabla();
    }//GEN-LAST:event_btnAgregarJugueteActionPerformed

    private void btnAgregarServicioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgregarServicioActionPerformed
        String codigo = txtCodigoServicio.getText();
        ServicioAdicional s = gestionServicios.buscar(codigo);

        paqueteActual.agregarServicio(s);

        JOptionPane.showMessageDialog(this,
                paqueteActual.getMensaje());

        cargarTabla();
        
    }//GEN-LAST:event_btnAgregarServicioActionPerformed

    private void btnBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarActionPerformed
        String nombre = txtNombre.getText();

        if (nombre.length() == 0) {
            JOptionPane.showMessageDialog(this, "Debe ingresar el nombre del paquete.");
            return;
        }

        PaquetePromocional encontrado = gestionPaquetes.buscar(nombre);

        if (encontrado != null) {

            txtNombre.setText(encontrado.getNombre());
            txtPrecio.setText("" + encontrado.getPrecioPromocional());

            PaquetePromocional copia = new PaquetePromocional(
                    encontrado.getNombre(),
                    encontrado.getPrecioPromocional());

            for (int i = 0; i < encontrado.getContadorJuguetes(); i++) {
                copia.agregarJuguete(encontrado.getJuguete(i));
            }

            for (int i = 0; i < encontrado.getContadorServicios(); i++) {
                copia.agregarServicio(encontrado.getServicio(i));
            }

            paqueteActual = copia;
            nombreOriginal = encontrado.getNombre();


            cargarTabla();

            JOptionPane.showMessageDialog(this, "Paquete encontrado correctamente.");

        } else {
            JOptionPane.showMessageDialog(this, "No se encontró el paquete.");
        }
    }//GEN-LAST:event_btnBuscarActionPerformed

    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarActionPerformed
        if (nombreOriginal.equals("")) {
            JOptionPane.showMessageDialog(this, "Primero debe buscar el paquete que desea eliminar.");
            return;
        }

        PaquetePromocional p = gestionPaquetes.buscar(nombreOriginal);

        if (p == null) {
            JOptionPane.showMessageDialog(this, "No se encontró el paquete.");
            return;
        }

        gestionPaquetes.eliminar(nombreOriginal);

        JOptionPane.showMessageDialog(this, gestionPaquetes.getMensaje());

        if (gestionPaquetes.buscar(nombreOriginal) == null) {
            limpiarCampos();
        }
    }//GEN-LAST:event_btnEliminarActionPerformed

    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarActionPerformed
        limpiarCampos();
    }//GEN-LAST:event_btnLimpiarActionPerformed

    private void btnVolverActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVolverActionPerformed
        setVisible(false);
    }//GEN-LAST:event_btnVolverActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAgregarJuguete;
    private javax.swing.JButton btnAgregarServicio;
    private javax.swing.JButton btnBuscar;
    private javax.swing.JButton btnEliminar;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JButton btnModificar;
    private javax.swing.JButton btnQuitarComponente;
    private javax.swing.JButton btnRegistrar;
    private javax.swing.JButton btnVerPaquetes;
    private javax.swing.JButton btnVolver;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblCodigoQuitar;
    private javax.swing.JLabel lblFondo;
    private javax.swing.JLabel lblNombre;
    private javax.swing.JLabel lblPrecio;
    private javax.swing.JLabel lblSelecJuguete;
    private javax.swing.JLabel lblSelecServicio;
    private javax.swing.JPanel pnlContenido;
    private javax.swing.JTable tblComponentes;
    private javax.swing.JTextField txtCodigoJuguete;
    private javax.swing.JTextField txtCodigoQuitar;
    private javax.swing.JTextField txtCodigoServicio;
    private javax.swing.JTextField txtNombre;
    private javax.swing.JTextField txtPrecio;
    private javax.swing.JLabel txtTitulo;
    // End of variables declaration//GEN-END:variables


}
