import java.util.ArrayList;
import java.util.Scanner;

public class Test {
    static void main() {
        ArrayList<Agenda> agenda = new ArrayList<>();
        System.out.println("AGENDA DE CONTACTOS");
        System.out.println("===================");
        System.out.println("1. Añadir contactos");
        System.out.println("2. Mostrar todos los contactos");
        System.out.println("3. Buscar contacto");
        System.out.println("4. Salir");
        Scanner sc = new Scanner(System.in);
        int opcion = 0;
        while (opcion != 4) {
            System.out.println("Elige la opción:");
            opcion = sc.nextInt();
            if (opcion == 1){
                System.out.println("Ingresa el nombre del contacto:");
                String nombre = sc.next();
                System.out.println("Ingresa el telefono del contacto:");
                int telefono = Integer.parseInt(sc.next());
                Agenda contacto = new Agenda(nombre,telefono);
                agenda.add(contacto);
            }
            if (opcion == 2){
                for (int i = 0; i < agenda.size(); i++) {
                    System.out.println(agenda.get(i));
                }
            }
            if (opcion == 3){
                System.out.println("Ingresa el nombre del contacto: ");
                String nombre = sc.next();
                for (Agenda a : agenda){
                    if (a.getNombre().equals(nombre)){
                        System.out.println(a);
                    } else {
                        System.out.println("El nombre del contacto no coinciden");
                    }
                }
            }
        }

    }
}