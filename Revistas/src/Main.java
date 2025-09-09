
import java.util.Scanner;

public class Main {
    static String[] revistas = {
            "Perfumes",
            "Bases",
            "Delineador",
            "Colonias",
            "Protector solar",
            "Labiales"
    };

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion;
        do{
            System.out.println("\n--- MENÚ CATÁLOGO DE REVISTAS ---");
            System.out.println("1. Buscar revista");
            System.out.println("2. Mostrar catálogo");
            System.out.println("3. Salir");
            System.out.print("Elige una opción: ");
            opcion = sc.nextInt();
            sc.nextLine();
            switch (opcion){
                case 1:
                    System.out.print("Ingresa el título de la revista a buscar: ");
                    String titulo = sc.nextLine();
                    //Llamamos a la funcion de busqueda interativa
                    boolean encontrado = busquedainterativa(revistas,titulo);
                    if (encontrado) {
                        System.out.println("Se ha Encontrado");
                    } else {
                        System.out.println("No se ha encontrado");
                    }
                    break;
                case 2:
                    System.out.println("--- Catalogos de la revista ---");
                    for(String catalogo : revistas){
                        System.out.println("- " + catalogo);
                    }
                    break;
                case 3:
                    System.out.println("Saliendo del programa");
                    break;
                default:
                    System.out.println("Opcion invalida");
            }
        }while(opcion!=3);
        sc.close();
    }
    public static boolean busquedainterativa(String[] lista_revistas, String titulo){
        //Aqui va recorriendo en la lista por los indices buscando el valor que se desea encontrar
        for (int i = 0; i < lista_revistas.length; i++) {
            if (lista_revistas[i].equalsIgnoreCase(titulo)) {
                return true; // Encontrado
            }
        }
        return false; // No encontrado
    }
}

