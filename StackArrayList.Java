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
    }

    @Override
    public T pop() {
        if (data.isEmpty()) throw new EmptyStackException();
        return data.remove(data.size() - 1);
    }

    @Override
    public T peek() {
        if (data.isEmpty()) throw new EmptyStackException();
        return data.get(data.size() - 1);
    }

    @Override
    public int size() {
        return data.size();
    }

    @Override
    public boolean isEmpty() {
        return data.isEmpty();
    }

    @Override
    public void clear() {
        data.clear();
    }
}
