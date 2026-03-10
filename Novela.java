public class Novela extends Libro {
    private String tipo;
    public Novela(String titulo, String autor, int nE, int nP, String tipo) {
        super(titulo, autor, nE, nP);
        this.tipo = tipo;
    }
    @Override
    public String toString() { return super.toString() + " | Género: " + tipo; }
}