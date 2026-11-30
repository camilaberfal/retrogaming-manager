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

        cboJuguetes.setModel(new ModeloOpciones(cboJuguetes, cboJuguetes.getItemAt(0)));
        cboServicios.setModel(new ModeloOpciones(cboServicios, cboServicios.getItemAt(0)));

        paqueteActual = new PaquetePromocional("", 0);
        nombreOriginal = "";

        cargarTabla();

    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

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

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        txtTitulo.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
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

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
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
                            .addComponent(lblNombre, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtNombre, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblPrecio, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 139, javax.swing.GroupLayout.PREFERRED_SIZE)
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

            cboJuguetes.setModel(new ModeloOpciones(cboJuguetes, cboJuguetes.getItemAt(0)));
            cboServicios.setModel(new ModeloOpciones(cboServicios, cboServicios.getItemAt(0)));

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

    // Variables declaration - do not modify//GEN-BEGIN:variables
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
