import java.util.Scanner;
public class Exercicio9 {
     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite os anos: ");
        int anos = sc.nextInt();
        System.out.print("Digite os meses: ");
        int meses = sc.nextInt();
        System.out.print("Digite os dias: ");
        int dias = sc.nextInt();
        int total = anos * 365 + meses * 30 + dias;
        System.out.println("Total de dias de vida: " + total);
    }
}
