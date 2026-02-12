public abstract class Lista<T> implements ILista<T> {

    protected int size = 0;

    @Override
    public boolean estaVacia() {
        return size == 0;
    }

    @Override
    public int tamano() {
        return size;
    }
}

