import java.util.ArrayList;

public class Radiologo extends PersonalMedico{

    enum EquipoMedico {
        RX, TAC, RM, USG

    }


    private ArrayList<EquipoMedico> equiposCertificados;
    private double tarifaPorEstudio;
    private int estudiosRealizados;

    public Radiologo(int idEmpleado, String nombre, Departamento departamento, int aniosExp, double salarioBase,
                     double tarifaPorEstudio) {
        super(idEmpleado, nombre, departamento, aniosExp, salarioBase);
        this.tarifaPorEstudio = tarifaPorEstudio;
        this.estudiosRealizados = 0;
        this.equiposCertificados = new ArrayList<>();
    }

    public void agregarEquipo(EquipoMedico e) {
        if (!equiposCertificados.contains(e)) {
            equiposCertificados.add(e);
        }
    }

    public void registrarEstudio() {
        estudiosRealizados++;
    }

    @Override
    public double calcularSalario() {
        return salarioBase + (estudiosRealizados * tarifaPorEstudio);
    }

    @Override
    public String toString() {
        return "Radiólogo [" + nombre + "] - Equipos: " + equiposCertificados +
                " | Estudios: " + estudiosRealizados +
                " | Salario: $" + calcularSalario();
    }
}
