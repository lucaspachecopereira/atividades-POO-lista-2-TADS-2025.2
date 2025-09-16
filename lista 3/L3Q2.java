import java.util.Scanner;
public class L3Q2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("informe a temperatura");
        int temp = input.nextInt();
        input.close();
        if (temp > 30){
            System.out.println("está calor");
        }
    }
}
