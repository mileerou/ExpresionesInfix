public class Main {
    public static void main(String[] args) {
        try {
            new Vista().start();
        } catch (RuntimeException ex) {
            System.err.println("Se produjo un error: " + ex.getMessage());
            ex.printStackTrace(System.err);
        }
    }
}
