package ec.edu.espe.umltocode.model;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Marcos Mamarandi, @ESPE
 */
public class C extends A {
    public static final int MAX_E = 3;
    private final List<E> eList;

    public C(String id) {
        super(id);
        this.eList = new ArrayList<>();
    }

    public boolean addE(E e) {
        if (e == null || eList.size() >= MAX_E) {
            return false;
        }
        return eList.add(e);
    }

    public List<E> getEList() {
        return new ArrayList<>(eList);
    }

    @Override
    public String toString() {
        return "C[id=" + getId() + ", E=" + eList.size() + "/" + MAX_E + "]";
    }
}
