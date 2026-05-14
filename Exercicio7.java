import java.util.Scanner;

public class Exercicio7 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double salario;
        double novoSalario;

        System.out.print("Digite o salário: ");
        salario = sc.nextDouble();

        novoSalario = salario + (salario * 0.07);

        System.out.println("Novo salário: R$ " + novoSalario);

        sc.close();
    }
}