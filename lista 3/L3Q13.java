import java.util.Scanner;
public class L3Q13 {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("informe sua idade");
        byte idade=input.nextByte();
        input.close();
        String status= idade>=18 ? "é maior de idade" : "é menor de idade";
        System.out.println(status);
    }
}
