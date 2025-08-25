import java.util.ArrayList;
import java.util.List;

public class LlamarDescuento {
    private final List<Command> cola = new ArrayList<>();

    public void add(Command c) {
        cola.add(c);
    }

    public Component ejecutarSecuencia(Component base) {
        Component actual = base;
        for (Command c : cola) {
            actual = c.ejecutar(actual);
        }
        return actual;
    }
}
