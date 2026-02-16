import java.util.ArrayList;
import java.util.EmptyStackException;

public class StackArrayList<T> extends AbstractStack<T> {
    private final ArrayList<T> data;

    public StackArrayList() {
        this.data = new ArrayList<>();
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
