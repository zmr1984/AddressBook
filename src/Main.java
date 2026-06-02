import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        AddressBook agenda = new AddressBook();

        agenda.load();

        int opcion;

        do {

            System.out.println("\n|||||| AGENDA TELEFÓNICA ||||||");
            System.out.println("1. Mostrar contactos");
            System.out.println("2. Agregar contacto");
            System.out.println("3. Eliminar contacto");
            System.out.println("4. Buscar contacto");
            System.out.println("5. Editar contacto");
            System.out.println("6. Guardar cambios");
            System.out.println("7. Salir");
            System.out.print("Selecciona la opción deseada: ");

            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {

                case 1:

                    agenda.list();

                    break;

                case 2:

                    System.out.print("Número telefónico: ");
                    String numero = scanner.nextLine();

                    System.out.print("Nombre: ");
                    String nombre = scanner.nextLine();

                    agenda.create(numero, nombre);

                    break;

                case 3:

                    System.out.print("Número a eliminar: ");

                    String eliminar = scanner.nextLine();

                    agenda.delete(eliminar);

                    break;

                case 4:

                    System.out.print("Número a buscar: ");

                    String buscar = scanner.nextLine();

                    agenda.buscar(buscar);

                    break;

                case 5:

                    System.out.print("Número del contacto: ");

                    String numeroEditar = scanner.nextLine();

                    System.out.print("Nuevo nombre: ");

                    String nuevoNombre = scanner.nextLine();

                    agenda.editar(numeroEditar, nuevoNombre);

                    break;

                case 6:

                    agenda.save();

                    break;

                case 7:

                    agenda.save();

                    System.out.println("Saliendo del sistema...");

                    break;

                default:

                    System.out.println("Opción no válida.");
            }

        } while (opcion != 7);

        scanner.close();
    }
}