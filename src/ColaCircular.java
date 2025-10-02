import java.util.NoSuchElementException;

public class ColaCircular {
    private int[] arreglo;
    private int frente;
    private int fin;
    private int tamaño;
    private int capacidad;

    public ColaCircular(int capacidad) {
        this.capacidad = capacidad;
        this.arreglo = new int[capacidad];
        this.frente = 0;
        this.fin = -1;
        this.tamaño = 0;
    }

    // Agregar elemento a la cola circular
    public void enqueue(int elemento) {
        if (isFull()) {
            System.out.println("La cola circular está llena. No se puede agregar: " + elemento);
            return;
        }

        fin = (fin + 1) % capacidad;
        arreglo[fin] = elemento;
        tamaño++;
    }

    // Eliminar y devolver el primer elemento
    public int dequeue() {
        if (isEmpty()) {
            throw new NoSuchElementException("La cola circular está vacía");
        }

        int elemento = arreglo[frente];
        frente = (frente + 1) % capacidad;
        tamaño--;
        return elemento;
    }

    // Ver el primer elemento sin eliminarlo
    public int front() {
        if (isEmpty()) {
            throw new NoSuchElementException("La cola circular está vacía");
        }
        return arreglo[frente];
    }

    // Verificar si la cola está vacía
    public boolean isEmpty() {
        return tamaño == 0;
    }

    // Verificar si la cola está llena
    public boolean isFull() {
        return tamaño == capacidad;
    }

    // Obtener el tamaño actual de la cola
    public int size() {
        return tamaño;
    }

    // Obtener la capacidad máxima de la cola
    public int capacidad() {
        return capacidad;
    }

    // Mostrar todos los elementos de la cola circular
    public void mostrarCola() {
        if (isEmpty()) {
            System.out.println("Cola circular: []");
            return;
        }

        System.out.print("Cola circular: [");
        for (int i = 0; i < tamaño; i++) {
            int index = (frente + i) % capacidad;
            System.out.print(arreglo[index]);
            if (i < tamaño - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }
}
