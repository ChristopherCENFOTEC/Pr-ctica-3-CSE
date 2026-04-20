import java.util.ArrayList;
import java.util.Scanner;

    public class Main {

        public static void main(String[] args) {

            PruebaMinHeap minHeapActual = new PruebaMinHeap();

            // Inserciones previas.
            minHeapActual.insertar ("Freddy", "Marino", "Humano", 1);
            minHeapActual.insertar ("Ryan", "Hi-Fi", "Hi-Fi Nevado", 4);
            minHeapActual.insertar ("Kratos", "Bamboo", "Bambuil", 34);
            minHeapActual.insertar ("Tron", "IA", "Azul", 70);
            minHeapActual.insertar ("Smoke", "Cenizeros", "Troncor", 31);
            minHeapActual.insertar ("Mark", "Híbrido", "Viltrumita", 23);
            minHeapActual.insertar ("Jhonny", "Viltrumita", "Viltrumita", 44);
            minHeapActual.insertar ("117", "Humano", "Síntetico", 76);
            minHeapActual.insertar ("Croft", "Humana", "Humana", 77);

            Scanner scan = new Scanner(System.in);

            int opcion;

            do {
                System.out.println("Buen día, bienvenido al menú de la agencia espacial ISS Musashi. ");
                System.out.println("Por favor, ingrese un dígito: ");
                System.out.println("1. Ingrese al menú de peek.");
                System.out.println("2. Ingrese al menú de inserción de nuevos aliens. ");
                System.out.println("3. Ingrese al menú eliminación de aliens por prioridad. ");
                System.out.println("4. Ingrese al menú de pop.");
                System.out.println("5. Salir del menú. ");

                opcion = scan.nextInt();
                scan.nextLine();

                switch (opcion) {
                    case 1 -> {
                        System.out.println(minHeapActual.peek());
                    }
                    case 2 -> {
                        System.out.println("Registre el nombre del alien por favor. ");
                        String nombre = scan.nextLine();
                        System.out.println("Registre la especie del alien por favor. ");
                        String especie = scan.nextLine();
                        System.out.println("Registre la raza del alien por favor. ");
                        String raza = scan.nextLine();
                        System.out.println("Registre la llave del alien por favor. ");
                        int llave = scan.nextInt();
                        scan.nextLine();
                        minHeapActual.insertar(nombre, especie, raza, llave);
                        System.out.println("Su alien ha sido agregado al monticulo con exito. ");
                        System.out.println(minHeapActual);
                    }
                    case 3 -> {
                        minHeapActual.eliminarMin();
                        System.out.println("El último alien ha sido eliminado correctamente del monticulo. ");
                        System.out.println(minHeapActual);
                    }

                    case 4 -> {
                        System.out.println(minHeapActual.pop());
                        System.out.println(minHeapActual);
                    }
                    case 5 -> {
                        System.out.println("Ha salido del sistema.");
                        break;
                    }
                    default -> System.out.println("Por favor elija una opción de las anteriormente mostradas.");
                }
            }while (opcion != 5);
        }
    }
