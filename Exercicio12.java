import java.util.Scanner;

public class Exercicio12 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String nome;
        String endereco;
        String telefone;

        System.out.print("Digite seu nome: ");
        nome = sc.nextLine();

        System.out.print("Digite seu endereço: ");
        endereco = sc.nextLine();

        System.out.print("Digite seu telefone: ");
        telefone = sc.nextLine();

        System.out.println(nome + " | " + endereco + " | " + telefone);

        sc.close();
    }
}