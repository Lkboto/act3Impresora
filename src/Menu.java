import java.util.Scanner;

public class Menu {

    private Scanner sc = new Scanner(System.in);
    private Impresora impresora;

    public Menu(Impresora impresora) {
        this.impresora = impresora;
    }

    public void iniciar() {

        int salir = 1;

        do {

            System.out.println("\n--- MENÚ IMPRESORA ---");
            System.out.println("1. Ver nivel de tóner");
            System.out.println("2. Añadir tóner");
            System.out.println("3. Imprimir páginas");
            System.out.println("4. Ver total de hojas usadas");
            System.out.println("5. Salir");
            System.out.print("Elige una opción: ");

            int opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    System.out.println("Tóner actual: " + impresora.getNivelToner() + "%");
                    break;

                case 2:
                    System.out.print("Cantidad de tóner a añadir(en porcentaje): ");
                    int cantidad = sc.nextInt();
                    int nuevoNivel = impresora.anadirToner(cantidad);

                    if (nuevoNivel == -1) {
                        System.out.println("No se pudo añadir el tóner.");
                    } else {
                        System.out.println("Nuevo nivel de tóner: " + nuevoNivel + "%");
                    }
                    break;


                case 3:
                    System.out.print("Número de páginas a imprimir: ");
                    int paginas = sc.nextInt();

                    int hojas = impresora.imprimirPaginas(paginas);

                    if (hojas == -1) {
                        System.out.println("No se pudo imprimir. Número de páginas inválido.");
                    } else {
                        System.out.println("Hojas físicas usadas: " + hojas);
                    }
                    break;


                case 4:
                    System.out.println("Total hojas usadas: " + impresora.getHojasUsadas());
                    break;

                case 5:
                    System.out.println("Saliendo del programa...");
                    salir = 0;
                    break;

                default:
                    System.out.println("Opción no válida.");
            }
        } while (salir == 1);
    }
}
