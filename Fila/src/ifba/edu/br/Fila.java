package ifba.edu.br;

public class Fila {

    private Object[] elementos;
    private int tamanho;
    private int inicio; 
    private int fim;    
    
   
    public Fila(int capacidade) {
        this.elementos = new Object[capacidade];
        this.tamanho = 0;
        this.inicio = 0;
        this.fim = -1; 
    }

   
    public void inserir(Object a) {
        if (tamanho == elementos.length) {
            System.out.println("Erro: A fila está cheia!");
            return;
        }

      
        fim = (fim + 1) % elementos.length; 
        elementos[fim] = a;
        tamanho++;
    }

    
    public Object remover() {
        if (verifica()) {
            return null;
        }

        Object a = elementos[inicio];
        
        elementos[inicio] = null; 
        
        
        inicio = (inicio + 1) % elementos.length;
        tamanho--;
        return a;
    }

    public boolean verifica() {
        // Renomeei de 'verifica' para 'estaVazia' para maior clareza, mas mantive o nome original.
        return tamanho == 0;
    }

   
    public void mostrar() {
        if (verifica()) {
            System.out.println("[] (Fila Vazia)");
            return;
        }

        System.out.print("[");
        for (int i = 0; i < tamanho; i++) {
            
            int indice = (inicio + i) % elementos.length;
            System.out.print(elementos[indice]);
            if (i < tamanho - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }
}