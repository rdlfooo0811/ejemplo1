import java.util.Scanner;

public class Concierto {
    public static void main(String[] args) {
        Scanner teclado =new Scanner(System.in);

        Boolean tieneEntrada;
        Boolean acompañado;
        Boolean entradaVIP;
        int edad;

        System.out.println("Tiene entrada? si o no ");
        tieneEntrada= teclado.nextBoolean();
        


        if (tieneEntrada) {
            System.out.println("Ingrese su edad");
            edad = teclado.nextInt();
            if (edad >= 18) {
                System.out.println("Tiene entrada Vip? si o no");
                entradaVIP = teclado.nextBoolean();
                if (entradaVIP) {
                    System.out.println("Ingrese a Zona Vip");

                } else {
                    System.out.println("Ingrese a zona general");
                }

            } else {
                System.out.println("Esta acompañado por un adulto? si o no");
                acompañado = teclado.nextBoolean();
                if (acompañado) {
                    System.out.println("Ingreso permitido con acompañante");
                } else {
                    System.out.println("No puede ingresar solo");
                }

            }

        } else {
            System.out.println("No puede ingresar al concierto");
        }
        teclado.close();
    }

}
