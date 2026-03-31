package controller;

import dao.UsuarioDAO;
import java.awt.Color;
import javax.swing.JOptionPane;
import view.Login;

import view.Principal;

public class LoginController {

    private Login view;
    private UsuarioDAO usuarioDAO;

    private Principal principal;

    public LoginController(Login view) {
        this.view = view;
        this.usuarioDAO = new UsuarioDAO();

        this.principal = new Principal();

        initController();
    }

    private void initController() {
        view.getBtnIngresar().addActionListener(e -> login());
    }

    private void login() {

        boolean continuar = validarCampos();

        if (continuar) {

            String username = view.getUsername();
            String password = view.getPassword();

            boolean valido = usuarioDAO.validarLogin(username, password);

            if (valido) {
                view.dispose();
                password = null;

                new LibroController(principal);
                principal.setVisible(true);

            } else {
                JOptionPane.showMessageDialog(
                        view,
                        "El usuario o la contraseña no son correctos.\nPor favor, verifica tus datos e inténtalo de nuevo.",
                        "Acceso denegado",
                        JOptionPane.WARNING_MESSAGE
                );

            }

        }

    }

    private boolean validarCampos() {

        int validacion = 0;

        if (view.getUser().isEmpty()) {
            validacion++;
            view.getTxtUser().setBackground(Color.red);
        }

        if (view.getPass().isEmpty()) {
            validacion++;
            view.getTxtPass().setBackground(Color.red);
        }

        if (validacion == 0) {
            return true;
        } else {
            JOptionPane.showMessageDialog(
                    view,
                    "Debes llenar todos los campos obligatorios antes de continuar.",
                    "Campos incompletos",
                    JOptionPane.ERROR_MESSAGE
            );

            view.getTxtUser().setBackground(Color.white);
            view.getTxtPass().setBackground(Color.white);
            return false;
        }

    }

}
