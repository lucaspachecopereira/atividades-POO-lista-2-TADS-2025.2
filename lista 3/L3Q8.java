import java.util.Scanner;
public class L3Q8 {
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);
        System.out.println("informe o primeiro numero: ");
        int n1 = input.nextInt();
        System.out.println("informe o segundo numero: ");
        int n2 = input.nextInt();
        System.out.println("informe o terceiro numero: ");
        int n3 = input.nextInt();
        input.close();
        if (n1>n2 && n2>n3){
            System.out.printf("%d é o maior numero", n1);
        }
        else if (n2>n1 && n1>n3){
            System.out.printf("%d é o maior numero", n2);
        }
        else if (n3>n2 && n2>n1){
            System.out.printf("%d é o maior numero", n3);
        }
    }
}
