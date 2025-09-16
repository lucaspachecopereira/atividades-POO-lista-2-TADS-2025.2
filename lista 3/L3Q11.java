import java.util.Scanner;
public class L3Q11 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("informe uma letra: ");
        String letra = input.nextLine();
        input.close();
        switch (letra) {
            case "a":
                System.out.println("é vogal");
                break;
            case "e":
                System.out.println("é vogal");
                break;
            case "i":
                System.out.println("é vogal");
                break;
            case "o":
                System.out.println("é vogal");
                break;
            case "u":
                System.out.println("é vogal");
                break;
            default:
            System.out.println("não é vogal");
                break;
        }
    }
}
