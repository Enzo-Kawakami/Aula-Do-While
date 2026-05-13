import java.util.Scanner;

public class Exemplo {
    void main() {
        Scanner sc = new Scanner(System.in);
        IO.println("Digite sua Senha : ");
        int senha = sc.nextInt();

        if (senha == 1234) {

        } else
            do {
                IO.println("Senha Incorreta. Tente Novamente ");
                senha = sc.nextInt();
            } while (senha != 1234);
        IO.println("Senha Correta. Celular Desbloqueado");


    }
}
