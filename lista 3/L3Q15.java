import java.util.Scanner;
public class L3Q15 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("valor da compra: ");
        float compra = input.nextFloat();
        input.close();
        if (compra>100){
            double desconto = compra + (compra*0.1);
            System.out.println(desconto);
        }
        else{
            System.out.println(compra);
        }
    }
}
