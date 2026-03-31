package app;

import controller.LoginController;
import view.Login;

public class Main {
    
    public static void main(String[] args){
        
        Login view = new Login();
        new LoginController(view);
        view.setVisible(true);
        
    }
    
}
