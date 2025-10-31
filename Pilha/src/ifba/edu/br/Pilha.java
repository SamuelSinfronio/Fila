package ifba.edu.br;
import java.util.LinkedList;
import java.util.EmptyStackException;

public class Pilha {

	private LinkedList<Character> elementos = new LinkedList<>();

    
    public void adiconaIncio(char elemento) {
        elementos.addFirst(elemento); // Adiciona no início, que é o topo.
    }

    
    public char removeInico() {
        if (isEmpty()) {
            throw new EmptyStackException();
        }
        return elementos.removeFirst(); }
    
   
    public boolean isEmpty() {
        return elementos.isEmpty();
    }
}
