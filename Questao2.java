public class Questao2 {

    public static int calcularFatorial(int n) {
        if (n == 0 || n == 1) { // se n for 0 ou 1, retorna 1
            return 1;
        }
        return n * calcularFatorial(n - 1); 
    }
    public static void main(String[] args) {
        int numero = 5;
        int resultado = calcularFatorial(numero);
        System.out.println("O fatorial de " + numero + " é: " + resultado);
    }
}

