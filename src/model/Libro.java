package model;

public class Libro {
    
    private int id;
    private String isbn;
    private String titulo;
    private String autor;
    private String editorial;
    private double precio;
    private int stock;
    
    // Constructor vacío
    public Libro(){
        
    }
    
    // Constructor completo
    public Libro(int id, String isbn, String titulo, String autor, String editorial, double precio, int stock){
        this.id = id;
        this.isbn = isbn;
        this.titulo = titulo;
        this.autor = autor;
        this.editorial = editorial;
        this.precio = precio;
        this.stock = stock;
    }
    
    // Setters y Getters
    public int getId(){
        return id;
    }
    
    public void setId(int id){
        this.id = id;
    }
    
    
    public String getIsbn(){
        return isbn;
    }
    
    public void setIsbn(String isbn){
        this.isbn = isbn;
    }
    
    
    public String getTitulo(){
        return titulo;
    }
    
    public void setTitulo(String titulo){
        this.titulo = titulo;
    }
    
    
    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }
    
    
    public String getEditorial() {
        return editorial;
    }

    public void setEditorial(String editorial) {
        this.editorial = editorial;
    }
    
    
    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    
    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }
    
    // Debugging
    @Override
    public String toString(){
        return titulo + " - " + autor;
    }
    
}
