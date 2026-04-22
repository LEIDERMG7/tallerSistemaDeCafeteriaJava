public class ejercicio2 {
    public static void main(String[] args) {

        double subtotal = 42500.0;
        boolean derechoDescuento = (subtotal > 30000.0);
        double descuento = 0.0;
        double total = subtotal;

        if (derechoDescuento) {
            descuento = subtotal * 0.15;
            total = subtotal - descuento;
        }

        System.out.printf("Descuento: %.2f - Total: %.2f - Aplica descuento: %b\n",descuento, total, derechoDescuento);
    }
}
