import java.util.Scanner;

public class Ex8 {
    void main(){
        Scanner sc = new Scanner(System.in);
       int sair = 0;
       int cadastro = 0;
        do {
            IO.println("Digite um Nome: ");
            String nome = sc.nextLine();
            switch(nome){
                case "Sair":
                    sair ++;
                default:
                    cadastro += 1;
            }
        }while(sair != 1);
        IO.println("Total de Nomes Cadastrados: "+cadastro);

    }
}
