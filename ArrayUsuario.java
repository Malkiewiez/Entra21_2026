
import java.util.Scanner;

public class ArrayUsuario {

    /*public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);
        int[] numeros = new int[8];

        // Entrada de dados
        for (int i = 0; i < numeros.length; i++) {
            System.out.print("Digite um número: ");
            numeros[i] = entrada.nextInt();
        }

        // Exibindo os números
        System.out.println("Números digitados:");
        for (int i = 0; i < numeros.length; i++) {
            System.out.println(numeros[i]);
        }

        entrada.close();
    }
}*/
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        int[] numeros = new int[5];
        int x = 0;
        for (int i : numeros) {
            System.out.print("Digite um número: ");
            numeros[x] = entrada.nextInt();
            x++;
        }

        for (int numero : numeros) {
            System.out.println(numero);
        }
        entrada.close();
    }
}
