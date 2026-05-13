import java.util.Scanner;

public class Ex6 {
    void main(){
        Scanner sc = new Scanner(System.in);
        IO.println("Digite um numero: ");
        Double valor = sc.nextDouble();
        int acao;
        double num = 0;
        do{

            IO.println("\n"+"(1)Somar"+"\n"+"(2)Subtrair"+"\n"+"(3)Multiplicar"+"\n"+"(4)Dividir");
            IO.println(valor);
            IO.println("\n"+"(5)sair");
            acao = sc.nextInt();

            if (acao == 1){
                IO.println("Digite Quanto quer Somar");
                num = sc.nextInt();
                valor += num;
            }
            else if (acao == 2){
                IO.println("Digite Quanto quer Subtrair");
                num = sc.nextDouble();
                valor -= num;
            }
            else if (acao == 3){
                IO.println("Digtite Quanto quer Multiplicar");
                num = sc.nextDouble();
                valor *= num;
            }
            else if(acao == 4){
                IO.println("Digite Quanto quer Dividir");
                num = sc.nextDouble();
                valor /= num;
            }
            else if (acao == 5){
                IO.println("...");
            }
            else
                IO.println("Nao Temos essa Opção");

        }while(acao != 5);
    }
}
