import java.util.Scanner;
public class Exercicio2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite o raio do círculo: ");
        double r = sc.nextDouble();
        double area = 3.14 * r * r;
        double perimetro = 2 * 3.14 * r;

        System.out.println("Área: " + area);
        System.out.println("Perímetro: " + perimetro);
    }
}
