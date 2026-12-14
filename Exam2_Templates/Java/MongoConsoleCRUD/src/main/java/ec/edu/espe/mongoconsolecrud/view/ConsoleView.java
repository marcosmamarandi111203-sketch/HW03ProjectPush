package ec.edu.espe.mongoconsolecrud.view;

import ec.edu.espe.mongoconsolecrud.controller.CustomerController;
import ec.edu.espe.mongoconsolecrud.model.Customer;
import ec.edu.espe.mongoconsolecrud.utils.InputValidator;
import ec.edu.espe.mongoconsolecrud.utils.MongoConnection;
import java.util.List;

/**
 *
 * @author Marcos Mamarandi, @ESPE
 */
public class ConsoleView {
    private final CustomerController controller = new CustomerController();
    private final InputValidator input = new InputValidator();

    public static void main(String[] args) {
        System.out.println("Conectando a MongoDB...");
        if (!MongoConnection.testConnection()) {
            System.out.println("Revise la URI, el usuario/clave y Network Access en Atlas.");
            return;
        }
        System.out.println("Conectado a MongoDB Atlas correctamente.");
        new ConsoleView().start();
        MongoConnection.close();
    }

    public void start() {
        int option;
        do {
            System.out.println("\n===== ACME COMPANY: CUSTOMER MANAGEMENT =====");
            System.out.println("1. Create customer");
            System.out.println("2. List customers");
            System.out.println("3. Find customer by ID");
            System.out.println("4. Update customer");
            System.out.println("5. Delete customer");
            System.out.println("6. Exit");
            option = input.readInt("Select an option: ", 1, 6);

            try {
                switch (option) {
                    case 1 -> create();
                    case 2 -> listAll();
                    case 3 -> findOne();
                    case 4 -> update();
                    case 5 -> delete();
                    case 6 -> System.out.println("Exiting system...");
                }
            } catch (Exception e) {
                System.out.println("[ERROR] Problema con la base de datos: " + e.getMessage());
            }
        } while (option != 6);
    }

    private Customer readCustomerData(int id) {
        String name = input.readText("Name: ");
        int age = input.readInt("Age: ", 0, 120);
        double moneySpent = input.readDouble("Money spent: ", 0);
        return new Customer(id, name, age, moneySpent);
    }

    private void create() {
        System.out.println("\n--- Create customer ---");
        int id = input.readInt("ID: ", 1, Integer.MAX_VALUE);
        if (controller.findById(id) != null) {
            System.out.println("[!] Ya existe un cliente con ese ID.");
            return;
        }
        Customer customer = readCustomerData(id);
        if (controller.create(customer)) {
            System.out.println("Customer saved: " + customer);
        }
    }

    private void listAll() {
        System.out.println("\n--- Customers ---");
        List<Customer> customers = controller.findAll();
        if (customers.isEmpty()) {
            System.out.println("No hay registros.");
        }
        customers.forEach(System.out::println);
    }

    private void findOne() {
        int id = input.readInt("ID to find: ", 1, Integer.MAX_VALUE);
        Customer customer = controller.findById(id);
        System.out.println(customer == null ? "[!] No encontrado." : customer.toString());
    }

    private void update() {
        int id = input.readInt("ID to update: ", 1, Integer.MAX_VALUE);
        Customer current = controller.findById(id);
        if (current == null) {
            System.out.println("[!] No encontrado.");
            return;
        }
        System.out.println("Actual: " + current);
        Customer updated = readCustomerData(id);
        if (controller.update(updated)) {
            System.out.println("Customer updated: " + updated);
        }
    }

    private void delete() {
        int id = input.readInt("ID to delete: ", 1, Integer.MAX_VALUE);
        Customer current = controller.findById(id);
        if (current == null) {
            System.out.println("[!] No encontrado.");
            return;
        }
        if (input.readYesNo("Delete " + current.getName() + "?") && controller.delete(id)) {
            System.out.println("Customer deleted.");
        }
    }
}
