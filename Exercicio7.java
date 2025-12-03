import java.util.Scanner;
public class Exercicio7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Valor do depósito mensal: ");
        double dep = sc.nextDouble();
        System.out.print("Taxa de juros mensal (em %): ");
        double juros = sc.nextDouble();
        juros = juros / 100;
        double montante = 0;

        for (int i = 1; i <= 12; i++) {
            montante = montante + dep;
            montante = montante + (montante * juros);
        }
        System.out.println("Montante após 12 meses: " + montante);}
}
