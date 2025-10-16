import java.util.ArrayList;
import java.util.Scanner;

public class VistaPersonal {
    private final ControladorPersonal controlador;
    private final Scanner sc = new Scanner(System.in);

    public VistaPersonal(ControladorPersonal controlador) {
        this.controlador = controlador;
    }

    public void menu() {
        int op;
        do {
            System.out.println("GESTIÓN DEl PERSONAL");
            System.out.println("1) Listar personal");
            System.out.println("2) Buscar por ID");
            System.out.println("3) Nómina por departamento");
            System.out.println("4) Nómina total");
            System.out.println("0) Volver");
            System.out.print("Opción: ");
            op = leerEntero();
            switch (op) {
                case 1 -> listarPersonal();
                case 2 -> buscarPorId();
                case 3 -> nominaPorDepartamento();
                case 4 -> nominaTotal();
                case 0 -> System.out.println("Volviendo...");
                default -> System.out.println("Opción inválida");
            }
        } while (op != 0);
    }

    private void listarPersonal() {
        ArrayList<PersonalMedico> lista = controlador.listarTodo();
        if (lista.isEmpty()) {
            System.out.println("No hay personal registrado.");
            return;
        }
        for (PersonalMedico p : lista) System.out.println(p);
    }

    private void buscarPorId() {
        System.out.print("ID de empleado: ");
        int id = leerEntero();
        PersonalMedico p = controlador.buscarPorId(id);
        System.out.println(p == null ? "No encontrado." : p.toString());
    }

    private void nominaPorDepartamento() {
        PersonalMedico.Departamento dep = leerDepartamentoPorNumero();
        double total = controlador.calcularNominaPorDepartamento(dep);
        System.out.println("Nómina " + dep + " = $" + total);
    }

    private void nominaTotal() {
        System.out.println("Nómina total = $" + controlador.calcularNominaTotal());
    }

    //
    private PersonalMedico.Departamento leerDepartamentoPorNumero() {
        PersonalMedico.Departamento[] valores = PersonalMedico.Departamento.values();
        System.out.println("Selecciona departamento:");
        for (int i = 0; i < valores.length; i++) {
            System.out.println((i + 1) + ") " + valores[i]);
        }

        int opcion;
        boolean valido;
        do {
            System.out.print("Opción [1-" + valores.length + "]: ");
            opcion = leerEntero();
            valido = opcion >= 1 && opcion <= valores.length;
            if (!valido) {
                System.out.println("Opción inválida. Intente nuevamente.");
            }
        } while (!valido);

        return valores[opcion - 1];
    }

    private int leerEntero() {
        int numero = 0;
        boolean valido;

        do {
            String entrada = sc.nextLine().trim();
            try {
                numero = Integer.parseInt(entrada);
                valido = true;
            } catch (NumberFormatException e) {
                System.out.print("Número inválido. Intente nuevamente: ");
                valido = false;
            }
        } while (!valido);

        return numero;
    }

}