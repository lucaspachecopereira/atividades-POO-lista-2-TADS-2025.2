import java.util.Scanner;
public class L3Q9 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("escolha uma opção de 1 a 4: ");
        byte escolha = input.nextByte();
        input.close();
        switch (escolha) {
            case 1:
                System.out.println("Cadastrar usuario");
                break;
            case 2:
                System.out.println("listar usuarios");
                break;
            case 3:
                System.out.println("excluir usuario");
                break;
            case 4:
                System.out.println("sair");
            default:
                break;
        }
    }
}
