import java.util.Scanner;

public class Ex07 {
    void main(){
        Scanner sc = new Scanner(System.in);
        int num;
        do{
            IO.println("Tente Acertar o Numero Secreto: ");
             num = sc.nextInt();
        }while(num != 7);
    }
}
