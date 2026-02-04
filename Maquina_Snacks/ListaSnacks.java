package Maquina_Snacks;

import java.util.ArrayList;
import java.util.List;

public class ListaSnacks {
    
    private static List<Snack> listaSnacks; // Porque static
    
    static {
        listaSnacks = new ArrayList<>();
        listaSnacks.add(new Snack("Chocolate", 10.19));
        listaSnacks.add(new Snack("Dorito", 8.99));
        listaSnacks.add(new Snack("Barritas de Proteina", 40.2));
    }
    
    public static void agregarSnack(Snack snack){
        listaSnacks.add(snack);
    }

    public static void mostrarSnacks(){
        String inventario = "";
        for(Snack sk : listaSnacks){
            inventario += sk.toString() +'\n';
        }

        System.out.println("*** Inventario ***\n\n" + inventario);
    }

    public static List<Snack> getListaSnacks(){
        return listaSnacks;
    }

}

/**
 * Funcionalidades de la app
 * 
 * 1. Comprar snack
 * 2. Mostrar Ticket
 * 3. Agregar nuevo snack
 * 
 */