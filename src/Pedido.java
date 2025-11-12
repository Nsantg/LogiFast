public class Pedido<T> {

    private final String id;
    private final T categoria;

    public Pedido(String id, T categoria) {
        this.id = id;
        this.categoria = categoria;
    }

    public String getId() {
        return id;
    }

    public T getCategoria() {
        return categoria;
    }

    @Override
    public String toString() {
        return "Pedido{id='" + id + "', categoria=" + categoria + '}';
    }
}
