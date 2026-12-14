package ec.edu.espe.mongoconsolecrud.utils;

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
            = "mongodb+srv://USUARIO:CONTRASEÑA@cluster0.xxxxxxx.mongodb.net/";
    private static final String DATABASE_NAME = "oop";

    private static MongoClient client;
    private static MongoDatabase database;

    private MongoConnection() {
    }

    public static MongoDatabase getDatabase() {
        if (database == null) {
            String uri = System.getenv("MONGODB_URI");
            if (uri == null || uri.isBlank()) {
                uri = DEFAULT_URI;
            }
            client = MongoClients.create(uri);
            database = client.getDatabase(DATABASE_NAME);
        }
        return database;
    }

    public static MongoCollection<Document> getCollection(String collectionName) {
        return getDatabase().getCollection(collectionName);
    }

    public static boolean testConnection() {
        try {
            getDatabase().runCommand(new Document("ping", 1));
            return true;
        } catch (Exception e) {
            System.out.println("[ERROR] No se pudo conectar a MongoDB: " + e.getMessage());
            return false;
        }
    }

    public static void close() {
        if (client != null) {
            client.close();
        }
    }
}
