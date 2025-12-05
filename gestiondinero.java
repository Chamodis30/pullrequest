import java.util.Scanner;

public class gestiondinero {
    public static void gastarDinero() {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("¿Que quieres comprar?:");
            System.out.println("Comida: 50");
            System.out.println("Bebida: 20");
            System.out.println("Ropa: 100");
            String opcion = sc.nextLine();

            if (opcion.equalsIgnoreCase("Comida")) {
                System.out.println("Trevor gasta 50€ en comida");
                break;

            } else if (opcion.equalsIgnoreCase("Bebida")) {
                System.out.println("Trevor gasta 20€ en bebida");
                break;

            } else if (opcion.equalsIgnoreCase("Ropa")) {
                System.out.println("Trevor gasta 100€ en ropa");
                break;

            } else {
                System.out.println("Escoge una opcion correcta");
                continue;
            }
        }
        sc.close();
    }
}
