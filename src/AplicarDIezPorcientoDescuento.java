
public class AplicarDIezPorcientoDescuento implements Command {
    @Override
    public Component ejecutar(Component actual) {
        return DiscountManager.getInstance().conDiezPorciento(actual);
    }
}