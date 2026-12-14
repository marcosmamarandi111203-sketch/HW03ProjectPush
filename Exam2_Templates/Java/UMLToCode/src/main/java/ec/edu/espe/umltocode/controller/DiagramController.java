package ec.edu.espe.umltocode.controller;

import ec.edu.espe.umltocode.model.A;
import ec.edu.espe.umltocode.model.B;
import ec.edu.espe.umltocode.model.C;
import ec.edu.espe.umltocode.model.D;
import ec.edu.espe.umltocode.model.E;
import ec.edu.espe.umltocode.model.G;
import ec.edu.espe.umltocode.model.H;
import ec.edu.espe.umltocode.model.J;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Marcos Mamarandi, @ESPE
 */
public class DiagramController {
    public List<String> runDemonstration() {
        List<String> out = new ArrayList<>();

        A a = new A("A1");
        a.createPart("A1.1");
        a.createPart("A1.2");
        out.add("Composicion A-A:      " + a);

        G g = new G("G1");
        H h = g;
        out.add("Realizacion G-H:      " + h.showRole());
        out.add("Dependencia G-J:      " + g.use(new J("temporal")));

        B b = new B("B1");
        b.addH(g);
        out.add("Herencia + B-H:       " + b + " (B es un A: " + (b instanceof A) + ")");

        C c = new C("C1");
        for (int i = 1; i <= 4; i++) {
            boolean added = c.addE(new E("E" + i));
            if (!added) {
                out.add("Agregacion C-E:       E" + i + " rechazado, maximo " + C.MAX_E);
            }
        }
        out.add("Agregacion C-E:       " + c);

        E shared = new E("E-compartido");
        D d = new D("D1", "F1");
        d.addE(shared);
        d.createF("F2");
        c.getEList();
        out.add("Agregacion + Comp. D: " + d);

        List<A> all = List.of(a, b, c, d);
        out.add("Polimorfismo (A):     " + all);
        return out;
    }
}
