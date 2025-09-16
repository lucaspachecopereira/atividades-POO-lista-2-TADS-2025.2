import java.util.Scanner;
public class L3Q10 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("informe um numero de 1 a 7: ");
        byte dia = input.nextByte();
        input.close();
        switch (dia) {
            case 1:
                System.out.println("domingo");
                break;
            case 2:
                System.out.println("segunda-feira");
                break;
            case 3:
                System.out.println("terça-feira");
                break;
            case 4:
                System.out.println("quarta-feira");
                break;
            case 5:
                System.out.println("quinta-feira");
                break;
            case 6:
                System.out.println("sexta-feira");
                break;
            case 7:
                System.out.println("sábado");
                break;
            default:
                System.out.println("opção inválida");
                break;
        }
    }
}
