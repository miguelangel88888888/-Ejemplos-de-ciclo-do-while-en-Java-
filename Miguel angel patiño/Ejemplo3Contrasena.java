import java.util.Scanner;

public class Ejemplo3Contrasena {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String contrasena;

        do {
            System.out.print("Ingrese la contraseña: ");
            contrasena = scanner.nextLine();

            if (!contrasena.equals("1234")) {
                System.out.println("Contraseña incorrecta.");
            }

        } while (!contrasena.equals("1234"));

        System.out.println("Contraseña correcta. Acceso permitido.");

        scanner.close();
    }
}
