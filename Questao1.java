// Escreva um programa para verificar se uma expressão tem os parênteses agrupados de forma correta, ou seja, se eles estão balanceados.

import java.util.Stack;

public class Questao1 {

    public static boolean verificarBalanceamento(String expressao) {
        Stack<Character> pilha = new Stack<>(); 

        for (int i = 0; i < expressao.length(); i++) { // primeira té a última 
            char caractere = expressao.charAt(i);

            if (caractere == '(') { // essa letra é um parentese abrindo?
                pilha.push(caractere); // se for, guarda ele na pilha p lembrar de fechar dps
            }
            else if (caractere == ')') {
                if (pilha.isEmpty()) { // se estiver vazia, apareceu um ) mas sem nenhum (
                    return false;
                }
                pilha.pop(); // se não estava vazia, remove o último (
            }
        }

        return pilha.isEmpty(); // retorne true se a pilha estiver vazia, false caso o contrário
    }
    public static void main(String[] args) {
        String teste1 = "(2 + 3) * (5 - 1)"; // balanceada
        String teste2 = "((2 + 3)"; // tem um parêntese de abertura a mais, ele não foi fechado

        System.out.println("Teste 1 balanceado? " + verificarBalanceamento(teste1)); 
        System.out.println("Teste 2 balanceado? " + verificarBalanceamento(teste2)); 
    }
}
    
