public class ejercicio6 {
    public static void main(String[] args) {
        String[] productos = {"Café americano", "Capuchino", "Jugo de naranja", "Tostada", "Brownie"};
        double[] precios = {3500, 5000, 4000, 4500, 6000};

        for (int i = 0; i < productos.length && i < precios.length; i++){
            System.out.println("Productos: " + i + " : " + productos[i] + precios[i]);
        }
    }
}
