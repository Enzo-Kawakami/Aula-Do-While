import java.util.Scanner;

public class Ex3 {
    void main(){
        Scanner sc = new Scanner(System.in);
        IO.println("Digite um numero: ");
        int num = sc.nextInt();
        int valor = 0;
        valor += num;

        do{
            IO.println("Some outro numero ou (0) para sair");
            num = sc.nextInt();
            valor += num;
        }while(num != 0);
        IO.println(valor);
    }
}
