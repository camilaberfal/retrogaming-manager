package retrogamingmanager;



import javax.swing.DefaultComboBoxModel;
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
        cargarCombos();
    }

    public VentanaPaquetes(GestionJuguetes gj, GestionServicios gs, GestionPaquetes gp) {
        initComponents();
        modelo = (DefaultTableModel) tblComponentes.getModel();

        gestionJuguetes = gj;
        gestionServicios = gs;
        gestionPaquetes = gp;
        paqueteActual = new PaquetePromocional("", 0);
        cargarCombos();
    }
    
    
    
    private void cargarCombos() {

        DefaultComboBoxModel<String> juguetes = new DefaultComboBoxModel<>();
        DefaultComboBoxModel<String> servicios = new DefaultComboBoxModel<>();
        juguetes.addElement("Seleccione...");
        servicios.addElement("Seleccione...");

        for (int i = 0; i < gestionJuguetes.getContador(); i++) {

            Juguete j = gestionJuguetes.getJuguete(i);

            juguetes.addElement(j.getCodigo() + " - " + j.getNombre());
        }

        for (int i = 0; i < gestionServicios.getContador(); i++) {

            ServicioAdicional s = gestionServicios.getServicio(i);

            servicios.addElement(s.getCodigo() + " - " + s.getNombre());
        }

        cboJuguetes.setModel(juguetes);
        cboServicios.setModel(servicios);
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

    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        btnVolver = new javax.swing.JButton();
        pnlContenido = new javax.swing.JPanel();
        lblFondo = new javax.swing.JLabel();
        txtTitulo = new javax.swing.JLabel();
        lblNombre = new javax.swing.JLabel();
        txtNombre = new javax.swing.JTextField();
        lblPrecio = new javax.swing.JLabel();
        txtPrecio = new javax.swing.JTextField();
        lblSelecJuguete = new javax.swing.JLabel();
        cboJuguetes = new javax.swing.JComboBox<>();
        cboServicios = new javax.swing.JComboBox<>();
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
        txtTitulo.setForeground(new java.awt.Color(255, 255, 255));
        lblNombre.setForeground(new java.awt.Color(255, 255, 255));
        lblNombre.setFont(new java.awt.Font("Century Gothic", 0, 13));
        txtNombre.setBackground(new java.awt.Color(251, 237, 197));
        txtNombre.setForeground(new java.awt.Color(23, 20, 13));
        txtNombre.setFont(new java.awt.Font("Century Gothic", 0, 13));
        txtNombre.setDisabledTextColor(new java.awt.Color(23, 20, 13));
        lblPrecio.setForeground(new java.awt.Color(255, 255, 255));
        lblPrecio.setFont(new java.awt.Font("Century Gothic", 0, 13));
        txtPrecio.setBackground(new java.awt.Color(251, 237, 197));
        txtPrecio.setForeground(new java.awt.Color(23, 20, 13));
        txtPrecio.setFont(new java.awt.Font("Century Gothic", 0, 13));
        txtPrecio.setDisabledTextColor(new java.awt.Color(23, 20, 13));
        lblSelecJuguete.setForeground(new java.awt.Color(255, 255, 255));
        lblSelecJuguete.setFont(new java.awt.Font("Century Gothic", 0, 13));
        cboJuguetes.setBackground(new java.awt.Color(251, 237, 197));
        cboJuguetes.setForeground(new java.awt.Color(23, 20, 13));
        cboJuguetes.setFont(new java.awt.Font("Century Gothic", 0, 13));
        cboServicios.setBackground(new java.awt.Color(251, 237, 197));
        cboServicios.setForeground(new java.awt.Color(23, 20, 13));
        cboServicios.setFont(new java.awt.Font("Century Gothic", 0, 13));
        lblSelecServicio.setForeground(new java.awt.Color(255, 255, 255));
        lblSelecServicio.setFont(new java.awt.Font("Century Gothic", 0, 13));
        btnAgregarJuguete.setBackground(new java.awt.Color(25, 24, 22));
        btnAgregarJuguete.setFont(new java.awt.Font("Century Gothic", 1, 13));
        btnAgregarJuguete.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnAgregarJuguete.setContentAreaFilled(false);
        btnAgregarJuguete.setOpaque(true);
        btnAgregarJuguete.setForeground(new java.awt.Color(255, 255, 255));
        btnAgregarServicio.setBackground(new java.awt.Color(25, 24, 22));
        btnAgregarServicio.setFont(new java.awt.Font("Century Gothic", 1, 13));
        btnAgregarServicio.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnAgregarServicio.setContentAreaFilled(false);
        btnAgregarServicio.setOpaque(true);
        btnAgregarServicio.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setFont(new java.awt.Font("Century Gothic", 0, 13));
        tblComponentes.setForeground(new java.awt.Color(255, 255, 255));
        tblComponentes.setBackground(new java.awt.Color(25, 24, 22));
        tblComponentes.setGridColor(new java.awt.Color(57, 49, 38));
        tblComponentes.setSelectionBackground(new java.awt.Color(253, 216, 24));
        tblComponentes.setSelectionForeground(new java.awt.Color(23, 20, 13));
        tblComponentes.setFont(new java.awt.Font("Century Gothic", 0, 12));
        tblComponentes.setFillsViewportHeight(true);
        tblComponentes.setRowHeight(24);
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
        btnRegistrar.setBackground(new java.awt.Color(253, 216, 24));
        btnRegistrar.setFont(new java.awt.Font("Century Gothic", 1, 13));
        btnRegistrar.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnRegistrar.setContentAreaFilled(false);
        btnRegistrar.setOpaque(true);
        btnRegistrar.setForeground(new java.awt.Color(23, 20, 13));
        btnBuscar.setBackground(new java.awt.Color(25, 24, 22));
        btnBuscar.setFont(new java.awt.Font("Century Gothic", 1, 13));
        btnBuscar.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnBuscar.setContentAreaFilled(false);
        btnBuscar.setOpaque(true);
        btnBuscar.setForeground(new java.awt.Color(255, 255, 255));
        btnModificar.setBackground(new java.awt.Color(25, 24, 22));
        btnModificar.setFont(new java.awt.Font("Century Gothic", 1, 13));
        btnModificar.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnModificar.setContentAreaFilled(false);
        btnModificar.setOpaque(true);
        btnModificar.setForeground(new java.awt.Color(255, 255, 255));
        btnEliminar.setBackground(new java.awt.Color(25, 24, 22));
        btnEliminar.setFont(new java.awt.Font("Century Gothic", 1, 13));
        btnEliminar.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnEliminar.setContentAreaFilled(false);
        btnEliminar.setOpaque(true);
        btnEliminar.setForeground(new java.awt.Color(255, 255, 255));
        btnLimpiar.setBackground(new java.awt.Color(25, 24, 22));
        btnLimpiar.setFont(new java.awt.Font("Century Gothic", 1, 13));
        btnLimpiar.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnLimpiar.setContentAreaFilled(false);
        btnLimpiar.setOpaque(true);
        btnLimpiar.setForeground(new java.awt.Color(255, 255, 255));
        btnVerPaquetes.setBackground(new java.awt.Color(25, 24, 22));
        btnVerPaquetes.setFont(new java.awt.Font("Century Gothic", 1, 13));
        btnVerPaquetes.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnVerPaquetes.setContentAreaFilled(false);
        btnVerPaquetes.setOpaque(true);
        btnVerPaquetes.setForeground(new java.awt.Color(255, 255, 255));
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

        txtTitulo.setFont(new java.awt.Font("Century Gothic", 1, 18));
        txtTitulo.setText("GESTIÓN DE PAQUETES PROMOCIONALES");

        lblNombre.setText("Nombre del paquete");

        lblPrecio.setText("Precio promocional (S/)");

        lblSelecJuguete.setText("Seleccionar juguete");

        cboJuguetes.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Seleccione..." }));

        cboServicios.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Seleccione..." }));

        lblSelecServicio.setText("Seleccionar servicio");

        btnAgregarJuguete.setText("Agregar juguete");
        btnAgregarJuguete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAgregarJugueteActionPerformed(evt);
            }
        });

        btnAgregarServicio.setText("Agregar servicio");
        btnAgregarServicio.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAgregarServicioActionPerformed(evt);
            }
        });

        jLabel2.setText("Componentes agregados");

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

        lblCodigoQuitar.setText("Código a quitar");

        btnQuitarComponente.setText("Quitar componente");
        btnQuitarComponente.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnQuitarComponenteActionPerformed(evt);
            }
        });

        btnRegistrar.setText("Registrar");
        btnRegistrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegistrarActionPerformed(evt);
            }
        });

        btnBuscar.setText("Buscar");
        btnBuscar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscarActionPerformed(evt);
            }
        });

        btnModificar.setText("Modificar");
        btnModificar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnModificarActionPerformed(evt);
            }
        });

        btnEliminar.setText("Eliminar");
        btnEliminar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarActionPerformed(evt);
            }
        });

        btnLimpiar.setText("Limpiar");
        btnLimpiar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimpiarActionPerformed(evt);
            }
        });

        btnVerPaquetes.setText("Ver paquetes");
        btnVerPaquetes.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnVerPaquetesActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(pnlContenido);
        pnlContenido.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(61, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(txtTitulo)
                        .addGap(87, 87, 87))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(layout.createSequentialGroup()
                            .addComponent(lblCodigoQuitar)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(txtCodigoQuitar, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(btnQuitarComponente))
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(lblNombre, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtNombre, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblPrecio, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 155, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtPrecio, javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addGroup(layout.createSequentialGroup()
                                            .addComponent(cboJuguetes, javax.swing.GroupLayout.PREFERRED_SIZE, 228, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                            .addComponent(lblSelecJuguete, javax.swing.GroupLayout.PREFERRED_SIZE, 127, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addGap(157, 157, 157)))
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(btnAgregarJuguete, javax.swing.GroupLayout.PREFERRED_SIZE, 228, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(56, 56, 56)))
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(btnAgregarServicio, javax.swing.GroupLayout.PREFERRED_SIZE, 228, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(cboServicios, javax.swing.GroupLayout.PREFERRED_SIZE, 228, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(lblSelecServicio, javax.swing.GroupLayout.PREFERRED_SIZE, 139, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addComponent(jLabel2, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 169, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(btnRegistrar, javax.swing.GroupLayout.PREFERRED_SIZE, 114, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(btnVerPaquetes, javax.swing.GroupLayout.PREFERRED_SIZE, 133, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(18, 18, 18)
                                        .addComponent(btnLimpiar))
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(btnBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, 114, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(18, 18, 18)
                                        .addComponent(btnModificar, javax.swing.GroupLayout.PREFERRED_SIZE, 114, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(18, 18, 18)
                                        .addComponent(btnEliminar, javax.swing.GroupLayout.PREFERRED_SIZE, 114, javax.swing.GroupLayout.PREFERRED_SIZE)))))))
                .addGap(59, 59, 59))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(51, Short.MAX_VALUE)
                .addComponent(txtTitulo)
                .addGap(31, 31, 31)
                .addComponent(lblNombre)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(lblPrecio)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtPrecio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblSelecJuguete)
                    .addComponent(lblSelecServicio))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cboJuguetes, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cboServicios, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnAgregarJuguete)
                    .addComponent(btnAgregarServicio))
                .addGap(34, 34, 34)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 206, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblCodigoQuitar)
                    .addComponent(txtCodigoQuitar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnQuitarComponente))
                .addGap(32, 32, 32)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnRegistrar)
                    .addComponent(btnModificar)
                    .addComponent(btnEliminar)
                    .addComponent(btnBuscar))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnLimpiar)
                    .addComponent(btnVerPaquetes))
                .addGap(48, 48, 48))
        );

        getContentPane().add(btnVolver, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 770, 110, 28));
        getContentPane().add(pnlContenido, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 675, 760));

        lblFondo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/bg-vertical.png"))); // NOI18N
        getContentPane().add(lblFondo, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 675, 818));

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
        int posicion = cboJuguetes.getSelectedIndex();

        if (posicion <= 0) {
            JOptionPane.showMessageDialog(this, "Debe seleccionar un juguete.");
            return;
        }

        Juguete j = gestionJuguetes.getJuguete(posicion - 1);

        paqueteActual.agregarJuguete(j);

        JOptionPane.showMessageDialog(this,
                paqueteActual.getMensaje());

        cargarTabla();
    }//GEN-LAST:event_btnAgregarJugueteActionPerformed

    private void btnAgregarServicioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgregarServicioActionPerformed
        int posicion = cboServicios.getSelectedIndex();

        if (posicion <= 0) {
            JOptionPane.showMessageDialog(this, "Debe seleccionar un servicio.");
            return;
        }

        ServicioAdicional s = gestionServicios.getServicio(posicion - 1);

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
    private javax.swing.JButton btnVolver;
    private javax.swing.JLabel lblFondo;
    private javax.swing.JPanel pnlContenido;
    private javax.swing.JButton btnAgregarJuguete;
    private javax.swing.JButton btnAgregarServicio;
    private javax.swing.JButton btnBuscar;
    private javax.swing.JButton btnEliminar;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JButton btnModificar;
    private javax.swing.JButton btnQuitarComponente;
    private javax.swing.JLabel lblCodigoQuitar;
    private javax.swing.JTextField txtCodigoQuitar;
    private javax.swing.JButton btnRegistrar;
    private javax.swing.JButton btnVerPaquetes;
    private javax.swing.JComboBox<String> cboJuguetes;
    private javax.swing.JComboBox<String> cboServicios;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblNombre;
    private javax.swing.JLabel lblPrecio;
    private javax.swing.JLabel lblSelecJuguete;
    private javax.swing.JLabel lblSelecServicio;
    private javax.swing.JTable tblComponentes;
    private javax.swing.JTextField txtNombre;
    private javax.swing.JTextField txtPrecio;
    private javax.swing.JLabel txtTitulo;
    // End of variables declaration//GEN-END:variables


}
