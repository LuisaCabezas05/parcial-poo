public class LibroTextoUNIAC extends Libro {
    private String curso, facultad;
    public LibroTextoUNIAC(String titulo, String autor, int nE, int nP, String curso, String facultad) {
        super(titulo, autor, nE, nP);
        this.curso = curso;
        this.facultad = facultad;
    }
    @Override
    public String toString() { return super.toString() + " | Curso: " + curso + " | Facultad: " + facultad; }
}