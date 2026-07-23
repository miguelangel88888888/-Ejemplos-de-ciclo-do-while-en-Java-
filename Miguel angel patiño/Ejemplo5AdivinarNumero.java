import java.util.Scanner;

public class Ejemplo5AdivinarNumero {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int numeroSecreto = 7;
        int intento;

        do {
            System.out.print("Adivine el número secreto entre 1 y 10: ");
            intento = scanner.nextInt();

            if (intento < numeroSecreto) {
                System.out.println("El número secreto es mayor.");
            } else if (intento > numeroSecreto) {
                System.out.println("El número secreto es menor.");
            } else {
                System.out.println("¡Correcto! Has adivinado el número.");
            }

        } while (intento != numeroSecreto);

        scanner.close();
    }
}
