package Maquina_Snacks;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class MaquinaSnack {

    public static void main(String[] args) {
        maquinaSnack();
    }

    public static void maquinaSnack() {
        boolean exit = false;
        Scanner console = new Scanner(System.in);

        List<Snack> productos = new ArrayList<>();

        // Mustra el inventario

        System.out.println("*** Iniciando Maquina de Snacks ***");
        ListaSnacks.mostrarSnacks();

        while (!exit) {
            try {
                int opcion = mostrarMenu(console);
                exit = ejecutarOpciones(opcion, console, productos);
            } catch (Exception e) {

                System.out.println();
                System.out.println("\n!!! Error opcion no valida. !!!");
                mostrarMenu(console);
            }
        }

    }

    private static int mostrarMenu(Scanner console) {
        var menu = """
                \n*** MENU ***

                \t1. Comprar Snack
                \t2. Mostrar Ticket
                \t3. Agregar Nuevo Snack a la maquina
                \t4. Salir

                Elija una opcion: \s""";
        System.out.print(menu);

        // Primero pide al usuario, luego lo convertimos a un numero y lo retornamos
        return Integer.parseInt(console.nextLine());
    }

    private static boolean ejecutarOpciones(int opcion, Scanner console, List<Snack> productos) {

        boolean exit = false;
        switch (opcion) {
            case 1:
                comprarSnack(console, productos);
                break;
            case 2:
                mostrarTicket(productos);
                break;
            case 3:
                agregarSnack(console);
                break;
            case 4:
                System.out.println("Programa Finalizado.");

                exit = true;
                break;
            default:
                break;
        }

        return exit;
    }

    private static void comprarSnack(Scanner consola, List<Snack> productos) {

        boolean encontrado = false;

        System.out.print("\nIngrese id?:\s");
        int id = Integer.parseInt(consola.nextLine());

        for (Snack snack : ListaSnacks.getListaSnacks()) {
            if (snack.getIdSnack() == id) {
                productos.add(snack);
                encontrado = true;
                System.out.println("\nOk, Snack agregado: " + snack);
                break;
            }
        }

        if (!encontrado) {
            System.out.println("Producto no encontrado con el id: " + id);
        }
    }

    private static void mostrarTicket(List<Snack> productos) {

        String ticket = "\n*** Ticket ***\n";
        double total = 0.0;

        for (var snacksComprado : productos) {
            ticket += "\n\t-> Nombre: " + snacksComprado.getName() + "\n" +
                    "\t-> Precio: " + "%.2f".formatted(snacksComprado.getPrice()) + "\n\n" + "\t---------------------\n";
            total += snacksComprado.getPrice();
        }

        ticket += "\tTOTAL -> $" + total;
        System.out.println(ticket);
    }

    private static void agregarSnack(Scanner consola) {
        System.out.print("Nombre: ");
        String name = consola.nextLine();
        System.out.print("Precio: ");
        double price = Double.parseDouble(consola.nextLine());

        ListaSnacks.agregarSnack(new Snack(name, price));
        System.out.println("\nSnack agregado corectamente.");
        ListaSnacks.mostrarSnacks();
    }
}
