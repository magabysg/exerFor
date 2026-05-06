import java.util.Scanner;

public class Ex10 {

    void main(){
        Scanner sc = new Scanner(System.in);

        int notaResultado = 0;
        for (int i = 1; i <= 5; i++){
            IO.println("\nDigite a nota do aluno:");
            int nota = sc.nextInt();

            notaResultado += nota;
        }
        int notaFinal = notaResultado / 5;
        IO.println(notaFinal);
    }
}