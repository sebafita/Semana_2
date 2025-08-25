
public class AplicarPorcentajeDescuentoCategoria implements Command {
    private final String categoria;
    private final double porcentaje;

    public AplicarPorcentajeDescuentoCategoria(String categoria, double porcentaje) {
        this.categoria = categoria;
        this.porcentaje = porcentaje;
    }

    @Override
    public Component ejecutar(Component actual) {
        return DiscountManager.getInstance().conPorcentajeDescuentoCategoria(actual, categoria, porcentaje);
    }
}

