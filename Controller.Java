import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Scanner;

public class Controller {
    private final Scanner in = new Scanner(System.in);

    public void run() {
        String infix = readInfixExpression();

        createStack();

        System.out.println("Expresion infija: " + infix);
        System.out.println("Pendiente traduccion y evaluacion por TraductorPostfix.");
    }

    private IStack<Double> createStack() {
        System.out.println("Seleccione la implementación de la Pila (Stack):");
        System.out.println("1) ArrayList");
        System.out.println("2) Vector");
        System.out.println("3) Lista");
        System.out.println("Ingrese una opción:");
        int stackOpt = readIntOption();

        return switch (stackOpt) {
            case 1 -> new StackArrayList<>();
            case 2 -> new StackVector<>();
            case 3 -> new StackLista<>(createListForStack());
            default -> throw new IllegalArgumentException("Opcion de pila no valida");
        };
    }

    private ILista<Double> createListForStack() {
        System.out.println();
        System.out.println("Seleccione el tipo de Lista que desea usar:");
        System.out.println("1) Lista simplemente encadenada");
        System.out.println("2) Lista doblemente encadenada");
        System.out.println("Ingrese una opción:");
        int listOpt = readIntOption();

        if (listOpt == 1) {
            return new ListaSimple<>();
        }
        if (listOpt == 2) {
            return new ListaDoble<>();
        }
        throw new IllegalArgumentException("Opcion de lista no valida");
    }

    private int readIntOption() {
        String raw = in.nextLine().trim();
        try {
            return Integer.parseInt(raw);
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException("Debe ingresar un numero valido", ex);
        }
    }

    private String readInfixExpression() {
        try {
            String content = Files.readString(Path.of("datos.txt")).trim();
            if (content.isEmpty()) {
                throw new RuntimeException("datos.txt esta vacio");
            }
            return content;
        } catch (IOException ex) {
            throw new RuntimeException("No se pudo leer datos.txt");
        }
    }

}
