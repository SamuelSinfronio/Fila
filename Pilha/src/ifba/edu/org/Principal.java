package ifba.edu.org;

import java.util.Scanner;

import ifba.edu.br.Pilha;

public class Principal {

public static boolean verificarPalindromo(String texto) {
        
       
        String limpo = texto.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
        int tamanho = limpo.length();

        if (tamanho <= 1) {
            return true;
        }

        
        Pilha pilha = new Pilha();

       
        for (int i = 0; i < tamanho; i++) {
            pilha.adiconaIncio(limpo.charAt(i));
        }

        
        for (int i = 0; i < tamanho; i++) {
            char charOriginal = limpo.charAt(i);
            char charReverso = pilha.removeInico(); 
            
            if (charOriginal != charReverso) {
                return false; 
            }
        }

        return true;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String palavra1 = "arara";
        String palavra2 = "estrutura";
        String frase1 = "Ame o poema"; 

        System.out.println("--- Testes com Pilha Separada ---");
        
       
        System.out.println("Palavra: '" + palavra1 + "' -> Palíndromo? " + verificarPalindromo(palavra1));
        System.out.println("Palavra: '" + palavra2 + "' -> Palíndromo? " + verificarPalindromo(palavra2));
        System.out.println("Frase: '" + frase1 + "' -> Palíndromo? " + verificarPalindromo(frase1));
        
       
        System.out.print("\nDigite uma palavra ou frase: ");
        String entradaUsuario = scanner.nextLine();
        System.out.println("'" + entradaUsuario + "' -> Palíndromo? " + verificarPalindromo(entradaUsuario));
        
        scanner.close();
    }
}
	

