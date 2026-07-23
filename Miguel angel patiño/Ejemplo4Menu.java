import java.util.Scanner;

public class Ejemplo4Menu {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int opcion;

        do {
            System.out.println("\n--- MENÚ PRINCIPAL ---");
            System.out.println("1. Saludar");
            System.out.println("2. Mostrar mensaje");
            System.out.println("3. Salir");
            System.out.print("Seleccione una opción: ");

            opcion = scanner.nextInt();

            switch (opcion) {
                case 1:
                    System.out.println("¡Hola! Bienvenido al programa.");
                    break;

                case 2:
                    System.out.println("Este es un ejemplo del ciclo do-while.");
                    break;

                case 3:
                    System.out.println("Programa finalizado.");
                    break;

                default:
                    System.out.println("Opción no válida.");
            }

        } while (opcion != 3);

        scanner.close();
    }
}
