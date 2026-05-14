import java.util.Scanner;

public class Exercicio9 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int x, y, temp;

        System.out.print("Digite o valor de x: ");
        x = sc.nextInt();

        System.out.print("Digite o valor de y: ");
        y = sc.nextInt();

        temp = x;
        x = y;
        y = temp;

        System.out.println("Novo valor de x: " + x);
        System.out.println("Novo valor de y: " + y);

        sc.close();
    }
}