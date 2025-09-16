import java.util.Scanner;
public class L3Q14 {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("primeira nota");
        byte n1=input.nextByte();
        System.out.println("segunda nota");
        byte n2=input.nextByte();
        input.close();
        int media=(n1+n2)/2;
        String status=media>=6?"aprovado":"reprovado";
        System.out.println(status);
    }
}
