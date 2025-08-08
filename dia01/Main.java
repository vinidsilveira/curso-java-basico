import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        // Criação do objeto Scanner para ler o primeiro número digitado pelo usuário
        Scanner numero1Scanner = new Scanner(System.in);
        System.out.print("Digite o primeiro número: ");
        double numero1 = numero1Scanner.nextDouble();

        // Criação de outro objeto Scanner para ler o segundo número
        Scanner numero2Scanner = new Scanner(System.in);
        System.out.print("Digite o segundo número: ");
        double numero2 = numero2Scanner.nextDouble();

        // Realiza a soma dos dois números digitados
        double resultado = numero1 + numero2;

        // Exibe o resultado da soma na tela
        System.out.println("A soma dos números é: " + resultado);

    }
}