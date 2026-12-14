package ec.edu.espe.umltocode.view;

import ec.edu.espe.umltocode.controller.DiagramController;
import java.util.Scanner;

/**
 *
 * @author Marcos Mamarandi, @ESPE
 */
public class ConsoleView {
    public static void main(String[] args) {
        DiagramController controller = new DiagramController();
        Scanner scanner = new Scanner(System.in);
        String option;
        do {
            System.out.println("\n===== UML DIAGRAM TO CODE =====");
            System.out.println("1. Create and show diagram objects");
            System.out.println("2. Exit");
            System.out.print("Select an option: ");
            option = scanner.nextLine().trim();
            switch (option) {
                case "1" -> controller.runDemonstration().forEach(System.out::println);
                case "2" -> System.out.println("Bye.");
                default -> System.out.println("Invalid option.");
            }
        } while (!option.equals("2"));
    }
}
