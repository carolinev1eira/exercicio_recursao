public class Questao3 {
    
    public static int converterBinario(int binario, int potencia) {
    
        if (binario == 0) {
            return 0;
        }

        int ultimoDigito = binario % 10;
        int valorAtual = ultimoDigito * (int) Math.pow(2, potencia);

        return valorAtual + converterBinario(binario / 10, potencia + 1);
    }
    public static void main(String[] args) {
        int binario = 1011; 
        
        int decimal = converterBinario(binario, 0);
        
        System.out.println("O binário " + binario + " em decimal é: " + decimal);
    }
}

