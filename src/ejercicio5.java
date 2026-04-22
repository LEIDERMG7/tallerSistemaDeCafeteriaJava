public class ejercicio5 {
    public static void main(String[] args) {
        double montoApertura ;
        int intentos = 0;
        do{
            if (intentos == 0){
                montoApertura = -20000.0;}
                else{
                    montoApertura = 20000.0;
                }
            System.out.println("Monto a retirar: " + montoApertura);
            if (montoApertura < 0 ) {
                System.out.println("Monto inválido, intente nuevamente");
            }
            intentos++;
        }while(montoApertura <= 0);
        System.out.println("Monto retirado: " + montoApertura);
    }
}
