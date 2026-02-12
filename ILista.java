public interface ILista<T> {

    void agregar(T element);      

    T quitarUltimo();

    T obtenerUltimo();

    boolean estaVacia();

    int tamano();
}
