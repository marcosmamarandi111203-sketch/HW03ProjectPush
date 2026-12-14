package ec.edu.espe.customerapp.model;

import org.bson.Document;

/**
 * MODELO: la clase Customer del diagrama UML pasada a código.
 *
 * @author Marcos Mamarandi, @ESPE
 */
public class Customer {

    private int id;
    private String name;
    private int age;
    private double moneySpent;

    public Customer(int id, String name, int age, double moneySpent) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.moneySpent = moneySpent;
    }

    // Objeto Java -> documento de MongoDB
    public Document toDocument() {
        return new Document("id", id)
                .append("name", name)
                .append("age", age)
                .append("moneySpent", moneySpent);
    }

    // Documento de MongoDB -> objeto Java
    public static Customer fromDocument(Document doc) {
        int id = doc.get("id") instanceof Number n ? n.intValue() : 0;
        String name = doc.getString("name") != null ? doc.getString("name") : "";
        int age = doc.get("age") instanceof Number n ? n.intValue() : 0;
        double moneySpent = doc.get("moneySpent") instanceof Number n ? n.doubleValue() : 0.0;
        return new Customer(id, name, age, moneySpent);
    }

    @Override
    public String toString() {
        return "Customer{" + "id=" + id + ", name=" + name + ", age=" + age + ", moneySpent=" + moneySpent + '}';
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }
    public double getMoneySpent() { return moneySpent; }
    public void setMoneySpent(double moneySpent) { this.moneySpent = moneySpent; }
}
