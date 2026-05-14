import java.util.Scanner;

public class Exercicio4 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int x, y;

        System.out.print("Digite o primeiro número: ");
        x = sc.nextInt();

        System.out.print("Digite o segundo número: ");
        y = sc.nextInt();

        System.out.println("Resultado da multiplicação: " + (x * y));

        sc.close();
    }
}