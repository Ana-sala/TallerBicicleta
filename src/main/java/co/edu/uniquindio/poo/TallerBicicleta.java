package co.edu.uniquindio.poo;

import java.util.ArrayList;
import java.util.Scanner;

public class TallerBicicletas {

    static ArrayList<Cliente> clientes = new ArrayList<>();
    static ArrayList<Bicicleta> bicicletas = new ArrayList<>();
    static ArrayList<Orden> ordenes = new ArrayList<>();

    static int idCliente = 1;
    static int idBici = 1;
    static int idOrden = 1;

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int opcion;

        do {

            System.out.println("\n=== TALLER DE BICICLETAS ===");
            System.out.println("1. Registrar cliente");
            System.out.println("2. Registrar bicicleta");
            System.out.println("3. Crear orden");
            System.out.println("4. Ver órdenes");
            System.out.println("0. Salir");

            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {

                case 1:
                    registrarCliente(sc);
                    break;

                case 2:
                    registrarBicicleta(sc);
                    break;

                case 3:
                    crearOrden(sc);
                    break;

                case 4:
                    verOrdenes();
                    break;

                case 0:
                    System.out.println("Programa finalizado");
                    break;

                default:
                    System.out.println("Opción incorrecta");

            }

        } while (opcion != 0);

    }

    // ===== MÉTODOS =====

    static void registrarCliente(Scanner sc) {

        System.out.println("\nNombre del cliente:");
        String nombre = sc.nextLine();

        System.out.println("Teléfono:");
        String telefono = sc.nextLine();

        Cliente cliente = new Cliente(idCliente++, nombre, telefono);
        clientes.add(cliente);

        System.out.println("Cliente registrado correctamente.");
    }

    static void registrarBicicleta(Scanner sc) {

        if (clientes.isEmpty()) {
            System.out.println("Primero registre un cliente.");
            return;
        }

        System.out.println("ID del cliente dueño:");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.println("Marca de la bicicleta:");
        String marca = sc.nextLine();

        System.out.println("Serial:");
        String serial = sc.nextLine();

        Bicicleta bici = new Bicicleta(idBici++, marca, serial, id);
        bicicletas.add(bici);

        System.out.println("Bicicleta registrada.");
    }

    static void crearOrden(Scanner sc) {

        if (bicicletas.isEmpty()) {
            System.out.println("No hay bicicletas registradas.");
            return;
        }

        System.out.println("ID de la bicicleta:");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.println("Descripción del problema:");
        String desc = sc.nextLine();

        System.out.println("Costo de mano de obra:");
        double manoObra = sc.nextDouble();

        Orden orden = new Orden(idOrden++, id, desc, manoObra);
        ordenes.add(orden);

        System.out.println("Orden creada.");
    }

    static void verOrdenes() {

        if (ordenes.isEmpty()) {
            System.out.println("No hay órdenes.");
            return;
        }

        for (Orden o : ordenes) {

            System.out.println("\nID Orden: " + o.getId());
            System.out.println("Descripción: " + o.getDescripcion());
            System.out.println("Estado: " + o.getEstado());
            System.out.println("Total: $" + o.total());
        }
    }
}