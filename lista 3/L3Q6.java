import java.util.Scanner;
public class L3Q6 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("informe a idade: ");
        byte idade = input.nextByte();
        input.close();
        if (12>=idade && idade>-1){
            System.out.println("criança");
        }
        else if (17>=idade && idade>12) {
            System.out.println("adolescente");
        }
        else if (59>=idade && idade>17){
            System.out.println("adulto");
        }
        else if (idade>59){
            System.out.println("idoso");
        }
    }
}
