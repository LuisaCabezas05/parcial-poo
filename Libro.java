public class Libro {
    // Estas son las características del libro (Ingredientes)
    private String titulo;
    private String autor;
    private int numEjemplares;
    private int numPrestados;

    // Esto crea un libro vacío
    public Libro() {}

    // Esto crea un libro con información
    public Libro(String titulo, String autor, int numEjemplares, int numPrestados) {
        this.titulo = titulo;
        this.autor = autor;
        this.numEjemplares = numEjemplares;
        this.numPrestados = numPrestados;
    }

    // Estas son las "habilidades" del libro (¿Qué puede hacer?)
    public boolean prestamo() {
        if (numPrestados < numEjemplares) {
            numPrestados++;
            return true;
        }
        return false;
    }

    public boolean devolucion() {
        if (numPrestados > 0) {
            numPrestados--;
            return true;
        }
        return false;
    }

    // Esto sirve para mostrar la información en pantalla
    public String toString() {
        return "Libro: " + titulo + " | Autor: " + autor + " | Prestados: " + numPrestados;
    }

    // Botones para cambiar o ver la información (Getters y Setters)
    public String getTitulo() { return titulo; }
    public void setTitulo(String t) { this.titulo = t; }
    public String getAutor() { return autor; }
    public void setAutor(String a) { this.autor = a; }
    public int getNumEjemplares() { return numEjemplares; }
    public void setNumEjemplares(int n) { this.numEjemplares = n; }
}