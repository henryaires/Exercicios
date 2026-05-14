import java.util.Scanner;

public class Exercicio8 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double dolar;
        double real;

        System.out.print("Digite o valor em dólar: ");
        dolar = sc.nextDouble();

        real = dolar * 1.82;

        System.out.println("Valor em reais: R$ " + real);

        sc.close();
    }
}