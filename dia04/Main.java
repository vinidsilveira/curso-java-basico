public class Main {
    public static void main(String[] args) {
        // Números pares na mesma linha
        for (int i = 1; i <=100; i++){
            if (i % 2 == 0){
                System.out.print(i + " ");
            }
        }

        // quebra linha
        System.out.println();

        // Imprime frase com espaçamento
        String frase = "Java é top";

        for (int i = 0; i < frase.length(); i++){
            System.out.print(frase.charAt(i) + " ");
        }
    }
}