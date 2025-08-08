import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        Scanner s = new Scanner(System.in); // objeto para ler entrada do usuário

        // Coleta 3 números
        System.out.print("Digite o primeiro número: ");
        int num1 = s.nextInt();

        System.out.print("Digite o segundo número: ");
        int num2 = s.nextInt();

        System.out.print("Digite o terceiro número: ");
        int num3 = s.nextInt();

        // Exibição dos números ordem inversa
        System.out.println("Números na ordem inversa:");
        System.out.println(num3);
        System.out.println(num2);
        System.out.println(num1);
    }
}