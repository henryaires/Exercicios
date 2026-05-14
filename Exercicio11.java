import java.util.Scanner;

public class Exercicio11 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String frase;

        System.out.print("Digite uma frase: ");
        frase = sc.nextLine();

        System.out.println("Você digitou:");
        System.out.println(frase);

        sc.close();
    }
}