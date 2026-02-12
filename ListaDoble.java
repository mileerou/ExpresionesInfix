public class ListaDoble<T> extends Lista<T> {

    private class Nodo {
        T data;
        Nodo siguiente;
        Nodo anterior;

        Nodo(T data) {
            this.data = data;
        }
    }

    private Nodo cabeza;
    private Nodo cola;

    @Override
    public void agregar(T element) {

        Nodo nuevo = new Nodo(element);

        if (cabeza == null) {
            cabeza = cola = nuevo;
        } else {
            cola.siguiente = nuevo;
            nuevo.anterior = cola;
            cola = nuevo;
        }

        size++;
    }

    @Override
    public T obtenerUltimo() {

        if (estaVacia()) {
            throw new RuntimeException("Lista vacía");
        }

        return cola.data;
    }

    @Override
    public T quitarUltimo() {

        if (estaVacia()) {
            throw new RuntimeException("Lista vacía");
        }

        T data = cola.data;

        if (cabeza == cola) {
            cabeza = cola = null;
        } else {
            cola = cola.anterior;
            cola.siguiente = null;
        }

        size--;
        return data;
    }
}

