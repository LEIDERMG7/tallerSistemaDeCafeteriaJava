//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class ejercicio1 {
    public static void main(String[] args) {

        String nombreDelProducto = "Cafe";
        double precio = 3000.0;
        int cantidadEnInventario = 10;
        boolean disponible = true;
        char codigoProducto = 'L';

        String mensaje = String.format(
                "Cafeteria: producto: %s - precio: %.2f - cantidad: %d - disponible: %b - Codigo: %c", nombreDelProducto, precio, cantidadEnInventario, disponible, codigoProducto
        );

        System.out.println(mensaje);
    }
}