package ec.edu.espe.umltocode.model;

/**
 *
 * @author Marcos Mamarandi, @ESPE
 */
public class F {
    private final String code;

    F(String code) {
        this.code = code;
    }

    public String getCode() {
        return code;
    }

    @Override
    public String toString() {
        return "F[code=" + code + "]";
    }
}
