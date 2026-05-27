public class Tienda {
    public static void main(String[] args) {

        int venta = 120 ;
        Boolean tieneMembresia = true;

        if (venta > 100) {

            if (tieneMembresia) {
                System.out.println("Descuento del 20%");
            } else {
                System.out.println("Descuento del 10%");
            }

        } else {
            System.out.println("No aplica descuento");
        }

    }
}
    

