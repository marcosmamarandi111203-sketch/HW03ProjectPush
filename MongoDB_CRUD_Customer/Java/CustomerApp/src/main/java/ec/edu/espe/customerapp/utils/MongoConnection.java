package ec.edu.espe.customerapp.utils;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;

/**
 * CONEXIÓN A MONGODB.
 * Pasos: URI -> MongoClient -> base de datos -> colección
 *
 * @author Marcos Mamarandi, @ESPE
 */
public class MongoConnection {

    // 1) LA URI: la "dirección" de tu base de datos en MongoDB Atlas.
    //    Se lee de la variable de entorno MONGODB_URI. Si no existe,
    //    se usa el texto de abajo: reemplaza USUARIO, CONTRASEÑA y el cluster.
    //    (No subas tu contraseña real a GitHub: el repositorio es público.)
    private static final String DEFAULT_URI
            = "mongodb+srv://USUARIO:CONTRASEÑA@cluster0.xxxxxxx.mongodb.net/oop";
    private static final String DATABASE_NAME = "oop";

    private static MongoClient mongoClient;

    private static String getUri() {
        String uri = System.getenv("MONGODB_URI");
        return (uri != null && !uri.isBlank()) ? uri : DEFAULT_URI;
    }

    // 2) Crear el cliente una sola vez y reutilizarlo
    private static MongoDatabase getDatabase() {
        if (mongoClient == null) {
            mongoClient = MongoClients.create(getUri());
            System.out.println("System connected to MongoDb Database");
        }
        // 3) Elegir la base de datos
        return mongoClient.getDatabase(DATABASE_NAME);
    }

    // 4) Elegir la colección (es como una "tabla")
    public static MongoCollection<Document> getCollection(String name) {
        return getDatabase().getCollection(name);
    }
}
