import java.util.Scanner;
public class Exercicio5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite o salário base: ");
        double s = sc.nextDouble();
        double comissao = s * 0.05;
        double liquido = s + comissao;
        System.out.println("Salário líquido: " + liquido);
    }
}
