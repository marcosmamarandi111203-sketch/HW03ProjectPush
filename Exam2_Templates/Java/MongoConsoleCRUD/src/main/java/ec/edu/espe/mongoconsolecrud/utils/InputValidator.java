package ec.edu.espe.mongoconsolecrud.utils;

import java.util.Scanner;

/**
 *
 * @author Marcos Mamarandi, @ESPE
 */
public class InputValidator {
    private final Scanner scanner = new Scanner(System.in);

    public String readText(String message) {
        while (true) {
            System.out.print(message);
            String text = scanner.nextLine().trim();
            if (!text.isEmpty()) {
                return text;
            }
            System.out.println("  [!] No puede estar vacio.");
        }
    }

    public int readInt(String message, int min, int max) {
        while (true) {
            System.out.print(message);
            try {
                int value = Integer.parseInt(scanner.nextLine().trim());
                if (value >= min && value <= max) {
                    return value;
                }
                System.out.println("  [!] Debe estar entre " + min + " y " + max + ".");
            } catch (NumberFormatException e) {
                System.out.println("  [!] Ingrese un numero entero valido.");
            }
        }
    }

    public double readDouble(String message, double min) {
        while (true) {
            System.out.print(message);
            try {
                double value = Double.parseDouble(scanner.nextLine().trim().replace(',', '.'));
                if (value >= min) {
                    return value;
                }
                System.out.println("  [!] Debe ser mayor o igual a " + min + ".");
            } catch (NumberFormatException e) {
                System.out.println("  [!] Ingrese un numero valido.");
            }
        }
    }

    public boolean readYesNo(String message) {
        while (true) {
            String answer = readText(message + " (s/n): ").toLowerCase();
            if (answer.equals("s")) return true;
            if (answer.equals("n")) return false;
            System.out.println("  [!] Responda s o n.");
        }
    }
}
