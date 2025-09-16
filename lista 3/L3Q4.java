import java.util.Scanner;
public class L3Q4 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("forneça a nota final");
        byte nota = input.nextByte();
        input.close();
        if (nota>=6){
            System.out.println("aprovado");
        }
        else{
            System.out.println("reprovado");
        }
    }
}
