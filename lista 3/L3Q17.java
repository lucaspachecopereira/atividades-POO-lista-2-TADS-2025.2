import java.util.Scanner;
public class L3Q17 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("informe um valor multiplo de dez: ");
        float valor = input.nextFloat();
        input.close();
        int n50 = 0;
        int n20 = 0;
        int n10 = 0;
        if (valor%10==0){
            if (valor%50!=0) {
                n50=(int)(valor/50);
                valor = valor - (n50*50);
                if (valor%20!=0) {
                    n20=(int)(valor/20);
                    valor = valor-(n20*20);
                    n10 = (int)(valor/10);
                } else {
                    n20=(int)(valor/20);
                }
            } else {
                n50=(int)(valor/50);
            }
            System.out.printf("%d notas de 50, %d notas de 20, e %d notas de 10", n50, n20, n10);
        } else {
            System.out.println("valor não multiplo de dez");
        }
    }
}
