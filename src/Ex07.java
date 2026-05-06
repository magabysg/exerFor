import java.util.Scanner;

public class Ex07 {

    void main(){
        Scanner sc = new Scanner(System.in);

        IO.println("\nDigite um numero para que mostre a tabuada dele: ");
        int numero = sc.nextInt();

        for (int i = 1; i <= 10; i++){
            int soma = numero * i;
            IO.println("Tabuada: " + i + " x " + numero + " = " + soma);
        }
    }
}