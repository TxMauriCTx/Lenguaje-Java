import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class SistemaVentas {
    static class Cliente {
        String dni;
        String nombre;

        Cliente(String dni, String nombre) {
            this.dni = dni;
            this.nombre = nombre;
        }
    }

    static class Producto {
        int id;
        String nombre;
        double precio;

        Producto(int id, String nombre, double precio) {
            this.id = id;
            this.nombre = nombre;
            this.precio = precio;
        }
    }

    static class Venta {
        Cliente cliente;
        List<Producto> productos = new ArrayList<>();
        double total = 0;

        Venta(Cliente cliente) {
            this.cliente = cliente;
        }
    }

    static List<Cliente> clientes = new ArrayList<>();
    static List<Producto> productos = new ArrayList<>();
    static List<Venta> ventas = new ArrayList<>();
    static int productoId = 1;
    static Scanner scanner = new Scanner(System.in);

    public static void registrarCliente() {
        System.out.print("Ingrese el nombre del cliente: ");
        String nombre = scanner.nextLine();
        System.out.print("Ingrese el DNI del cliente: ");
        String dni = scanner.nextLine();
        Cliente cliente = new Cliente(dni, nombre);
        clientes.add(cliente);
        System.out.println("Cliente " + nombre + " registrado con éxito.");
    }

    public static void registrarProducto() {
        System.out.print("Ingrese el nombre del producto: ");
        String nombre = scanner.nextLine();
        System.out.print("Ingrese el precio del producto: ");
        double precio = Double.parseDouble(scanner.nextLine());
        Producto producto = new Producto(productoId, nombre, precio);
        productos.add(producto);
        System.out.println("Producto " + nombre + " registrado con éxito. (ID: " + productoId + ")");
        productoId++;
    }

    public static void mostrarProductos() {
        if (productos.isEmpty()) {
            System.out.println("No hay productos registrados.");
            return;
        }
        System.out.println("Productos disponibles:");
        for (Producto producto : productos) {
            System.out.println("ID: " + producto.id + " | " + producto.nombre + " - $" + producto.precio);
        }
    }

    public static void eliminarProducto() {
        System.out.print("Ingrese el ID del producto a eliminar: ");
        int id = Integer.parseInt(scanner.nextLine());
        Producto productoAEliminar = null;
        for (Producto producto : productos) {
            if (producto.id == id) {
                productoAEliminar = producto;
                break;
            }
        }
        if (productoAEliminar != null) {
            productos.remove(productoAEliminar);
            System.out.println("Producto " + productoAEliminar.nombre + " eliminado con éxito.");
        } else {
            System.out.println("Producto no encontrado.");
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

        System.out.println("Ingrese los ID de los productos que desea comprar (0 para finalizar):");
        while (true) {
            System.out.print("ID del producto: ");
            int idProducto = Integer.parseInt(scanner.nextLine());
            if (idProducto == 0) {
                break;
            }
            boolean encontrado = false;
            for (Producto producto : productos) {
                if (producto.id == idProducto) {
                    venta.productos.add(producto);
                    venta.total += producto.precio;
                    encontrado = true;
                    break;
                }
            }
            if (!encontrado) {
                System.out.println("Producto no encontrado.");
            }
        }
        ventas.add(venta);
        System.out.println("Venta realizada para " + clienteVenta.nombre + ".");
    }

    public static void mostrarBoleta() {
        System.out.print("Ingrese el DNI del cliente para mostrar su boleta: ");
        String dni = scanner.nextLine();
        for (Venta venta : ventas) {
            if (venta.cliente.dni.equals(dni)) {
                System.out.println("\nBoleta para " + venta.cliente.nombre + ":");
                for (Producto producto : venta.productos) {
                    System.out.println("- " + producto.nombre + " - $" + producto.precio);
                }
                System.out.println("Total: $" + venta.total);
                return;
            }
        }
        System.out.println("No se encontraron ventas para este cliente.");
    }

    public static void menu() {
        while (true) {
            System.out.println("\n--- Menú ---");
            System.out.println("1. Registrar cliente");
            System.out.println("2. Registrar producto");
            System.out.println("3. Mostrar productos");
            System.out.println("4. Eliminar producto");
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
                    registrarProducto();
                    break;
                case "3":
                    mostrarProductos();
                    break;
                case "4":
                    eliminarProducto();
                    break;
                case "5":
                    realizarVenta();
                    break;
                case "6":
                    mostrarBoleta();
                    break;
                case "7":
                    System.out.println("Gracias por usar el sistema. ¡Adiós!");
                    return;
                default:
                    System.out.println("Opción no válida. Por favor, intente de nuevo.");
            }
        }
    }

    public static void main(String[] args) {
        menu();
    }
}