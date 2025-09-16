import java.util.Scanner;
public class L3Q7 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("insira uma nota de 0 a 10: ");
        byte nota = input.nextByte();
        input.close();
        if (11>nota && nota>-1){
            if (nota>=9) {
                System.out.println("A");
            }
            else if (9>nota && nota>=7){
                System.out.println("B");
            }
            else if (7>nota && nota>=5){
                System.out.println("C");
            }
            else if (5>nota && nota>=3){
                System.out.println("D");
            }
            else if (3>nota){
                System.out.println("F");
            }
        }
        else{
            System.out.println("nota inválida");
        }
    }
}
