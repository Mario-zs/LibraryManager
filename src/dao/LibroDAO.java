package dao;

import util.Conexion;
import model.Libro;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LibroDAO {
    
    // Agregar libro
    public void guardar(Libro libro){
        
        String sql = "INSERT INTO libros (isbn, titulo, autor, editorial, precio, stock) VALUES (?,?,?,?,?,?)";
        
        try (Connection cn = Conexion.conectar(); PreparedStatement pst = cn.prepareStatement(sql)){
            
            pst.setString(1, libro.getIsbn());
            pst.setString(2, libro.getTitulo());
            pst.setString(3, libro.getAutor());
            pst.setString(4, libro.getEditorial());
            pst.setDouble(5, libro.getPrecio());
            pst.setInt(6, libro.getStock());
            
            pst.executeUpdate();
            
        } catch (SQLException e) {
            if(e.getMessage().contains("UNIQUE")){
                throw new RuntimeException("El ISBN ya existe.");
            }
            throw new RuntimeException("Error al guardar libro", e);
        }
        
    }
    
    // Actualizar información del libro
    public void actualizar(Libro libro){
        
        String sql = "UPDATE libros SET isbn=?, titulo=?, autor=?, editorial=?, precio=?, stock=? WHERE id=?";
        
        try (Connection cn = Conexion.conectar(); PreparedStatement pst = cn.prepareStatement(sql)){
            
            pst.setString(1, libro.getIsbn());
            pst.setString(2, libro.getTitulo());
            pst.setString(3, libro.getAutor());
            pst.setString(4, libro.getEditorial());
            pst.setDouble(5, libro.getPrecio());
            pst.setInt(6, libro.getStock());
            pst.setInt(7, libro.getId());
            
            pst.executeUpdate();
            
        } catch (SQLException e) {
            throw new RuntimeException("Error al actualizar libro ", e);
        }
        
    }
    
    // Eliminar libro
    public void eliminar(int id){
        
        String sql = "DELETE FROM libros WHERE id = ?";
        
        try (Connection cn = Conexion.conectar(); PreparedStatement pst = cn.prepareStatement(sql)){
            
            pst.setInt(1, id);
            pst.executeUpdate();
            
        } catch (SQLException e) {
            throw new RuntimeException("Error al eliminar libro ", e);
        }
        
    }
    
    // Obtener todos los libros
    public List<Libro> obtenerTodos(){
        
        List<Libro> lista = new ArrayList<>();
        String sql = "SELECT * FROM libros";
        
        try (Connection cn = Conexion.conectar(); Statement st = cn.createStatement(); ResultSet rs = st.executeQuery(sql)){
            
            while(rs.next()){
                lista.add(mapearLibro(rs));
            }
            
        } catch (SQLException e) {
            throw new RuntimeException("Error al obtener libros ", e);
        }
        
        return lista;
        
    }
    
    // Buscar libros por filtro y disponibilidad
    public List<Libro> buscar(String texto, boolean disponible){
        
        List<Libro> lista = new ArrayList<>();
        String sql = "SELECT * FROM libros WHERE (titulo LIKE ? OR autor LIKE ? OR isbn LIKE ?) AND (? = 0 OR stock > 0)";
        
        try (Connection cn = Conexion.conectar(); PreparedStatement pst = cn.prepareStatement(sql)){
            
            String filtro = "%" + texto + "%";
            
            pst.setString(1, filtro);
            pst.setString(2, filtro);
            pst.setString(3, filtro);
            pst.setInt(4, disponible ? 1 : 0);
            
            ResultSet rs = pst.executeQuery();
            
            while(rs.next()){
                lista.add(mapearLibro(rs));
            }
            
        } catch (SQLException e) {
            throw new RuntimeException("Error al buscar libros ", e);
        }
        
        return lista;
        
    }
    
    // Mapear libros
    public Libro mapearLibro(ResultSet rs) throws SQLException {
        
        Libro libro = new Libro();
        
        libro.setId(rs.getInt("id"));
        libro.setIsbn(rs.getString("isbn"));
        libro.setTitulo(rs.getString("titulo"));
        libro.setAutor(rs.getString("autor"));
        libro.setEditorial(rs.getString("editorial"));
        libro.setPrecio(rs.getDouble("precio"));
        libro.setStock(rs.getInt("stock"));
        
        return libro;
        
    }
    
}
