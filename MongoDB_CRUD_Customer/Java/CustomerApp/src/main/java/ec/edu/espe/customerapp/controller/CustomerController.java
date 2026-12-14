package ec.edu.espe.customerapp.controller;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.model.Filters;
import com.mongodb.client.result.DeleteResult;
import com.mongodb.client.result.UpdateResult;
import ec.edu.espe.customerapp.model.Customer;
import ec.edu.espe.customerapp.utils.MongoConnection;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.bson.Document;

/**
 * CONTROLADOR: aquí se USA la conexión (CRUD completo).
 *
 * @author Marcos Mamarandi, @ESPE
 */
public class CustomerController {

    private final MongoCollection<Document> collection;

    public CustomerController() {
        this.collection = MongoConnection.getCollection("Customer");
    }

    // CREATE
    public boolean create(Customer customer) {
        if (findById(customer.getId()) != null) {
            return false; // ya existe ese id
        }
        collection.insertOne(customer.toDocument());
        return true;
    }

    // READ: todos
    public List<Customer> findAll() {
        List<Customer> customers = new ArrayList<>();
        for (Document doc : collection.find()) {
            customers.add(Customer.fromDocument(doc));
        }
        return customers;
    }

    // READ: uno por id
    public Customer findById(int id) {
        Document doc = collection.find(Filters.eq("id", id)).first();
        return doc == null ? null : Customer.fromDocument(doc);
    }

    // UPDATE
    public boolean update(int id, Customer newData) {
        Document changes = new Document("name", newData.getName())
                .append("age", newData.getAge())
                .append("moneySpent", newData.getMoneySpent());
        UpdateResult result = collection.updateOne(Filters.eq("id", id), new Document("$set", changes));
        return result.getMatchedCount() > 0;
    }

    // DELETE
    public boolean delete(int id) {
        DeleteResult result = collection.deleteOne(Filters.eq("id", id));
        return result.getDeletedCount() > 0;
    }

    // Estadísticas (como en el taller ws28)
    public Map<String, Object> getStats() {
        List<Customer> customers = findAll();
        Map<String, Object> stats = new LinkedHashMap<>();
        if (customers.isEmpty()) {
            stats.put("message", "No hay clientes registrados para calcular estadísticas.");
            return stats;
        }

        double totalSpent = customers.stream().mapToDouble(Customer::getMoneySpent).sum();
        double totalAge = customers.stream().mapToInt(Customer::getAge).sum();
        Customer top = customers.stream().max(Comparator.comparingDouble(Customer::getMoneySpent)).get();
        Customer oldest = customers.stream().max(Comparator.comparingInt(Customer::getAge)).get();
        Customer youngest = customers.stream().min(Comparator.comparingInt(Customer::getAge)).get();

        stats.put("totalCustomers", customers.size());
        stats.put("totalSpent", round(totalSpent));
        stats.put("averageSpent", round(totalSpent / customers.size()));
        stats.put("topSpender", Map.of("id", top.getId(), "name", top.getName(), "moneySpent", top.getMoneySpent()));
        stats.put("averageAge", round(totalAge / customers.size()));
        stats.put("oldestCustomer", Map.of("id", oldest.getId(), "name", oldest.getName(), "age", oldest.getAge()));
        stats.put("youngestCustomer", Map.of("id", youngest.getId(), "name", youngest.getName(), "age", youngest.getAge()));
        return stats;
    }

    private double round(double value) {
        return Math.round(value * 100.0) / 100.0;
    }
}
