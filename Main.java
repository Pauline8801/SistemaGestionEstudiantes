import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        // --- Uso de arreglos para almacenamiento ---
        String[] nombres = new String[100];
        int[] ids = new int[100];
        
        // --- Variables especiales (conteo y bandera) ---
        int contador = 0;
        boolean salir = false;
        int opcion;

        while (!salir) {
            System.out.println("\n--- GESTIÓN DE ESTUDIANTES ---");
            System.out.println("1. Agregar Estudiante");
            System.out.println("2. Mostrar Lista");
            System.out.println("3. Buscar por ID");
            System.out.println("4. Salir");
            System.out.print("Elija una opción: ");
            opcion = entrada.nextInt();

            switch (opcion) {
                case 1: // FUNCIONALIDAD: AGREGAR
                    if (contador < 100) {
                        System.out.print("Ingrese nombre: ");
                        nombres[contador] = entrada.next();
                        System.out.print("Ingrese ID: ");
                        ids[contador] = entrada.nextInt();
                        contador++;
                        System.out.println("¡Guardado!");
                    } else {
                        System.out.println("Error: Capacidad llena.");
                    }
                    break;
                case 2: // FUNCIONALIDAD: MOSTRAR
                    System.out.println("--- LISTA REGISTRADA ---");
                    for (int i = 0; i < contador; i++) {
                        System.out.println("ID: " + ids[i] + " | Nombre: " + nombres[i]);
                    }
                    break;
                case 3: // FUNCIONALIDAD: BUSCAR
                    System.out.print("ID a buscar: ");
                    int buscar = entrada.nextInt();
                    boolean encontrado = false;
                    for (int i = 0; i < contador; i++) {
                        if (ids[i] == buscar) {
                            System.out.println("Encontrado: " + nombres[i]);
                            encontrado = true;
                        }
                    }
                    if (!encontrado) {
                        System.out.println("ID no encontrado.");
                    }
                    break;
                case 4: // SALIDA
                    salir = true;
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        }
    }
}
