import java.io.*;
import java.util.HashMap;
import java.util.Map;

public class AddressBook {

    private HashMap<String, String> contactos;
    private final String ARCHIVO = "contactos.csv";

    public AddressBook() {
        contactos = new HashMap<>();
    }

    // Cargar contactos desde CSV
    public void load() {

        File archivo = new File(ARCHIVO);

        if (!archivo.exists()) {
            System.out.println("No existe archivo de contactos. Se creará automáticamente.");
            return;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {

            String linea;

            while ((linea = br.readLine()) != null) {

                String[] datos = linea.split(",");

                if (datos.length == 2) {
                    contactos.put(datos[0], datos[1]);
                }
            }

        } catch (IOException e) {

            System.out.println("Error al cargar contactos: " + e.getMessage());

        }
    }

    // Guardar contactos
    public void save() {

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(ARCHIVO))) {

            for (Map.Entry<String, String> contacto : contactos.entrySet()) {

                bw.write(contacto.getKey() + "," + contacto.getValue());

                bw.newLine();
            }

            System.out.println("Contactos guardados correctamente.");

        } catch (IOException e) {

            System.out.println("Error al guardar contactos: " + e.getMessage());

        }
    }

    // Mostrar contactos
    public void list() {

        System.out.println("\nCONTACTOS:");

        if (contactos.isEmpty()) {

            System.out.println("No existen contactos registrados.");

            return;
        }

        for (Map.Entry<String, String> contacto : contactos.entrySet()) {

            System.out.println(contacto.getKey() + " : " + contacto.getValue());

        }
    }

    // Crear contacto
    public void create(String numero, String nombre) {

        contactos.put(numero, nombre);

        System.out.println("Contacto agregado correctamente.");
    }

    // Eliminar contacto
    public void delete(String numero) {

        if (contactos.containsKey(numero)) {

            contactos.remove(numero);

            System.out.println("Contacto eliminado correctamente.");

        } else {

            System.out.println("El número no existe.");
        }
    }
}
