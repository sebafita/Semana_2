public class PorcentajeDescuentoCategoria extends DiscountDecorator {
    private final String categoriaObjetivo;
    private final double porcentaje;

    public PorcentajeDescuentoCategoria(Component component, String categoriaObjetivo, double porcentaje) {
        super(component);
        this.categoriaObjetivo = categoriaObjetivo;
        this.porcentaje = porcentaje;
    }

    @Override
    public double getPrecio() {
        if (component.getCategoria().equalsIgnoreCase(categoriaObjetivo)) { // ojo "equalsIgnoreCase"
            return component.getPrecio() * (1 - (porcentaje / 100.0));
        }
        return component.getPrecio();
    }
}


