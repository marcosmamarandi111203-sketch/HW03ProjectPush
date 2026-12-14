package ec.edu.espe.customerapp.utils;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;

/**
 *
 * @author Marcos Mamarandi, @ESPE
 */
public class MongoConnection {
    private static final String DEFAULT_URI
            = "mongodb+srv://USUARIO:CONTRASEÑA@cluster0.xxxxxxx.mongodb.net/oop";
    private static final String DATABASE_NAME = "oop";

    private static MongoClient mongoClient;

    private static String getUri() {
        String uri = System.getenv("MONGODB_URI");
        return (uri != null && !uri.isBlank()) ? uri : DEFAULT_URI;
    }

    private static MongoDatabase getDatabase() {
        if (mongoClient == null) {
            mongoClient = MongoClients.create(getUri());
            System.out.println("System connected to MongoDb Database");
        }

        return mongoClient.getDatabase(DATABASE_NAME);
    }

    public static MongoCollection<Document> getCollection(String name) {
        return getDatabase().getCollection(name);
    }
}
