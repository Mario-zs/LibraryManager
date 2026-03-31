package dao;

import util.Conexion;
import util.Seguridad;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UsuarioDAO {
    
    public boolean validarLogin(String username, String password){
        
        String sql = "SELECT * FROM usuario WHERE username = ? AND password = ?";
        
        try (Connection cn = Conexion.conectar(); PreparedStatement pst = cn.prepareStatement(sql)){
            
            String hash = Seguridad.generarHash(password);
            
            pst.setString(1, username);
            pst.setString(2, hash);
            
            ResultSet rs = pst.executeQuery();
            
            return rs.next();
            
        } catch (SQLException e) {
            throw new RuntimeException("Error al validar el login ", e);
        }
        
    }
    
}
