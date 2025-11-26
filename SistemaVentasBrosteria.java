import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class SistemaVentasBrosteria {
    static class Cliente {
        String dni;
        String nombre;

        Cliente(String dni, String nombre) {
            this.dni = dni;
            this.nombre = nombre;
        }
    }

    static class Plato {
        int id;
        String nombre;
        double precio;

        Plato(int id, String nombre, double precio) {
            this.id = id;
            this.nombre = nombre;
            this.precio = precio;
        }
    }

    static class Venta {
        Cliente cliente;
        List<Plato> platos = new ArrayList<>();
        double total = 0;

        Venta(Cliente cliente) {
            this.cliente = cliente;
        }
    }

    static List<Cliente> clientes = new ArrayList<>();
    static List<Plato> platos = new ArrayList<>();
    static List<Venta> ventas = new ArrayList<>();
    static int platoId = 1;
    static Scanner scanner = new Scanner(System.in);

    // Método para inicializar datos de ejemplo para que funcione todo sin ingresar manualmente
    public static void inicializarDatos() {
        // Agregar clientes de ejemplo
        clientes.add(new Cliente("12345678", "Juan Pérez"));
        clientes.add(new Cliente("87654321", "María García"));
        clientes.add(new Cliente("11223344", "Carlos López"));

        // Agregar platos de ejemplo (cualquier plato de brostería)
        platos.add(new Plato(platoId++, "Pollo Rostizado Entero", 25.0));
        platos.add(new Plato(platoId++, "Pollo a la Brasa Medio", 15.0));
        platos.add(new Plato(platoId++, "Papas Fritas", 5.0));
        platos.add(new Plato(platoId++, "Ensalada de Repollo", 3.0));
        platos.add(new Plato(platoId++, "Gaseosa 500ml", 2.5));
        platos.add(new Plato(platoId++, "Pollo con Tajadas", 18.0));

        System.out.println("Datos iniciales cargados: 3 clientes y 6 platos de brostería.");
    }

    public static void registrarCliente() {
        System.out.print("Ingrese el nombre del cliente: ");
        String nombre = scanner.nextLine();
        System.out.print("Ingrese el DNI del cliente: ");
        String dni = scanner.nextLine();
        Cliente cliente = new Cliente(dni, nombre);
        clientes.add(cliente);
        System.out.println("Cliente " + nombre + " registrado con éxito.");
    }

    public static void registrarPlato() {
        System.out.print("Ingrese el nombre del plato: ");
        String nombre = scanner.nextLine();
        System.out.print("Ingrese el precio del plato: ");
        double precio = 0;
        try {
            precio = Double.parseDouble(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Precio inválido. Intente de nuevo.");
            return;
        }
        Plato plato = new Plato(platoId, nombre, precio);
        platos.add(plato);
        System.out.println("Plato " + nombre + " registrado con éxito. (ID: " + platoId + ")");
        platoId++;
    }

    public static void mostrarPlatos() {
        if (platos.isEmpty()) {
            System.out.println("No hay platos registrados.");
            return;
        }
        System.out.println("Platos disponibles:");
        for (Plato plato : platos) {
            System.out.println("ID: " + plato.id + " | " + plato.nombre + " - $" + plato.precio);
        }
    }

    public static void eliminarPlato() {
        System.out.print("Ingrese el ID del plato a eliminar: ");
        int id = 0;
        try {
            id = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("ID inválido. Intente de nuevo.");
            return;
        }
        Plato platoAEliminar = null;
        for (Plato plato : platos) {
            if (plato.id == id) {
                platoAEliminar = plato;
                break;
            }
        }
        if (platoAEliminar != null) {
            platos.remove(platoAEliminar);
            System.out.println("Plato " + platoAEliminar.nombre + " eliminado con éxito.");
        } else {
            System.out.println("Plato no encontrado.");
        }
    }

    public static void realizarVenta() {
        System.out.print("Ingrese el DNI del cliente: ");
        String dni = scanner.nextLine();
        Cliente clienteVenta = null;
        for (Cliente cliente : clientes) {
            if (cliente.dni.equals(dni)) {
                clienteVenta = cliente;
                break;
            }
        }
        if (clienteVenta == null) {
            System.out.println("Cliente no encontrado.");
            return;
        }

        Venta venta = new Venta(clienteVenta);

        System.out.println("Ingrese los ID de los platos que desea comprar (0 para finalizar):");
        while (true) {
            System.out.print("ID del plato: ");
            int idPlato = 0;
            try {
                idPlato = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("ID inválido. Intente de nuevo.");
                continue;
            }
            if (idPlato == 0) {
                break;
            }
            boolean encontrado = false;
            for (Plato plato : platos) {
                if (plato.id == idPlato) {
                    venta.platos.add(plato);
                    venta.total += plato.precio;
                    encontrado = true;
                    break;
                }
            }
            if (!encontrado) {
                System.out.println("Plato no encontrado.");
            }
        }
        if (venta.platos.isEmpty()) {
            System.out.println("No se agregaron platos a la venta.");
            return;
        }
        ventas.add(venta);
        System.out.println("Venta realizada para " + clienteVenta.nombre + ". Total: $" + venta.total);
    }

    public static void mostrarBoleta() {
        System.out.print("Ingrese el DNI del cliente para mostrar su boleta: ");
        String dni = scanner.nextLine();
        for (Venta venta : ventas) {
            if (venta.cliente.dni.equals(dni)) {
                System.out.println("\nBoleta para " + venta.cliente.nombre + ":");
                for (Plato plato : venta.platos) {
                    System.out.println("- " + plato.nombre + " - $" + plato.precio);
                }
                System.out.println("Total: $" + venta.total);
                return;
            }
        }
        System.out.println("No se encontraron ventas para este cliente.");
    }

    public static void menu() {
        while (true) {
            System.out.println("\n--- Menú Sistema de Ventas Brosteria ---");
            System.out.println("1. Registrar cliente");
            System.out.println("2. Registrar plato");
            System.out.println("3. Mostrar platos");
            System.out.println("4. Eliminar plato");
            System.out.println("5. Realizar venta");
            System.out.println("6. Mostrar boleta");
            System.out.println("7. Salir");

            System.out.print("Seleccione una opción: ");
            String opcion = scanner.nextLine();

            switch (opcion) {
                case "1":
                    registrarCliente();
                    break;
                case "2":
                    registrarPlato();
                    break;
                case "3":
                    mostrarPlatos();
                    break;
                case "4":
                    eliminarPlato();
                    break;
                case "5":
                    realizarVenta();
                    break;
                case "6":
                    mostrarBoleta();
                    break;
                case "7":
                    System.out.println("Gracias por usar el Sistema de Ventas Brosteria. ¡Adiós!");
                    return;
                default:
                    System.out.println("Opción no válida. Por favor, intente de nuevo.");
            }
        }
    }

    public static void main(String[] args) {
        inicializarDatos();  // Carga datos iniciales para que funcione todo
        menu();
    }
}
