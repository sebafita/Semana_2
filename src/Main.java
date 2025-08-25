import java.util.Scanner;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        DecimalFormatSymbols symbols = new DecimalFormatSymbols();
        symbols.setDecimalSeparator('.');
        symbols.setGroupingSeparator(',');
        DecimalFormat df = new DecimalFormat("##,###", symbols);

        System.out.println("Nombre del producto: ");
        String nombre = sc.nextLine();

        System.out.println("Categoría del producto: ");
        String categoria = sc.nextLine();

        System.out.println("Precio base del producto: ");
        double precioBase = sc.nextDouble();

        Component producto = new Producto(nombre, categoria, precioBase);

        Command cmd10 = new AplicarDIezPorcientoDescuento();
        Command cmdCat = new AplicarPorcentajeDescuentoCategoria("PANTALONES", 20);

        LlamarDescuento inv = new LlamarDescuento();
        inv.add(cmd10);
        inv.add(cmdCat);

        Component conDescuentos = inv.ejecutarSecuencia(producto);

        System.out.println("---- Resumen -----");
        System.out.println("Producto: " + conDescuentos.getNombre());
        System.out.println("Categoria: " + conDescuentos.getCategoria());
        System.out.println("Precio final: " + df.format(conDescuentos.getPrecio()));

        sc.close();
    }
}