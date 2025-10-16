public class DoctorGeneral extends  PersonalMedico{

    enum EspecializacionGeneral{
        MEDICINA_INTERNA, FAMILIAR, PEDIATRIA, GERIATRIA
    }

    private EspecializacionGeneral especializacion;   // <-- tipo correcto
    private int capPacientesPorDia;
    private double tarifaConsulta;                    // <-- double (antes int)
    private int consultasRealizadas;

    public DoctorGeneral(int idEmpleado, String nombre, Departamento departamento, int aniosExp, double salarioBase,
                         EspecializacionGeneral especializacion, int capPacientesPorDia, double tarifaConsulta) {
        super(idEmpleado, nombre, departamento, aniosExp, salarioBase);  // <-- coincide con PersonalMedico
        this.especializacion = especializacion;
        this.capPacientesPorDia = capPacientesPorDia;
        this.tarifaConsulta = tarifaConsulta;
        this.consultasRealizadas = 0;
    }

    public void registrarConsulta() {
        consultasRealizadas++;
    }

    @Override
    public double calcularSalario() {
        return salarioBase + (consultasRealizadas * tarifaConsulta);
    }

    public EspecializacionGeneral getEspecializacion() {
        return especializacion;
    }

    public int getCapPacientesPorDia() {
        return capPacientesPorDia;
    }

    public double getTarifaConsulta() {
        return tarifaConsulta;
    }

    public int getConsultasRealizadas() {
        return consultasRealizadas;
    }

    @Override
    public String toString() {
        return "Doctor General [" + nombre + "] - " + especializacion +
                " | Cap/día: " + capPacientesPorDia +
                " | Consultas: " + consultasRealizadas +
                " | Salario: $" + calcularSalario();
    }
}
