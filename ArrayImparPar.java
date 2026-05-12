
import java.util.Scanner;

public class ArrayImparPar {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int[] numeros = new int[10];

        System.out.println("Digite 10 números inteiros:");
        for (int i = 0; i < 10; i++) {
            System.out.print("Número " + (i + 1) + ": ");
            numeros[i] = entrada.nextInt();
        }

        int somaPares = 0;
        int somaImpares = 0;

        System.out.println("\nNúmeros pares:");
        for (int n : numeros) {
            if (n % 2 == 0) {
                System.out.print(n + " ");
                somaPares += n;
            }
        }

        System.out.println("\nNúmeros ímpares:");
        for (int n : numeros) {
            if (n % 2 != 0) {
                System.out.print(n + " ");
                somaImpares += n;
            }
        }

        System.out.println("\n\nSoma dos números pares: " + somaPares);
        System.out.println("Soma dos números ímpares: " + somaImpares);

        entrada.close();
    }
}
// ajuda da ia
