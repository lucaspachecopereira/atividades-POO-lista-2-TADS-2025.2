import java.util.Scanner;
public class L3Q16 {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("primeiro lado");
        float lado1=input.nextFloat();
        System.out.println("segundo lado");
        float lado2=input.nextFloat();
        System.out.println("terceiro lado");
        float lado3=input.nextFloat();
        input.close();
        if (lado1==lado2 && lado2==lado3) {
            System.out.println("triangulo equilatero");
        }
        else if (lado1!=lado2 && lado2!=lado3){
            System.out.println("escaleno");
        }
        else{
            System.out.println("isósceles");
        }
    }
}
