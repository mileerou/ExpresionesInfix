import java.util.EmptyStackException;

public class StackLista<T> extends AbstractStack<T> {
    private final ILista<T> data;

    public StackLista(ILista<T> data) {
        if (data == null) {
            throw new IllegalArgumentException("La lista no puede ser nula");
        }
        this.data = data;
        this.size = data.tamano();
    }

    @Override
    public void push(T value) {
        data.agregar(value);
        size++;
    }

    @Override
    public T pop() {
        if (isEmpty()) {
            throw new EmptyStackException();
        }
        size--;
        return data.quitarUltimo();
    }

    @Override
    public T peek() {
        if (isEmpty()) {
            throw new EmptyStackException();
        }
        return data.obtenerUltimo();
    }

    @Override
    public void clear() {
        while (!isEmpty()) {
            data.quitarUltimo();
            size--;
        }
        super.clear();
    }
}
