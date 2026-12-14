package ec.edu.espe.umltocode.model;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Marcos Mamarandi, @ESPE
 */
public class B extends A {
    private final List<H> r;

    public B(String id) {
        super(id);
        this.r = new ArrayList<>();
    }

    public void addH(H h) {
        if (h != null) {
            r.add(h);
        }
    }

    public List<H> getR() {
        return new ArrayList<>(r);
    }

    @Override
    public String toString() {
        return "B[id=" + getId() + ", r(H)=" + r.size() + "]";
    }
}
