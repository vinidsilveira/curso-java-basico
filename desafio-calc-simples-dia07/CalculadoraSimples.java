import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);

        // Entrada primeiro número
        System.out.print("Digite o primeiro número: ");
        double num1 = s.nextDouble();

        // Entrada operador
        System.out.print("Digite o operador (+, -, *, /): ");
        char operador = s.next().charAt(0); // pega o primeiro caractere digitado

        // Entrada do segundo número
        System.out.print("Digite o segundo número: ");
        double num2 = s.nextDouble();

        // Resultado da operação
        double resultado;

        // Lógica da operação
        switch (operador){
            case '+': // soma
            resultado = num1 + num2;
                System.out.println("Resultado: " + resultado);
                break;
            case '-': // subtração
            resultado = num1 - num2;
                System.out.println("Resultado: " + resultado);
                break;
            case '*': // multiplicação
                resultado = num1 * num2;
                System.out.println("Resultado: " + resultado);
                break;
            case '/': // divisão
                resultado = num1 / num2;
                System.out.println("Resultado: " + resultado);
                break;
            default:
                System.out.println("Operador inválido.");
        }
    }
}