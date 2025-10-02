import java.util.ArrayDeque;
import java.util.NoSuchElementException;

public class PilaEnteros {
    private ArrayDeque<Integer> pila;

    public PilaEnteros() {
        pila = new ArrayDeque<>();
    }

    // Agregar elemento a la pila
    public void push(int elemento) {
        pila.push(elemento);
    }

    // Eliminar y devolver el elemento superior
    public int pop() {
        if (isEmpty()) {
            throw new NoSuchElementException("La pila está vacía");
        }
        return pila.pop();
    }

    // Ver el elemento superior sin eliminarlo
    public int top() {
        if (isEmpty()) {
            throw new NoSuchElementException("La pila está vacía");
        }
        return pila.peek();
    }

    // Verificar si la pila está vacía
    public boolean isEmpty() {
        return pila.isEmpty();
    }

    // Obtener el tamaño de la pila
    public int size() {
        return pila.size();
    }

    // Mostrar todos los elementos de la pila
    public void mostrarPila() {
        System.out.println("Pila: " + pila);
    }
}