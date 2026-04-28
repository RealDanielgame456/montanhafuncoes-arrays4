// Nome: Joao daniel moreira de miranda ribeiro
// Matrícula: 12619314477

public class Exercicio04 {
    public static int contarPares(int[] numeros) {
        int contador = 0;
        for (int n : numeros) {
            if (n % 2 == 0) {
                contador++;
            }
        }
        return contador;
    }

    public static void main(String[] args) {
        int[] valores = {1, 2, 3, 4, 5, 6};
        System.out.println("Quantidade de pares: " + contarPares(valores));
    }
}

