public class Main {
    public static void main(String[] args) {
        // Exibe uma mensagem no terminal indicando o que será listado
        System.out.println("Liste os números pares de 0 a 20");

        // Chama o método evenNumbers, passando o número 20 como limite
        evenNumbers(20);
    }

    // Método que recebe um número inteiro como parâmetro e imprime todos os números pares de 0 até esse número
    public static void evenNumbers(int numbers) {
        for(int i = 0; i <= numbers; i++) // laço que começa em 0 e vai até o valor recebido (neste caso, 20)
            if (i % 2 == 0) // Verifica se o número atual é par (divisível por 2 sem resto)
                System.out.print(i + " ");
    }
    
}