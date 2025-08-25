public class DiezPorcientoDescuento extends DiscountDecorator {
    public DiezPorcientoDescuento(Component component) {
        super(component);
    }
    @Override
    public double getPrecio() {
        return component.getPrecio() * 0.90;
    }
}
