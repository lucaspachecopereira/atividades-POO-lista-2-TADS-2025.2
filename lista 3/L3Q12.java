import java.util.Scanner;
public class L3Q12 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("informe um numero");
        int numero = input.nextInt();
        input.close();
        String sinal = numero >= 0 ? "é positivo" : "é negativo";
        System.out.println(sinal);
    }
}
