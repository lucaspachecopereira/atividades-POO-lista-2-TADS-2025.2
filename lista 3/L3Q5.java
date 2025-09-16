import java.util.Scanner;
public class L3Q5{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("informe o primeiro numero: ");
        int n1 = input.nextInt();
        System.out.println("informe o segundo numero: ");
        int n2 = input.nextInt();
        input.close();
        if(n1 > n2){
            System.out.printf("%d é o maior numero", n1);
        }
        else{
            System.out.printf("%d é o maior numero", n2);
        }
    }
}