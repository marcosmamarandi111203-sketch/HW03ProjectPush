package ec.edu.espe.mongoconsolecrud.controller;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.model.Filters;
import ec.edu.espe.mongoconsolecrud.model.Customer;
import ec.edu.espe.mongoconsolecrud.utils.MongoConnection;
import java.util.ArrayList;
import java.util.List;
import org.bson.Document;

/**
 *
 * @author Marcos Mamarandi, @ESPE
 */
public class CustomerController {
    private static final String COLLECTION_NAME = "Customer";

    private final MongoCollection<Document> collection;

    public CustomerController() {
        this.collection = MongoConnection.getCollection(COLLECTION_NAME);
    }

    public boolean create(Customer customer) {
        if (findById(customer.getId()) != null) {
            return false;
        }
        collection.insertOne(customer.toDocument());
        return true;
    }

    public List<Customer> findAll() {
        List<Customer> customers = new ArrayList<>();
        for (Document doc : collection.find()) {
            customers.add(Customer.fromDocument(doc));
        }
        return customers;
    }

    public Customer findById(int id) {
        Document doc = collection.find(Filters.eq("id", id)).first();
        return doc == null ? null : Customer.fromDocument(doc);
    }

    public boolean update(Customer customer) {
        return collection.replaceOne(Filters.eq("id", customer.getId()), customer.toDocument())
                .getMatchedCount() > 0;
    }

    public boolean delete(int id) {
        return collection.deleteOne(Filters.eq("id", id)).getDeletedCount() > 0;
    }
}
