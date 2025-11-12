import java.util.Random;
import java.util.Scanner;
import java.util.UUID;

public class Simulacion {

    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        GestorPedidos<Categorias> gestor = new GestorPedidos<>();
        int opcion;

        do {
            System.out.println("\n=== MENU PRINCIPAL ===");
            System.out.println("1. Insertar pedido");
            System.out.println("2. Buscar pedido");
            System.out.println("3. Listar pedidos");
            System.out.println("4. Procesar siguiente pedido en la cola");
            System.out.println("5. Simular llegada de 50 pedidos");
            System.out.println("6. Simular inserción de 10.000 pedidos");
            System.out.println("7. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1 -> insertarPedidoManual(gestor);
                case 2 -> buscarPedidoManual(gestor);
                case 3 -> gestor.listarPedidos();
                case 4 -> procesarSiguiente(gestor);
                case 5 -> simular50Pedidos(gestor);
                case 6 -> simular10000Pedidos();
                case 7 -> System.out.println("Saliendo...");
                default -> System.out.println("Opción inválida.");
            }

        } while (opcion != 7);
    }

    private static void insertarPedidoManual(GestorPedidos<Categorias> gestor) {
        System.out.println("\nSeleccione categoría del pedido:");

        int index = 1;
        for (Categorias c : Categorias.values()) {
            System.out.println(index + ". " + c);
            index++;
        }

        System.out.print("Opción: ");
        int seleccion = scanner.nextInt();
        scanner.nextLine();

        if (seleccion < 1 || seleccion > Categorias.values().length) {
            System.out.println("Opción inválida.");
            return;
        }

        Categorias categoria = Categorias.values()[seleccion - 1];
        String id = UUID.randomUUID().toString();

        Pedido<Categorias> pedido = new Pedido<>(id, categoria);
        boolean agregado = gestor.agregarPedido(pedido);

        if (agregado) {
            System.out.println("Pedido agregado correctamente con ID: " + id);
        } else {
            System.out.println("Error: El pedido ya existe.");
        }
    }

    private static void buscarPedidoManual(GestorPedidos<Categorias> gestor) {
        System.out.print("Ingrese el ID a buscar: ");
        String id = scanner.nextLine();

        Pedido<Categorias> encontrado = gestor.buscarPedido(id);
        if (encontrado == null) {
            System.out.println("Pedido no encontrado.");
        } else {
            System.out.println("Pedido encontrado: " + encontrado);
        }
    }

    private static void procesarSiguiente(GestorPedidos<Categorias> gestor) {
        if (gestor.estaVacio()) {
            System.out.println("No hay pedidos en la cola.");
            return;
        }
        Pedido<Categorias> procesado = gestor.procesarSiguiente();
        System.out.println("Pedido procesado: " + procesado);
    }

    private static void simular50Pedidos(GestorPedidos<Categorias> gestor) {
        Random random = new Random();

        for (int i = 0; i < 50; i++) {
            String id = UUID.randomUUID().toString();
            Categorias categoria = Categorias.values()[random.nextInt(Categorias.values().length)];
            Pedido<Categorias> pedido = new Pedido<>(id, categoria);
            gestor.agregarPedido(pedido);
        }

        System.out.println("Se agregaron 50 pedidos simulados.");
        System.out.println("Pedidos en cola: " + gestor.cantidadPendientes());
    }

    private static void simular10000Pedidos() {
        GestorPedidos<Categorias> gestor = new GestorPedidos<>();
        Random random = new Random();

        long inicio = System.nanoTime();

        for (int i = 0; i < 10_000; i++) {
            String id = UUID.randomUUID().toString();
            Categorias categoria = Categorias.values()[random.nextInt(Categorias.values().length)];
            Pedido<Categorias> pedido = new Pedido<>(id, categoria);
            gestor.agregarPedido(pedido);
        }

        long fin = System.nanoTime();
        long tiempoMs = (fin - inicio) / 1_000_000;

        System.out.println("Tiempo total de inserción de 10.000 pedidos: " + tiempoMs + " ms");
    }
}
