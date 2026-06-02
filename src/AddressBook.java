import java.io.*;
import java.util.HashMap;
import java.util.Map;

public class AddressBook {

    private HashMap<String, String> contactos;
    private final String ARCHIVO = "contactos.csv";

    public AddressBook() {
        contactos = new HashMap<>();
    }

    // Se cargan los contactos desde CSV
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

    // Guardar los contactos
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

    // Mostrar los contactos guardados
    public void list() {

        System.out.println("\nCONTACTOS:");

        if (contactos.isEmpty()) {

            System.out.println("No se tienen contactos registrados.");

            return;
        }

        for (Map.Entry<String, String> contacto : contactos.entrySet()) {

            System.out.println(contacto.getKey() + " : " + contacto.getValue());

        }
    }

    // Crear contacto nuevo
    public void create(String numero, String nombre) {

        if (!validarTelefono(numero)) {

            System.out.println("ERROR: El número telefónico debe contener exactamente 10 dígitos numéricos. Revisa el número.");

            return;
        }

        if (contactos.containsKey(numero)) {

            System.out.println("ERROR: Ya existe un contacto con ese número.");

            return;
        }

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

    public boolean validarTelefono(String numero) {

        // Debe tener exactamente 10 caracteres
        if (numero.length() != 10) {
            return false;
        }

        // Verificar que todos sean números
        for (int i = 0; i < numero.length(); i++) {

            if (!Character.isDigit(numero.charAt(i))) {
                return false;
            }
        }

        return true;
    }

    // Buscar numero
    public void buscar(String numero) {

        if (contactos.containsKey(numero)) {

            System.out.println("\nCONTACTO ENCONTRADO");

            System.out.println(numero + " : " + contactos.get(numero));

        } else {

            System.out.println("No existe un contacto con ese número.");
        }
    }

    // Editar nombre de numero registrado
    public void editar(String numero, String nuevoNombre) {

        if (!validarTelefono(numero)) {

            System.out.println("Número telefónico inválido.");
            return;
        }

        if (contactos.containsKey(numero)) {

            contactos.put(numero, nuevoNombre);

            System.out.println("Contacto actualizado correctamente.");

        } else {

            System.out.println("No existe un contacto con ese número.");
        }
    }

}