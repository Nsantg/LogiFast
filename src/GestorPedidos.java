import java.util.*;

public class GestorPedidos<T> {

    private final Queue<Pedido<T>> cola;
    private final Set<String> idsRegistrados;

    public GestorPedidos() {
        this.cola = new ArrayDeque<>();
        this.idsRegistrados = new HashSet<>();
    }

    public boolean agregarPedido(Pedido<T> pedido) {
        if (idsRegistrados.contains(pedido.getId())) {
            return false;
        }
        cola.add(pedido);
        idsRegistrados.add(pedido.getId());
        return true;
    }

    public Pedido<T> procesarSiguiente() {
        Pedido<T> procesado = cola.poll();
        if (procesado != null) {
            idsRegistrados.remove(procesado.getId());
        }
        return procesado;
    }

    public Pedido<T> buscarPedido(String id) {
        for (Pedido<T> p : cola) {
            if (p.getId().equals(id)) {
                return p;
            }
        }
        return null;
    }

    public void listarPedidos() {
        if (cola.isEmpty()) {
            System.out.println("No hay pedidos registrados.");
            return;
        }

        int contador = 1;
        for (Pedido<T> p : cola) {
            System.out.println(contador + ". " + p);
            contador++;
        }
    }

    public int cantidadPendientes() {
        return cola.size();
    }

    public boolean estaVacio() {
        return cola.isEmpty();
    }
}
