package ec.edu.espe.mongoconsolecrud.model;

import org.bson.Document;

/**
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

    public double computeDiscount() {
        return moneySpent >= 1000 ? moneySpent * 0.10 : 0.0;
    }

    public Document toDocument() {
        return new Document("id", id)
                .append("name", name)
                .append("age", age)
                .append("moneySpent", moneySpent);
    }

    public static Customer fromDocument(Document doc) {
        return new Customer(
                getInt(doc, "id"),
                doc.getString("name") != null ? doc.getString("name") : "",
                getInt(doc, "age"),
                getDouble(doc, "moneySpent"));
    }

    private static int getInt(Document doc, String key) {
        Object value = doc.get(key);
        return value instanceof Number number ? number.intValue() : 0;
    }

    private static double getDouble(Document doc, String key) {
        Object value = doc.get(key);
        return value instanceof Number number ? number.doubleValue() : 0.0;
    }

    @Override
    public String toString() {
        return String.format("ID: %d | Name: %s | Age: %d | Money spent: $%.2f | Discount: $%.2f",
                id, name, age, moneySpent, computeDiscount());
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
