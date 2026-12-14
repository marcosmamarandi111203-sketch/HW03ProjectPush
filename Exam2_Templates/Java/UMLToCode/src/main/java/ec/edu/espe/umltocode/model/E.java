package ec.edu.espe.umltocode.model;

/**
 *
 * @author Marcos Mamarandi, @ESPE
 */
public class E {
    private final String name;

    public E(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "E[name=" + name + "]";
    }
}
