package ifba.edu.org;

import java.util.Stack;

import ifba.edu.br.Fila; 

public class Inverso {

	
	public static void inverterFila(Fila fila) {
        
       
        Stack<Object> pilhaAuxiliar = new Stack<>(); 

       
        while (!fila.verifica()) { // Enquanto a fila NÃO estiver vazia
            Object elemento = fila.remover();
            pilhaAuxiliar.push(elemento); 
        }

        
        while (!pilhaAuxiliar.isEmpty()) { 
            Object elemento = pilhaAuxiliar.pop();
            fila.inserir(elemento); 
        }
	}
    
    public static void main(String[] args) {
        
        
        Fila minhaFila = new Fila(6);

        
        minhaFila.inserir(5);
        minhaFila.inserir('C');
        minhaFila.inserir(3);
        minhaFila.inserir('A');
        
        System.out.println("--- TESTE DE INVERSÃO ---");
        
        
        System.out.print("Fila Original: ");
        minhaFila.mostrar(); 

        
        inverterFila(minhaFila);

        
        System.out.print("Fila Invertida: ");
        minhaFila.mostrar(); 
        
       
        System.out.println("Primeiro elemento removido: " + minhaFila.remover()); 
        System.out.print("Fila após remoção: ");
        minhaFila.mostrar(); 
    }
}