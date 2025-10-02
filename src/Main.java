import java.util.NoSuchElementException;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== DEMOSTRACIÓN DE ESTRUCTURAS DE DATOS ===\n");

        // Probar la pila
        testPila();

        // Probar la cola
        testCola();

        // Probar la cola circular
        testColaCircular();
    }

    public static void testPila() {
        System.out.println("1. PILA DE ENTEROS CON ArrayDeque");
        System.out.println("----------------------------------");

        PilaEnteros pila = new PilaEnteros();

        // Apilar elementos
        pila.push(10);
        pila.push(20);
        pila.push(30);

        System.out.println("Elementos apilados: 10, 20, 30");
        System.out.println("Top: " + pila.top());
        System.out.println("Pop: " + pila.pop());
        System.out.println("Top después de pop: " + pila.top());
        System.out.println("Tamaño: " + pila.size());
        System.out.println("¿Está vacía? " + pila.isEmpty());

        pila.push(40);
        System.out.println("Nuevo elemento apilado: 40");
        System.out.println("Top: " + pila.top());
        System.out.println("Tamaño final: " + pila.size());
        System.out.println();
    }

    public static void testCola() {
        System.out.println("2. COLA DE CADENAS CON LinkedList");
        System.out.println("----------------------------------");

        ColaCadenas cola = new ColaCadenas();

        // Encolar elementos
        cola.enqueue("Hola");
        cola.enqueue("Mundo");
        cola.enqueue("Java");
        cola.enqueue("IntelliJ");

        System.out.println("Elementos encolados: Hola, Mundo, Java, IntelliJ");
        System.out.println("Front: " + cola.front());
        System.out.println("Dequeue: " + cola.dequeue());
        System.out.println("Front después de dequeue: " + cola.front());
        System.out.println("Tamaño: " + cola.size());
        System.out.println("¿Está vacía? " + cola.isEmpty());

        cola.enqueue("IDE");
        System.out.println("Nuevo elemento encolado: IDE");
        System.out.println("Tamaño final: " + cola.size());
        System.out.println();
    }

    public static void testColaCircular() {
        System.out.println("3. COLA CIRCULAR DE ENTEROS CON ARREGLO FIJO");
        System.out.println("---------------------------------------------");

        ColaCircular colaCircular = new ColaCircular(5);

        // Encolar elementos
        System.out.println("Capacidad de la cola: 5");
        colaCircular.enqueue(1);
        colaCircular.enqueue(2);
        colaCircular.enqueue(3);
        colaCircular.enqueue(4);

        System.out.println("Elementos encolados: 1, 2, 3, 4");
        colaCircular.mostrarCola();

        System.out.println("Dequeue: " + colaCircular.dequeue());
        System.out.println("Dequeue: " + colaCircular.dequeue());
        System.out.println("Después de dos dequeue:");
        colaCircular.mostrarCola();

        colaCircular.enqueue(5);
        colaCircular.enqueue(6);
        System.out.println("Encolados 5 y 6:");
        colaCircular.mostrarCola();

        System.out.println("Front: " + colaCircular.front());
        System.out.println("Tamaño: " + colaCircular.size());
        System.out.println("¿Está vacía? " + colaCircular.isEmpty());
        System.out.println("¿Está llena? " + colaCircular.isFull());

        // Intentar agregar a cola llena
        System.out.println("Intentando encolar 7...");
        colaCircular.enqueue(7);
        colaCircular.mostrarCola();
    }
}