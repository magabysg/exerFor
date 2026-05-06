import java.util.Scanner;

public class Ex11DesafioEleição {

    void main(){
        Scanner sc = new Scanner(System.in);

        int maria = 0, joao = 0;
        IO.println("\nQuantas pessoas irão votar?");
        int pessoas = sc.nextInt();

        for (int i = 1; i <= pessoas; i++){
            IO.println("Qual sera seu voto? Digite abaixo sua escolha:");
            IO.println("Opções de voto: " + "\n1- Maria Torres" + "\n2- João");
            int voto = sc.nextInt();

            if (voto == 1){
                maria++;
            }else{
                joao++;
            }
        }

        IO.println("Votação encerrada! Vamos ao resultado final!");
        IO.println("Votos Maria: " + maria);
        IO.println("Votos João: " + joao);
        if (maria > joao) {
            IO.println("Maria WINS!!");

        }else if (joao > maria){
            IO.println("João WINS!!");

        }else{
            IO.println("EMPATE!! Ninguem ganhou a votação!!");
        }
    }
}