package ec.edu.espe.umltocode.model;

/**
 *
 * @author Marcos Mamarandi, @ESPE
 */
public class G implements H {
    private final String name;

    public G(String name) {
        this.name = name;
    }

    @Override
    public String showRole() {
        return "G(" + name + ") implementa H";
    }

    public String use(J j) {
        return "G(" + name + ") usa temporalmente " + j;
    }

    @Override
    public String toString() {
        return "G[name=" + name + "]";
    }
}
