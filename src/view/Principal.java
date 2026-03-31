package view;

import java.awt.Image;
import java.awt.Toolkit;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;

public class Principal extends javax.swing.JFrame {

    public Principal() {
        initComponents();

        configurarTabla();

        setLocationRelativeTo(null);
        setResizable(false);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        try {
            ImageIcon logo = new ImageIcon(getClass().getResource("/images/logo.png"));
            Icon icono = new ImageIcon(logo.getImage().getScaledInstance(60, 60, Image.SCALE_SMOOTH));
            jLabel_icono.setIcon(icono);
        } catch (Exception e) {
            // Si falla la imagen, simplemente no muestra logo
        }

        jMenuItem_ayuda.addActionListener(e -> abrirAyuda());
        jMenuItem_acercaDe.addActionListener(e -> abrirAcercaDe());

    }

    @Override
    public Image getIconImage() {
        Image icono = Toolkit.getDefaultToolkit().getImage(ClassLoader.getSystemResource("images/logo.png"));
        return icono;
    }

    // Configurar la tabla para el ID del libro
    private void configurarTabla() {

        DefaultTableModel modelo = new DefaultTableModel(
                new Object[][]{},
                new String[]{
                    "ID", "ISBN", "Título", "Autor", "Editorial", "Precio", "Stock"
                }
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        jTable_inventario.setModel(modelo);

        // Ocultar ID
        TableColumn columnId = jTable_inventario.getColumnModel().getColumn(0);
        columnId.setMinWidth(0);
        columnId.setMaxWidth(0);
        columnId.setPreferredWidth(0);
    }

    // Texto de busqueda
    public String getTextoFiltro() {
        return txt_filtro.getText().trim();
    }

    // Checkbox
    public boolean isDisponibles() {
        return checkBox_disponibilidad.isSelected();
    }

    // Tabla
    public javax.swing.JTable getTabla() {
        return jTable_inventario;
    }

    // Botones
    public javax.swing.JButton getBtnBuscar() {
        return btn_buscar;
    }

    public javax.swing.JButton getBtnAgregar() {
        return btn_agregar;
    }

    public javax.swing.JButton getBtnReporte() {
        return btn_generarReporte;
    }

    public javax.swing.JCheckBox getCheckDisponibles() {
        return checkBox_disponibilidad;
    }

    // Labels (para actualizar datos)
    public void setTotalLibros(String texto) {
        jLabel_totalLibros.setText("Total de titulos: " + texto);
    }

    public void setValorTotal(String texto) {
        jLabel_valorTotal.setText("Valor del inventario: " + texto);
    }

    // Abrir Dialog en modo Ayuda
    public void abrirAyuda() {
        String contenido = """
        • Agregar libros:
        Usa el botón "+ Agregar Libro" para registrar un libro con su información.
                           
        • Editar o eliminar:
        Haz doble clic sobre un libro en la tabla para abrir la ventana donde puedes editar o eliminar el registro.
                           
        • Búsqueda:
        Puedes buscar libros por título, autor o ISBN usando el campo de búsqueda.
                           
        • Filtrar disponibles:
        Marca la opción "Mostrar solo libros disponibles" para mostrar solo libros con stock mayor a cero.
                           
        • Reporte PDF:
        El botón "Generar reporte" crea un archivo PDF en el escritorio con:
        - Resumen del inventario (títulos, unidades y valor total)
        - Lista de libros (según los filtros aplicados)
        - Total por cada libro (precio × stock)
                           
        • Guardado automático:
        Los datos se guardan automáticamente y se cargan al abrir la aplicación.
                           
        • Ubicación de la base de datos:
        La base de datos se crea automáticamente en la misma carpeta donde se ejecuta el programa.
        Si el archivo de la aplicación (.jar) se mueve a otra ubicación, se generará una nueva base de datos vacía en esa carpeta.
        Para conservar la información, asegúrate de mantener el archivo en la misma ubicación o copiar también el archivo "libreria.db".
                                     
        • Nota:
        - El reporte PDF respeta los filtros y búsqueda aplicados en pantalla.      
        - Para restablecer el filtro de búsqueda basta con borrar el texto del campo y presionar "Buscar"         
        """;

        new DialogInfo(this, true, "Librería - Ayuda - Cómo usar", "Cómo usar", contenido).setVisible(true);

    }

    // Abrir Dialog en modo Acerca de
    public void abrirAcercaDe() {
        String contenido = """
    Sistema de Inventario para Librería v1.0
    
    Aplicación de escritorio para la gestión y control del inventario de una librería.
    Permite registrar, editar y eliminar libros, realizar búsquedas por ISBN, autor o título,
    y generar reportes en formato PDF del inventario.
    
    Desarrollado por Mario Alberto Melgarejo Villaseñor © 2026
    
    Tecnologías utilizadas:
    - Java
    - Swing
    - SQLite
    - Apache PDFBox
    
    Características principales:
    - Gestión completa de libros (CRUD)
    - Búsqueda y filtrado de inventario
    - Generación de reportes PDF
    - Almacenamiento local de datos
    
    Este software es de uso personal.
    
    Se recomienda realizar respaldos periódicos de la base de datos.
    El desarrollador no se responsabiliza por la pérdida de información.
                           
    Licencia:
    Uso personal y educativo.
    """;
        
        new DialogInfo(this, true, "Librería - Ayuda - Acerca de", "Acerca de", contenido).setVisible(true);

    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel_icono = new javax.swing.JLabel();
        jLabel_titulo = new javax.swing.JLabel();
        txt_filtro = new javax.swing.JTextField();
        jLabel_buscar = new javax.swing.JLabel();
        btn_buscar = new javax.swing.JButton();
        btn_agregar = new javax.swing.JButton();
        checkBox_disponibilidad = new javax.swing.JCheckBox();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable_inventario = new javax.swing.JTable();
        jLabel_totalLibros = new javax.swing.JLabel();
        jLabel_valorTotal = new javax.swing.JLabel();
        btn_generarReporte = new javax.swing.JButton();
        jLabel_wallpaper = new javax.swing.JLabel();
        jMenuBar1 = new javax.swing.JMenuBar();
        jMenu1 = new javax.swing.JMenu();
        jMenuItem_ayuda = new javax.swing.JMenuItem();
        jMenuItem_acercaDe = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Librería - Inventario");
        setIconImage(getIconImage());
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        getContentPane().add(jLabel_icono, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 20, 60, 60));

        jLabel_titulo.setFont(new java.awt.Font("Serif", 0, 36)); // NOI18N
        jLabel_titulo.setForeground(new java.awt.Color(93, 64, 55));
        jLabel_titulo.setText("Bienvenido");
        getContentPane().add(jLabel_titulo, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 25, -1, -1));

        txt_filtro.setFont(new java.awt.Font("Serif", 0, 18)); // NOI18N
        txt_filtro.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        txt_filtro.setToolTipText("");
        txt_filtro.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        getContentPane().add(txt_filtro, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 110, 370, 30));

        jLabel_buscar.setFont(new java.awt.Font("Serif", 0, 24)); // NOI18N
        jLabel_buscar.setForeground(new java.awt.Color(93, 64, 55));
        jLabel_buscar.setText("Buscar:");
        getContentPane().add(jLabel_buscar, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 110, -1, 30));

        btn_buscar.setBackground(new java.awt.Color(76, 175, 80));
        btn_buscar.setFont(new java.awt.Font("Serif", 0, 18)); // NOI18N
        btn_buscar.setForeground(new java.awt.Color(255, 255, 255));
        btn_buscar.setText("Buscar");
        getContentPane().add(btn_buscar, new org.netbeans.lib.awtextra.AbsoluteConstraints(580, 110, 100, 30));

        btn_agregar.setBackground(new java.awt.Color(76, 175, 80));
        btn_agregar.setFont(new java.awt.Font("Serif", 0, 18)); // NOI18N
        btn_agregar.setForeground(new java.awt.Color(242, 242, 242));
        btn_agregar.setText("+ Agregar Libro");
        getContentPane().add(btn_agregar, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 160, -1, 30));

        checkBox_disponibilidad.setFont(new java.awt.Font("Serif", 0, 16)); // NOI18N
        checkBox_disponibilidad.setText("Mostrar solo libros disponibles");
        getContentPane().add(checkBox_disponibilidad, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 160, -1, 30));

        jScrollPane1.setBorder(null);
        jScrollPane1.setPreferredSize(new java.awt.Dimension(740, 300));

        jTable_inventario.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ISBN", "Título", "Autor", "Editorial", "Precio", "Stock"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(jTable_inventario);

        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 220, 740, 300));

        jLabel_totalLibros.setFont(new java.awt.Font("Serif", 0, 18)); // NOI18N
        jLabel_totalLibros.setForeground(new java.awt.Color(93, 64, 55));
        jLabel_totalLibros.setText("Total de libros: ");
        getContentPane().add(jLabel_totalLibros, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 550, -1, -1));

        jLabel_valorTotal.setFont(new java.awt.Font("Serif", 0, 18)); // NOI18N
        jLabel_valorTotal.setForeground(new java.awt.Color(93, 64, 55));
        jLabel_valorTotal.setText("Valor del inventario: ");
        getContentPane().add(jLabel_valorTotal, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 550, -1, -1));

        btn_generarReporte.setBackground(new java.awt.Color(96, 125, 139));
        btn_generarReporte.setFont(new java.awt.Font("Serif", 0, 18)); // NOI18N
        btn_generarReporte.setForeground(new java.awt.Color(255, 255, 255));
        btn_generarReporte.setText("Generar reporte");
        getContentPane().add(btn_generarReporte, new org.netbeans.lib.awtextra.AbsoluteConstraints(620, 545, 150, 35));

        jLabel_wallpaper.setBackground(new java.awt.Color(253, 246, 227));
        jLabel_wallpaper.setOpaque(true);
        getContentPane().add(jLabel_wallpaper, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 800, 600));

        jMenuBar1.setBackground(new java.awt.Color(93, 64, 55));
        jMenuBar1.setForeground(new java.awt.Color(255, 255, 255));
        jMenuBar1.setOpaque(true);

        jMenu1.setForeground(new java.awt.Color(255, 255, 255));
        jMenu1.setText("Ayuda");

        jMenuItem_ayuda.setForeground(new java.awt.Color(93, 64, 55));
        jMenuItem_ayuda.setText("Cómo usar");
        jMenuItem_ayuda.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItem_ayudaActionPerformed(evt);
            }
        });
        jMenu1.add(jMenuItem_ayuda);

        jMenuItem_acercaDe.setForeground(new java.awt.Color(93, 64, 55));
        jMenuItem_acercaDe.setText("Acerca de");
        jMenu1.add(jMenuItem_acercaDe);

        jMenuBar1.add(jMenu1);

        setJMenuBar(jMenuBar1);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jMenuItem_ayudaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItem_ayudaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jMenuItem_ayudaActionPerformed

    /**
     * @param args the command line arguments
     */

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btn_agregar;
    private javax.swing.JButton btn_buscar;
    private javax.swing.JButton btn_generarReporte;
    private javax.swing.JCheckBox checkBox_disponibilidad;
    private javax.swing.JLabel jLabel_buscar;
    private javax.swing.JLabel jLabel_icono;
    private javax.swing.JLabel jLabel_titulo;
    private javax.swing.JLabel jLabel_totalLibros;
    private javax.swing.JLabel jLabel_valorTotal;
    private javax.swing.JLabel jLabel_wallpaper;
    private javax.swing.JMenu jMenu1;
    private javax.swing.JMenuBar jMenuBar1;
    private javax.swing.JMenuItem jMenuItem_acercaDe;
    private javax.swing.JMenuItem jMenuItem_ayuda;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable_inventario;
    private javax.swing.JTextField txt_filtro;
    // End of variables declaration//GEN-END:variables
}
