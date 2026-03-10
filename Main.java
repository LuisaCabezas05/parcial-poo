public class Main {
    public static void main(String[] args) {
        Libro libro1 = new Libro("Cien Años", "Gabo", 5, 1);
        LibroTextoUNIAC libro3 = new LibroTextoUNIAC("Java POO", "Profesor", 10, 2, "Prog 2", "Ingeniería");
        Novela novela1 = new Novela("Hobbit", "Tolkien", 3, 0, "Aventura");

        System.out.println(libro1);
        System.out.println(libro3);
        System.out.println(novela1);
    }
}