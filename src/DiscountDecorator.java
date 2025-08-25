
public abstract class DiscountDecorator implements Component {
    protected final Component component;

    protected DiscountDecorator(Component component) {
        this.component = component;
    }

    @Override public String getNombre() {
        return component.getNombre();
    }
    @Override public String getCategoria() {
        return component.getCategoria();
    }
}