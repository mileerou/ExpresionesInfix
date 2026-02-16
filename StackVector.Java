import java.util.EmptyStackException;
import java.util.Vector;   

public class StackVector<T> extends AbstractStack<T> {
    private final Vector<T> data;

    public StackVector() {
        this.data = new Vector<>();
    }

    @Override
    public void push(T value) {
        data.add(value);
        size++;
    }

    @Override
    public T pop() {
        if (isEmpty()) {
            throw new EmptyStackException();
        }
        size--;
        return data.remove(size);
    }

    @Override
    public T peek() {
        if (isEmpty()) {
            throw new EmptyStackException();
        }
        return data.get(size - 1);
    }

    @Override
    public void clear() {
        data.clear();
        super.clear();
    }
}
