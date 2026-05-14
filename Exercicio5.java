import java.util.Scanner;

public class Exercicio5 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int idade;
        int dias;

        System.out.print("Digite sua idade: ");
        idade = sc.nextInt();

        dias = idade * 365;

        System.out.println("Você já viveu aproximadamente " + dias + " dias.");

        sc.close();
    }
}