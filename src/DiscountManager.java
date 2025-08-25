
public class DiscountManager {
    private static final DiscountManager instance = new DiscountManager();
    private DiscountManager() { System.out.println("Gestor de Descuentos iniciado."); }
    public static DiscountManager getInstance() { return instance; }

    // Helpers (crean decoradores)
    public Component conDiezPorciento(Component base) {
        return new DiezPorcientoDescuento(base);
    }

    public Component conPorcentajeDescuentoCategoria(Component base, String categoria, double porcentaje) {
        return new PorcentajeDescuentoCategoria(base, categoria, porcentaje);
    }
}
