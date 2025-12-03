import java.util.Scanner;
public class Exercicio3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite a base do triângulo: ");
        double b = sc.nextDouble();
        System.out.print("Digite a altura do triângulo: ");
        double h = sc.nextDouble();
        double area = (b * h) / 2;

        System.out.println("Área: " + area);
    }
}
