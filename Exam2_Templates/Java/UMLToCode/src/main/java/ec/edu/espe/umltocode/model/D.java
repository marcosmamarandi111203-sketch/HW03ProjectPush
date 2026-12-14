package ec.edu.espe.umltocode.model;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Marcos Mamarandi, @ESPE
 */
public class D extends A {
    public static final int MAX_E = 5;
    private final List<E> eList;
    private final List<F> fList;

    public D(String id, String firstFCode) {
        super(id);
        this.eList = new ArrayList<>();
        this.fList = new ArrayList<>();
        createF(firstFCode);
    }

    public boolean addE(E e) {
        if (e == null || eList.size() >= MAX_E) {
            return false;
        }
        return eList.add(e);
    }

    public F createF(String code) {
        F f = new F(code);
        fList.add(f);
        return f;
    }

    public List<E> getEList() {
        return new ArrayList<>(eList);
    }

    public List<F> getFList() {
        return new ArrayList<>(fList);
    }

    @Override
    public String toString() {
        return "D[id=" + getId() + ", E=" + eList.size() + "/" + MAX_E + ", F=" + fList.size() + "]";
    }
}
