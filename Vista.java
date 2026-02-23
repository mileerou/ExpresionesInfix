import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Scanner;

public class Vista {
    private final Scanner in = new Scanner(System.in);

    public void start() {
        System.out.println("=== Traductor y calculadora de expresiones ===");

        List<String> lines = readLines();
        if (lines.isEmpty()) {
            System.out.println("El archivo datos.txt no contiene expresiones.");
            return;
        }

        System.out.println();
        IStack<Character> charStack = createStack();
        IStack<Double> numberStack = createStack();

        TraductorPostfix traductor = new TraductorPostfix();
        PostfixCal evaluador = new PostfixCal(numberStack);

        for (String raw : lines) {
            if (raw.trim().isEmpty()) {
                continue; // skip blank lines
            }

            String infix = raw.trim();
            System.out.println("Expresión infija: " + infix);

            // translator works on characters; remove spaces from the input
            String cleaned = infix.replaceAll("\\s+", "");
            String postfix = traductor.convertir(cleaned, charStack);
            System.out.println("Expresión postfix: " + postfix);

            String spaced = addSpacesBetweenChars(postfix);
            try {
                double result = evaluador.evaluate(spaced);
                System.out.println("Resultado: " + result);
            } catch (RuntimeException rte) {
                System.out.println("Error al evaluar: " + rte.getMessage());
            }

            System.out.println();
            charStack.clear();
        }

        System.out.println("=== Fin del programa ===");
    }

    private List<String> readLines() {
        try {
            return Files.readAllLines(Path.of("datos.txt"));
        } catch (IOException ex) {
            throw new RuntimeException("No se pudo leer datos.txt", ex);
        }
    }

    private String addSpacesBetweenChars(String s) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            sb.append(s.charAt(i));
            if (i < s.length() - 1) {
                sb.append(' ');
            }
        }
        return sb.toString();
    }

    private int readIntOption() {
        String raw = in.nextLine().trim();
        try {
            return Integer.parseInt(raw);
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException("Debe ingresar un número válido", ex);
        }
    }

    private <T> IStack<T> createStack() {
        System.out.println("Seleccione la implementación de la Pila (Stack):");
        System.out.println("1) ArrayList");
        System.out.println("2) Vector");
        System.out.print("3) Lista\nIngrese una opción: ");
        int stackOpt = readIntOption();

        return switch (stackOpt) {
            case 1 -> new StackArrayList<>();
            case 2 -> new StackVector<>();
            case 3 -> new StackLista<>(createListForStack());
            default -> throw new IllegalArgumentException("Opción de pila no válida");
        };
    }

    private <T> ILista<T> createListForStack() {
        System.out.println();
        System.out.println("Seleccione el tipo de Lista que desea usar:");
        System.out.println("1) Lista simplemente encadenada");
        System.out.println("2) Lista doblemente encadenada");
        System.out.print("Ingrese una opción: ");
        int listOpt = readIntOption();

        if (listOpt == 1) {
            return new ListaSimple<>();
        }
        if (listOpt == 2) {
            return new ListaDoble<>();
        }
        throw new IllegalArgumentException("Opción de lista no válida");
    }
}
