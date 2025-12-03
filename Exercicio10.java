import java.util.Scanner;
public class Exercicio10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite o salário atual: ");
        double s = sc.nextDouble();
        double novo = s + (s * 0.15);
        System.out.println("Novo salário: " + novo);
    }
}
