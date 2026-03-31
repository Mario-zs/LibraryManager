package controller;

import view.AgregarLibro;
import dao.LibroDAO;
import java.awt.Color;
import model.Libro;
import view.Principal;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.List;

public class LibroController {

    private Principal view;
    private LibroDAO dao;
    private DefaultTableModel model;

    public LibroController(Principal view) {
        this.view = view;
        this.dao = new LibroDAO();

        initController();
        cargarDatos();
    }

    private void initController() {

        // Buscar
        view.getBtnBuscar().addActionListener(e -> filtrar());

        // Disponibles
        view.getCheckDisponibles().addActionListener(e -> filtrar());

        // Abrir en modo agregar
        view.getBtnAgregar().addActionListener(e -> abrirDialogAgregar());

        // Abrir en modo editar
        view.getTabla().addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                if (evt.getClickCount() == 2) {
                    abrirDialogoEditar();
                }
            }
        });

        // Generar reporte
        view.getBtnReporte().addActionListener(e -> generarReporte());

    }

    // Cargar datos
    public void cargarDatos() {

        List<Libro> lista = dao.obtenerTodos();
        actualizarTabla(lista);

    }

    // Filtrar
    public void filtrar() {

        String texto = view.getTextoFiltro();
        boolean disponibles = view.isDisponibles();

        List<Libro> lista = dao.buscar(texto, disponibles);
        actualizarTabla(lista);

    }

    // Tabla
    public void actualizarTabla(List<Libro> lista) {

        model = (DefaultTableModel) view.getTabla().getModel();
        model.setRowCount(0);

        int totalTitulos = 0;
        int totalUnidades = 0;
        double valorTotal = 0;

        for (Libro l : lista) {

            model.addRow(new Object[]{
                l.getId(),
                l.getIsbn(),
                l.getTitulo(),
                l.getAutor(),
                l.getEditorial(),
                l.getPrecio(),
                l.getStock()
            });

            totalTitulos++;
            totalUnidades += l.getStock();
            valorTotal += l.getPrecio() * l.getStock();

        }

        view.setTotalLibros(String.valueOf(totalTitulos));
        view.setValorTotal(String.format("$ %.2f", valorTotal));

    }

    // Abrir en modo Agregar
    public void abrirDialogAgregar() {

        AgregarLibro dialog = new AgregarLibro(view, true);

        // Asignar titulo a la ventana
        dialog.getLblTitulo().setText("Agregar libro");
        dialog.setTitle("Librería - Agregar libro");

        // Listener para Guardar
        dialog.getBtnGuardar().addActionListener(e -> {
            try {

                if (!validarCampos(dialog)) {
                    return;
                }

                int continuar = JOptionPane.showConfirmDialog(
                        dialog,
                        "¿Deseas agregar el libro \"" + dialog.getTitulo() + "\"?",
                        "Confirmar registro",
                        JOptionPane.YES_NO_OPTION,
                        JOptionPane.QUESTION_MESSAGE
                );

                if (continuar == JOptionPane.YES_OPTION) {

                    Libro libro = obtenerDatosDialogo(dialog);
                    dao.guardar(libro);

                    JOptionPane.showMessageDialog(
                            view,
                            "El libro \"" + libro.getTitulo() + "\" fue agregado correctamente.",
                            "Registro exitoso",
                            JOptionPane.INFORMATION_MESSAGE
                    );

                    dialog.dispose();
                    cargarDatos();               // Refrescar tabla

                }

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(view,
                        "Error al guardar: " + ex.getMessage(),
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        });

        // Listener para Cancelar
        dialog.getBtnCancelar().addActionListener(e -> dialog.dispose());

        dialog.setVisible(true);   // ← Esto debe ser lo ÚLTIMO
    }

    // Abrir en modo Editar
    public void abrirDialogoEditar() {

        int fila = view.getTabla().getSelectedRow();

        if (fila == -1) {
            return;
        }

        int id = Integer.parseInt(view.getTabla().getValueAt(fila, 0).toString());

        Libro libro = dao.obtenerTodos().stream().filter(l -> l.getId() == id).findFirst().orElse(null);

        if (libro == null) {
            return;
        }

        AgregarLibro dialog = new AgregarLibro(view, true);
        dialog.setLibro(libro);

        // Asignar titulo a la ventana
        dialog.getLblTitulo().setText("Editar libro");
        dialog.setTitle("Librería - Editar libro");

        dialog.getBtnGuardar().addActionListener(e -> {

            try {

                if (!validarCampos(dialog)) {
                    return;
                }

                int continuar = JOptionPane.showConfirmDialog(
                        dialog,
                        "¿Deseas guardar los cambios en \"" + dialog.getTitulo() + "\"?",
                        "Confirmar actualización",
                        JOptionPane.YES_NO_OPTION,
                        JOptionPane.QUESTION_MESSAGE
                );

                if (continuar == JOptionPane.YES_OPTION) {

                    Libro actualizado = obtenerDatosDialogo(dialog);
                    actualizado.setId(dialog.getIdLibro());

                    dao.actualizar(actualizado);

                    JOptionPane.showMessageDialog(
                            view,
                            "Los cambios en \"" + actualizado.getTitulo() + "\" se guardaron correctamente.",
                            "Actualización exitosa",
                            JOptionPane.INFORMATION_MESSAGE
                    );

                    dialog.dispose();
                    cargarDatos();

                }

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(view, ex.getMessage());
            }

        });

        dialog.getBtnEliminar().addActionListener(e -> {

            try {

                int eliminar = JOptionPane.showConfirmDialog(
                        dialog,
                        "¿Estás seguro de que deseas eliminar \"" + dialog.getTitulo() + "\"?",
                        "Confirmar eliminación",
                        JOptionPane.YES_NO_OPTION,
                        JOptionPane.WARNING_MESSAGE
                );

                if (eliminar == JOptionPane.YES_OPTION) {
                    dao.eliminar(id);

                    JOptionPane.showMessageDialog(
                            dialog,
                            "El libro \"" + dialog.getTitulo() + "\" fue eliminado correctamente.",
                            "Eliminación exitosa",
                            JOptionPane.INFORMATION_MESSAGE
                    );

                    dialog.dispose();
                    cargarDatos();
                }

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(view, ex.getMessage());
            }

        });

        dialog.getBtnCancelar().addActionListener(e -> dialog.dispose());

        dialog.setVisible(true);

    }

    // Obtener datos Dialog
    private Libro obtenerDatosDialogo(AgregarLibro dialog) {

        if (dialog.getIsbn().isEmpty() || dialog.getTitulo().isEmpty() || dialog.getAutor().isEmpty()) {
            throw new RuntimeException("Campos obligatorios vacíos");
        }

        Libro l = new Libro();

        l.setIsbn(dialog.getIsbn());
        l.setTitulo(dialog.getTitulo());
        l.setAutor(dialog.getAutor());
        l.setEditorial(dialog.getEditorial());

        try {
            l.setPrecio(Double.parseDouble(dialog.getPrecio()));
            l.setStock(Integer.parseInt(dialog.getStock()));
        } catch (NumberFormatException e) {
            throw new RuntimeException("Precio o stock inválido");
        }

        return l;

    }

    private void generarReporte() {
        String texto = view.getTextoFiltro();
        boolean disponibles = view.isDisponibles();

        List<Libro> lista = dao.buscar(texto, disponibles);

        util.GenerarPDF.generar(lista, texto, disponibles);

        JOptionPane.showMessageDialog(
                view,
                "El reporte en PDF se generó correctamente y fue guardado en tu escritorio.",
                "Reporte generado",
                JOptionPane.INFORMATION_MESSAGE
        );

    }

    // Validar campos
    public boolean validarCampos(AgregarLibro dialog) {

        boolean hayErrores = false;
        StringBuilder mensajeError = new StringBuilder();

        // Validación de campos obligatorios
        if (dialog.getTxtIsbn().getText().trim().isEmpty()) {
            dialog.getTxtIsbn().setBackground(Color.red);
            mensajeError.append("• Llenar ISBN\n");
            hayErrores = true;
        }
        if (dialog.getTxtTitulo().getText().trim().isEmpty()) {
            dialog.getTxtTitulo().setBackground(Color.red);
            mensajeError.append("• Llenar Título\n");
            hayErrores = true;
        }
        if (dialog.getTxtAutor().getText().trim().isEmpty()) {
            dialog.getTxtAutor().setBackground(Color.red);
            mensajeError.append("• Llenar Autor\n");
            hayErrores = true;
        }
        if (dialog.getTxtEditorial().getText().trim().isEmpty()) {
            dialog.getTxtEditorial().setBackground(Color.red);
            mensajeError.append("• Llenar Editorial\n");
            hayErrores = true;
        }

        // === Validación de Precio ===
        String precioStr = dialog.getTxtPrecio().getText().trim();
        if (precioStr.isEmpty()) {
            dialog.getTxtPrecio().setBackground(Color.red);
            mensajeError.append("• Llenar Precio\n");
            hayErrores = true;
        } else {
            try {
                double precio = Double.parseDouble(precioStr);
                if (precio < 0) {
                    dialog.getTxtPrecio().setBackground(Color.red);
                    mensajeError.append("• El precio no puede ser negativo\n");
                    hayErrores = true;
                }
            } catch (NumberFormatException e) {
                dialog.getTxtPrecio().setBackground(Color.red);
                mensajeError.append("• El precio debe ser un número válido\n");
                hayErrores = true;
            }
        }

        // Validación de Stock
        String stockStr = dialog.getTxtStock().getText().trim();
        if (stockStr.isEmpty()) {
            dialog.getTxtStock().setBackground(Color.red);
            mensajeError.append("• Llenar Stock\n");
            hayErrores = true;
        } else {
            try {
                int stock = Integer.parseInt(stockStr);
                if (stock < 0) {
                    dialog.getTxtStock().setBackground(Color.red);
                    mensajeError.append("• El stock no puede ser negativo\n");
                    hayErrores = true;
                }
            } catch (NumberFormatException e) {
                dialog.getTxtStock().setBackground(Color.red);
                mensajeError.append("• El stock debe ser un número entero válido\n");
                hayErrores = true;
            }
        }

        // Validación de ISBN
        if (!validarIsbn(dialog.getTxtIsbn().getText().trim())) {
            dialog.getTxtIsbn().setBackground(Color.red);
            mensajeError.append("• ISBN inválido (debe ser ISBN-10 o ISBN-13 válido)\n");
            hayErrores = true;
        }

        //
        if (hayErrores) {
            JOptionPane.showMessageDialog(
                    dialog,
                    "Por favor corrige los siguientes errores:\n\n" + mensajeError.toString(),
                    "Campos inválidos",
                    JOptionPane.ERROR_MESSAGE
            );
            
            limpiarCampos(dialog);
            return false;
        }

        return true;
    }

    // Validar ISBN
    public boolean validarIsbn(String isbn) {
        if (isbn == null || isbn.isEmpty()) {
            return false;
        }

        // Quitar guiones y espacios
        String cleanIsbn = isbn.replace("-", "").replace(" ", "");

        // Validar ISBN-10
        if (cleanIsbn.length() == 10) {
            // Los primeros 9 deben ser dígitos
            for (int i = 0; i < 9; i++) {
                if (!Character.isDigit(cleanIsbn.charAt(i))) {
                    return false;
                }
            }
            // El último puede ser dígito o 'X'
            char lastChar = cleanIsbn.charAt(9);
            if (!(Character.isDigit(lastChar) || lastChar == 'X')) {
                return false;
            }
            return true;

        }

        // Validar ISBN-13
        if (cleanIsbn.length() == 13) {
            // Todos deben ser dígitos
            for (int i = 0; i < 13; i++) {
                if (!Character.isDigit(cleanIsbn.charAt(i))) {
                    return false;
                }
            }
            return true;
        }

        // Si no es ni ISBN-10 ni ISBN-13
        return false;
    }

    public void limpiarCampos(AgregarLibro dialog) {
        dialog.getTxtIsbn().setBackground(Color.white);
        dialog.getTxtTitulo().setBackground(Color.white);
        dialog.getTxtAutor().setBackground(Color.white);
        dialog.getTxtEditorial().setBackground(Color.white);
        dialog.getTxtPrecio().setBackground(Color.white);
        dialog.getTxtStock().setBackground(Color.white);
    }

}
