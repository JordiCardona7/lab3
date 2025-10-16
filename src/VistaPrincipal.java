import java.util.Scanner;

public class VistaPrincipal {
    private final VistaPersonal vistaPersonal;
    private final VistaCitas vistaCitas;
    private final Scanner sc = new Scanner(System.in);

    public VistaPrincipal(VistaPersonal vistaPersonal, VistaCitas vistaCitas) {
        this.vistaPersonal = vistaPersonal;
        this.vistaCitas = vistaCitas;
    }

    public void iniciar() {
        int op;
        do {
            System.out.println("SISTEMA HOSPITALARIO");
            System.out.println("1) Gestión de Personal");
            System.out.println("2) Gestión de Citas");
            System.out.println("0) Salir");
            System.out.print("Opción: ");
            op = leerEntero();
            switch (op) {
                case 1 -> vistaPersonal.menu();
                case 2 -> vistaCitas.menu();
                case 0 -> System.out.println("Adiós!");
                default -> System.out.println("Opción inválida");
            }
        } while (op != 0);
    }

    private int leerEntero() {
        while (true) {
            try { return Integer.parseInt(sc.nextLine().trim()); }
            catch (Exception e) { System.out.print("Número inválido. Intenta otra vez: "); }
        }
    }
}