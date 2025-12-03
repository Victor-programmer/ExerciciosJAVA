import java.util.Scanner;
public class Exercicio6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite o primeiro número: ");
        int a = sc.nextInt();
        System.out.print("Digite o segundo número: ");
        int b = sc.nextInt();
        int temp = a;
        a = b;
        b = temp;

        System.out.println("Depois da troca:");
        System.out.println("Primeiro número: " + a);
        System.out.println("Segundo número: " + b);
    }
}
