import java.util.Scanner;

public class Exercicio10 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String nome;

        System.out.print("Digite seu nome: ");
        nome = sc.nextLine();

        System.out.println("Olá, " + nome + "!");

        sc.close();
    }
}