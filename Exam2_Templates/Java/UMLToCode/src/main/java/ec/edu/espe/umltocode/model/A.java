package ec.edu.espe.umltocode.model;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Marcos Mamarandi, @ESPE
 */
public class A {
    private final String id;
    private final List<A> parts;

    public A(String id) {
        this.id = id;
        this.parts = new ArrayList<>();
    }

    public A createPart(String partId) {
        A part = new A(partId);
        parts.add(part);
        return part;
    }

    public List<A> getParts() {
        return new ArrayList<>(parts);
    }

    public String getId() {
        return id;
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "[id=" + id + ", parts=" + parts.size() + "]";
    }
}
