import java.util.ArrayList;
import java.util.Scanner;

public class VistaCitas {
    private final ControladorCitas controlador;
    private final Scanner sc = new Scanner(System.in);

    public VistaCitas(ControladorCitas controlador) {
        this.controlador = controlador;
    }

    public void menu() {
        int op;
        do {
            System.out.println("GESTIoN DE CITAS");
            System.out.println("1) Programar cita");
            System.out.println("2) Confirmar cita");
            System.out.println("3) Completar cita");
            System.out.println("4) Cancelar cita");
            System.out.println("5) Reagendar cita");
            System.out.println("6) Listar por estado");
            System.out.println("7) Listar todas");
            System.out.println("8) ver historial por Id");
            System.out.println("0) Volver");
            System.out.print("Opción: ");
            op = leerEntero();
            switch (op) {
                case 1 -> programar();
                case 2 -> confirmar();
                case 3 -> completar();
                case 4 -> cancelar();
                case 5 -> reagendar();
                case 6 -> listarPorEstado();
                case 7 -> listarTodas();
                case 8 -> historial();
                case 0 -> System.out.println("Volviendo...");
                default -> System.out.println("Opción inválida");
            }
        } while (op != 0);
    }

    private void programar() {
        System.out.print("ID paciente: ");
        int idP = leerEntero();
        System.out.print("Nombre paciente: ");
        String nom = sc.nextLine().trim();
        Paciente p = new Paciente(idP, nom);

        CitaMedica.Tipo tipo = leerTipoPorNumero();
        System.out.print("Fecha (YYYY-MM-DD): ");
        String f = sc.nextLine().trim();
        System.out.print("Hora inicio (HH:MM): ");
        String hi = sc.nextLine().trim();
        System.out.print("Hora fin (HH:MM): ");
        String hf = sc.nextLine().trim();

        CitaMedica c = controlador.programarCita(p, tipo, f, hi, hf);
        System.out.println(c == null ? "No hay personal disponible." : "Cita creada: " + c);
    }

    private void confirmar() {
        System.out.print("ID cita: ");
        int id = leerEntero();
        System.out.println(controlador.confirmarCita(id) ? "Cita confirmada." : "no se pudo confirmar.");
    }

    private void completar() {
        System.out.print("ID cita: ");
        int id = leerEntero();
        System.out.println(controlador.completarCita(id) ? "Cita completada." : "No se pudo completar.");
    }

    private void cancelar() {
        System.out.print("ID cita: ");
        int id = leerEntero();
        System.out.print("Motivo: ");
        String motivo = sc.nextLine().trim();
        System.out.println(controlador.cancelarCita(id, motivo) ? "Cita cancelada." : "No se pudo cancelar.");
    }

    private void reagendar() {
        System.out.print("ID cita: ");
        int id = leerEntero();
        System.out.print("Nueva fecha (YYYY-MM-DD): ");
        String f = sc.nextLine().trim();
        System.out.print("Nueva hora inicio (HH:MM): ");
        String hi = sc.nextLine().trim();
        System.out.print("Nueva hora fin (HH:MM): ");
        String hf = sc.nextLine().trim();
        boolean ok = controlador.reagendarAutomatico(id, f, hi, hf);
        System.out.println(ok ? "Cita reagendada." : "No se pudo reagendar.");
    }

    private void listarPorEstado() {
        CitaMedica.Estado e = leerEstadoPorNumero();
        ArrayList<CitaMedica> lista = controlador.listarPorEstado(e);
        if (lista.isEmpty()) System.out.println("Sin resultados.");
        for (CitaMedica c : lista) System.out.println(c);
    }

    private void listarTodas() {
        ArrayList<CitaMedica> lista = controlador.listarTodas();
        if (lista.isEmpty()) System.out.println("No hay citas.");
        for (CitaMedica c : lista) System.out.println(c);
    }

    private void historial() {
        System.out.print("ID cita: ");
        int id = leerEntero();
        ArrayList<MovimientoCita> movs = controlador.historialDe(id);
        if (movs.isEmpty()) {
            System.out.println("Sin movimientos.");
            return;
        }
        for (MovimientoCita m : movs) System.out.println(m);
    }

    // metodos auxiliares, helpers creo q se llaman
    private CitaMedica.Tipo leerTipoPorNumero() {
        CitaMedica.Tipo[] tipos = CitaMedica.Tipo.values();
        System.out.println("Tipo de cita:");
        for (int i = 0; i < tipos.length; i++) {
            System.out.println((i + 1) + ") " + tipos[i]);
        }

        int opc;
        boolean valido;
        do {
            System.out.print("Opción [1-" + tipos.length + "]: ");
            opc = leerEntero();
            valido = opc >= 1 && opc <= tipos.length;
            if (!valido) System.out.println("Opcin inválida. Intente nuevamente.");
        } while (!valido);

        return tipos[opc - 1];
    }

    private CitaMedica.Estado leerEstadoPorNumero() {
        CitaMedica.Estado[] estados = CitaMedica.Estado.values();
        System.out.println("Estado:");
        for (int i = 0; i < estados.length; i++) {
            System.out.println((i + 1) + ") " + estados[i]);
        }

        int opc;
        boolean valido;
        do {
            System.out.print("Opción [1-" + estados.length + "]: ");
            opc = leerEntero();
            valido = opc >= 1 && opc <= estados.length;
            if (!valido) System.out.println("Opción inválida. Intente nuevamente.");
        } while (!valido);

        return estados[opc - 1];
    }

    private int leerEntero() {
        int numero = -1;
        boolean valido = false;
        do {
            String entrada = sc.nextLine().trim();
            try {
                numero = Integer.parseInt(entrada);
                valido = true;
            } catch (NumberFormatException e) {
                System.out.print("Numero inválido. Intenta nuevamente: ");
            }
        } while (!valido);
        return numero;
    }
}