import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // criando uma instância de Scanner
        Scanner lerNumeros = new Scanner(System.in);

        // solicitando ao usuário que digite um número
        System.out.print("Digite um número: ");
        int numero = lerNumeros.nextInt();
        if (numero <9 && numero >= 1){
            System.out.println("Este número tem 1 dígito.");
        }
        else if (numero <100 && numero >= 10){
            System.out.println("Este número tem 2 dígitos.");
        }

        else if (numero <1000 && numero >=100){
            System.out.println("Este número tem 3 dígitos.");
        }

        else if (numero <10000 && numero >= 1000){
            System.out.println("Este número tem 4 dígitos.");
        }

        else
            System.out.println("Este número tem 5 ou mais dígitos.");

    }
}