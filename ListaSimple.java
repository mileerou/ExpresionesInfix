public class ListaSimple<T> extends Lista<T> {

    private class Nodo {
        T data;
        Nodo siguiente;

        Nodo(T data) {
            this.data = data;
            this.siguiente = null;
        }
    }

    private Nodo cabeza;

    @Override
    public void agregar(T element) {

        Nodo nuevo = new Nodo(element);

        if (cabeza == null) {
            cabeza = nuevo;
        } else {
            Nodo actual = cabeza;
            while (actual.siguiente != null) {
                actual = actual.siguiente;
            }
            actual.siguiente = nuevo;
        }

        size++;
    }

    @Override
    public T obtenerUltimo() {

        if (estaVacia()) {
            throw new RuntimeException("Lista vacía");
        }

        Nodo actual = cabeza;
        while (actual.siguiente != null) {
            actual = actual.siguiente;
        }

        return actual.data;
    }

    @Override
    public T quitarUltimo() {

        if (estaVacia()) {
            throw new RuntimeException("Lista vacía");
        }

        if (cabeza.siguiente == null) {
            T data = cabeza.data;
            cabeza = null;
            size--;
            return data;
        }

        Nodo actual = cabeza;
        while (actual.siguiente.siguiente != null) {
            actual = actual.siguiente;
        }

        T data = actual.siguiente.data;
        actual.siguiente = null;
        size--;
        return data;
    }
}

