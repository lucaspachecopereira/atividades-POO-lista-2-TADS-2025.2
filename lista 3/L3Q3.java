import java.util.Scanner;
public class L3Q3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("informe um numero: ");
        int num = input.nextInt();
        input.close();
        if (num%2==0){
            System.out.println("o numero é par");
        }
        else {
            System.out.println("o numer é impar");
        }
    }
}
