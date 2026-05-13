import java.util.Scanner;

public class Ex4 {
    void main(){
        Scanner sc = new Scanner(System.in);
        IO.println("Digite um numero: ");
        int num = sc.nextInt();
        int i = 0;

        do{
            i++;
            IO.println(num*i);

        }while(i <10);

    }
}
