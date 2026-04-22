public class ejercicio4 {

    public static void main(String[] args) {
        int inventarioCafe = 50;
        while(inventarioCafe > 10 ){
            System.out.println("Inventario del cafe: " + inventarioCafe);
            inventarioCafe-=2;
        }
        System.out.println("Peligro poco inventario: " + inventarioCafe);
    }
}
