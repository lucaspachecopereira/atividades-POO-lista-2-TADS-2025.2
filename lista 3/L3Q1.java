import java.util.Scanner;
public class L3Q1 {
    public static void main(String[] args) {
        Scanner input= new Scanner(System.in);
        System.out.println("informe sua idade");
        byte idade = input.nextByte();
        input.close();
        if (idade > 18) {
            System.out.println("é maior de idade");
        }
    }
}