import java.util.LinkedList;
import java.util.NoSuchElementException;

public class ColaCadenas {
    private LinkedList<String> cola;

    public ColaCadenas() {
        cola = new LinkedList<>();
    }

    // Agregar elemento a la cola
    public void enqueue(String elemento) {
        cola.addLast(elemento);
    }

    // Eliminar y devolver el primer elemento
    public String dequeue() {
        if (isEmpty()) {
            throw new NoSuchElementException("La cola está vacía");
        }
        return cola.removeFirst();
    }

    // Ver el primer elemento sin eliminarlo
    public String front() {
        if (isEmpty()) {
            throw new NoSuchElementException("La cola está vacía");
        }
        return cola.getFirst();
    }

    // Verificar si la cola está vacía
    public boolean isEmpty() {
        return cola.isEmpty();
    }

    // Obtener el tamaño de la cola
    public int size() {
        return cola.size();
    }

    // Mostrar todos los elementos de la cola
    public void mostrarCola() {
        System.out.println("Cola: " + cola);
    }
}
